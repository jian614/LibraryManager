package com.library;

import com.library.service.Library;
import com.library.ui.MainFrame;

import javax.swing.SwingUtilities;

//Diri magsugod ang executions sa entry point, sir.
//ang UI layout ma locate ra sa MainFrame.
public class Main
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {
            //gi create ang library instance para ma share sa UI ug ma manage ang items.
            Library library = new Library();
            //gi pass ang library sa main frame para ang UI maka trigger ug actions sa service layer.
            MainFrame frame = new MainFrame(library);

            //ma show na ang main window human ma setup ang tanan components.
            frame.setVisible(true);
        });
    }
}