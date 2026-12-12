package com.library.model;

public class Magazine extends LibraryItem
{
    private int issueNumber;

    public Magazine(String id, String title, int year, int issueNumber)
    {
        super(id, title, year);
        setIssueNumber(issueNumber);
    }
    public int getIssueNumber()
    {
        return issueNumber;
    }
    public void setIssueNumber(int issueNumber)
    {
        if (issueNumber <= 0){
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }
    @Override
    public String getDetails()
    {
        return "Magazine | Title: " + getTitle()
                + " | Issue #" + issueNumber
                + " | Year: " +getYear();
    }
    @Override
    public String toString()
    {
        return getDetails();
    }
}