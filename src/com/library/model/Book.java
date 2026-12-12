package com.library.model;

public class Book extends LibraryItem implements Borrowable
{
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(String id, String title, int year, String author, String genre){
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrowerName = "";
    }
    public String getAuthor()
    {
        return author;
    }
    public void setAuthor(String author)
    {
        //diri gi check ang empty author para kumpleto gihapon ang book data
        if (author == null || author.trim().isEmpty())
        {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }
    public String getGenre()
    {
        return genre;
    }
    public void setGenre(String genre)
    {
        //same sa author gi prevent ang blank genre para limpyo ang categorization sa book
        if (genre == null || genre.trim().isEmpty()){
            throw new IllegalArgumentException("Genre cannot be empty.");
        }
        this.genre = genre.trim();
    }
    public String getBorrowerName()
    {
        return borrowerName;
    }
    @Override
    public void borrow(String name)
    {
        //di pwede mo borrow kung blank ang pangalan aron ma track gyud kung kinsa ang nagkupot
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        if (borrowed){
            throw new IllegalStateException("Book is already borrowed.");
        }
        this.borrowerName = name.trim();
        this.borrowed = true;
    }
    @Override
    public void returnItem()
    {
        //gi reset ang status sa available section ug gi clear ang borrowername inig balik sa book
        this.borrowed = false;
        this.borrowerName = "";
    }
    @Override
    public boolean isBorrowed()
    {
        return borrowed;
    }
    @Override
    public String getDetails()
    {
        String status = borrowed ? "Borrowed by " + borrowerName : "Available";
        return "Book | Title: " + getTitle()
                + " | Author: " + author
                + " | Year: " + getYear()
                + " | Genre: " + genre
                + " | Status: " + status;
    }
    @Override
    public String toString()
    {
        return getDetails();
    }
}