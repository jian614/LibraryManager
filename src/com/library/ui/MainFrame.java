package com.library.ui;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainFrame extends JFrame {
    private final Library library;

    private JComboBox<String> typeBox;
    private JTextField txtId;
    private JTextField txtTitle;
    private JTextField txtYear;
    private JTextField txtAuthorOrIssue;
    private JTextField txtGenre;
    private JTextField txtSearch;

    private DefaultTableModel tableModel;
    private JTable table;

    public MainFrame(Library library) {
        this.library = library;

        setTitle("Personal Library Manager");
        setSize(960, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initComponents();
        wireEvents();
        toggleGenreField();
        reloadTable(library.getAll());
    }
    //nag build sa search bar, table, for inputs, ug action buttons sa mainframe
    private void initComponents() {
        // Top search controls
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        txtSearch = new JTextField(24);
        JButton btnSearch = new JButton("Search");
        JButton btnShowAll = new JButton("Show All");

        searchBar.add(new JLabel("Search:"));
        searchBar.add(txtSearch);
        searchBar.add(btnSearch);
        searchBar.add(btnShowAll);
        add(searchBar, BorderLayout.NORTH);

        // Main table view
        String[] headers = {"ID", "Type", "Title", "Author / Issue", "Year", "Genre", "Status"};
        tableModel = new DefaultTableModel(headers, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // form on the right for creating or editing an entry
        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Item Details"));

        typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
        txtId = new JTextField();
        txtTitle = new JTextField();
        txtYear = new JTextField();
        txtAuthorOrIssue = new JTextField();
        txtGenre = new JTextField();

        form.add(new JLabel("Type:"));
        form.add(typeBox);
        form.add(new JLabel("ID:"));
        form.add(txtId);
        form.add(new JLabel("Title:"));
        form.add(txtTitle);
        form.add(new JLabel("Year:"));
        form.add(txtYear);
        form.add(new JLabel("Author / Issue #:"));
        form.add(txtAuthorOrIssue);
        form.add(new JLabel("Genre (Books):"));
        form.add(txtGenre);
        add(form, BorderLayout.EAST);

        // action buttons along the bottom
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        actions.add(createActionButton("Add", e -> addItem()));
        actions.add(createActionButton("Update", e -> updateItem()));
        actions.add(createActionButton("Delete", e -> deleteSelectedItem()));
        actions.add(createActionButton("Borrow", e -> borrowSelectedItem()));
        actions.add(createActionButton("Return", e -> returnSelectedItem()));
        actions.add(createActionButton("Clear", e -> clearForm()));
        add(actions, BorderLayout.SOUTH);

        // attach listeners to top search buttons
        btnSearch.addActionListener(e -> reloadTable(library.search(txtSearch.getText())));
        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            reloadTable(library.getAll());
        });
    }
    //helper para dali ra mag create ug button nga naka attatch na ang actionlistener
    private JButton createActionButton(String text, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        return button;
    }
    //nag attach sa listeners para mo react ang form sa type selection ug table clicks or double clicks.
    private void wireEvents() {
        typeBox.addActionListener(e -> toggleGenreField());

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row < 0) {
                    return;
                }

                LibraryItem selected = findById(tableModel.getValueAt(row, 0).toString());
                if (selected == null) {
                    return;
                }

                fillForm(selected);

                // double clicking shows the item's full formatted details
                //basically if you double click makita tanan details sa mga item
                if (e.getClickCount() == 2) {
                    JOptionPane.showMessageDialog(
                            MainFrame.this,
                            selected.getDetails(),
                            "Item Details",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
    }
    //nag enable ug disable sa genre field kay para sa book ra na, unya gi clear kung magazine
    private void toggleGenreField() {
        boolean isBook = "Book".equals(typeBox.getSelectedItem());
        txtGenre.setEnabled(isBook);
        if (!isBook) {
            txtGenre.setText("");
        }
    }
    //nag basa ug nag parse sa inputs gikan sa form aron mo create ug book or magazine object
    private LibraryItem readFormItem() {
        String type = (String) typeBox.getSelectedItem();
        String id = txtId.getText();
        String title = txtTitle.getText();

        int year;
        try {
            year = Integer.parseInt(txtYear.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid whole number for Year.");
        }

        if ("Book".equals(type)) {
            return new Book(id, title, year, txtAuthorOrIssue.getText(), txtGenre.getText());
        }

        int issueNumber;
        try {
            issueNumber = Integer.parseInt(txtAuthorOrIssue.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid whole number for Issue #.");
        }
        return new Magazine(id, title, year, issueNumber);
    }
    //nag add ug bag o nga item sa library ug nag refresh sa table ug form
    private void addItem() {
        try {
            library.addItem(readFormItem());
            reloadTable(library.getAll());
            clearForm();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }
    //nag update sa existing item base sa form date unya nag reload sa table
    private void updateItem() {
        try {
            LibraryItem updated = readFormItem();
            library.updateItem(updated);
            reloadTable(library.getAll());
            clearForm();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }
    //kani mo delete sa napili an nga row sa table pinaagi sa ID niya sa column 0
    private void deleteSelectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Select a row first to delete an item.");
            return;
        }

        try {
            String id = tableModel.getValueAt(row, 0).toString();
            library.removeItemById(id);
            reloadTable(library.getAll());
            clearForm();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }
    //nag validate kung borrowable ang napiling item ug mangayo ug borrower name tas mo borrow
    private void borrowSelectedItem() {
        LibraryItem item = getSelectedItemOrAlert("Select an item to borrow.");
        if (item == null) {
            return;
        }
        if (!(item instanceof Borrowable borrowable)) {
            showError("Magazines cannot be borrowed.");
            return;
        }

        String borrower = JOptionPane.showInputDialog(this, "Borrower name:");
        if (borrower == null) {
            return;
        }

        try {
            borrowable.borrow(borrower);
            reloadTable(library.getAll());
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }
    // nag validate kung borrowable ang napili an nga item ug nag process sa pag uli ani
    private void returnSelectedItem() {
        LibraryItem item = getSelectedItemOrAlert("Select an item to return.");
        if (item == null) {
            return;
        }
        if (!(item instanceof Borrowable borrowable)) {
            showError("This item does not support returns.");
            return;
        }

        try {
            borrowable.returnItem();
            reloadTable(library.getAll());
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }
    //nagkuha sa napiling item sa table, kung walay napili an, mo show ug error alert
    private LibraryItem getSelectedItemOrAlert(String emptySelectionMessage) {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError(emptySelectionMessage);
            return null;
        }
        return findById(tableModel.getValueAt(row, 0).toString());
    }
    //nag pangita ug library item sa library list gamit ang case insensitive ID match
    private LibraryItem findById(String id) {
        for (LibraryItem item : library.getAll()) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }
    // nag populate sa form fields base sa napili an nga item book ba or magazine
    private void fillForm(LibraryItem item) {
        txtId.setText(item.getId());
        txtTitle.setText(item.getTitle());
        txtYear.setText(String.valueOf(item.getYear()));

        if (item instanceof Book book) {
            typeBox.setSelectedItem("Book");
            toggleGenreField();
            txtAuthorOrIssue.setText(book.getAuthor());
            txtGenre.setText(book.getGenre());
        } else if (item instanceof Magazine magazine) {
            typeBox.setSelectedItem("Magazine");
            toggleGenreField();
            txtAuthorOrIssue.setText(String.valueOf(magazine.getIssueNumber()));
            txtGenre.setText("");
        }
    }
    // nag clean sa tanang form inputs, table selection, ug genre field state
    private void clearForm() {
        txtId.setText("");
        txtTitle.setText("");
        txtYear.setText("");
        txtAuthorOrIssue.setText("");
        txtGenre.setText("");
        table.clearSelection();
        toggleGenreField();
    }
    //nag refresh sa table rows aron ma reflect ang updated lists
    private void reloadTable(List<LibraryItem> items) {
        tableModel.setRowCount(0);
        for (LibraryItem item : items) {
            if (item instanceof Book book) {
                String status = book.isBorrowed()
                        ? "Borrowed by " + book.getBorrowerName()
                        : "Available";
                tableModel.addRow(new Object[]{
                        book.getId(),
                        "Book",
                        book.getTitle(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getGenre(),
                        status
                });
            } else if (item instanceof Magazine magazine) {
                tableModel.addRow(new Object[]{
                        magazine.getId(),
                        "Magazine",
                        magazine.getTitle(),
                        "Issue #" + magazine.getIssueNumber(),
                        magazine.getYear(),
                        "-",
                        "Reference / Non-borrowable"
                });
            }
        }
    }
    //reusable error dialog helper aron dili magbalik balik ang optionpane error code
    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                (message == null || message.isBlank()) ? "Something went wrong." : message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
