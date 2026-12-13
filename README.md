# Personal Library Manager

Author: Jian Arnold J. Aguas  
Section: G7

A Java Swing desktop application for managing a personal collection of books and magazines. Users can add, update, delete, search, borrow, and return items through a layered object oriented architecture (model, service, and ui).

# Features
Add Books & Magazines: Supports both Book and Magazine items and automatically switches the input fields based on the selected type (Author & Genre for books; Issue Number for magazines).
Update & Delete Items: Click any row in the catalog table to load its details into the form, edit the fields, or delete the record.
Borrow & Return Books: Track book availability by borrowing a selected book under a borrower's name and returning it when finished.
Instant Search: Filter the catalog table in real time by ID, title, author, genre, or issue number.
Input Validation: Prevents duplicate IDs and alerts the user if required fields or numeric values (such as year or issue number) are invalid.

## How to Run the Personal Library Manager

1. Launch the Application:
   - Run Main.java in IntelliJ IDEA to open the Personal Library Manager window.
2. Add a Book or Magazine:
   - Select Book or Magazine from the Type dropdown at the top of the form.
   - Fill in a unique ID (e.g., B-101 or M-201), Title, and Year, followed by Author & Genre (for a Book) or Issue Number (for a Magazine).
   - Click Add to add the item to the table.
3. Edit or Delete an Existing Item:
   - Click any row in the table to load its information into the form fields.
   - Change any field and click Update to save your edits, or click Delete to remove the item from the list.
   - Click Clear to reset the form inputs at any time.
4. Borrow and Return a Book:
   - Select a Book row in the table and click Borrow.
   - Enter the borrower's name in the dialog box; the item's status changes from Available to Borrowed.
   - To return it, select the borrowed book and click Return to make it Available again.
5. Search the Catalog:
   - Type any keyword into the Search box above the table to filter matching records immediately; erase the text to view all items again.


 # Screenshots & Architecture

# Running Application
![Running Personal Library Manager](docs/screenshot.png)

# UML Class Diagram
![UML Class Diagram](docs/uml.png)

## OOP Reflection

Honestly, doing everything in the project was very difficult for me, I had to rescan notes and search online on how I can do this project. It was very challenging but at the same time it was doable. The one that stood above all which was one of the hardest was the swing interface to handle switching between a book and a magazine without breaking. Since a book needs an author and a genre while a magazine only needs an issue number, I kept running into bugs where old text stayed stuck in the fields or the form validated the wrong inputs whenever I changed the dropdown. Keeping the JTable in sync with what was currently selected was just as frustrating.
clicking a row to edit or borrow an item sometimes threw errors when the program couldn't tell which type of item it was dealing with. Fixing those issues forced me to slow down and separate my UI code in MainFrame from the actual data logic in Library.

I learned plenty of things especially when doing this project. I used all my knowledge from the activities, the codechum lessons, our teachers discussions, and especially from studying from different sources. Going through that headache made the four OOP concepts from class finally click for me in a real project instead of just memorizing definitions for a quiz. I saw how encapsulation kept my data safe by making fields like id, title, and the item list private inside LibraryItem and Library, forcing everything to go through getters, setters, and service methods. Using inheritance let Book and Magazine share common properties from LibraryItem without repeating the same variables twice, while abstraction through LibraryItem and the Borrowable interface gave me a clear blueprint for how items should describe themselves and handle borrowing.

# How OOP Principles Were Used

**Encapsulation:** I kept all the sensitive variables private—like id, title, year, and borrowed in LibraryItem, plus the ArrayList of LibraryItem inside Library—so the Swing UI cant accidentally mess with the raw data directly. Everything has to go through getters, setters, and service methods like addItem() or borrowBook().
**Abstraction:** I made LibraryItem an abstract class so nobody can create a generic "item" without specifying if its a book or a magazine, and forced subclasses to implement getDetails(). I also used the Borrowable interface to set up a clean rulebook (borrow(), returnItem(), and isBorrowed()) for items that can actually be checked out.
**Inheritance:** Instead of copy-pasting the same id, title, and year fields over and over, I had both Book and Magazine extend LibraryItem. That way, they automatically inherit the shared stuff and only add what makes them unique (author and genre for books; issueNumber for magazines).
**Polymorphism:** This saved me from writing duplicate loops everywhere—Library stores both Book and Magazine objects together in one List of LibraryItem, and when MainFrame refreshes the table or runs a search, Java automatically calls each objects own overridden getDetails() and toString() methods at runtime.

