package com.library.model;

import java.time.LocalDate;

public abstract class LibraryItem
{
    private String id;
    private String title;
    private int year;

    public LibraryItem(String id, String title, int year)
    {
        setId(id);
        setTitle(title);
        setYear(year);
    }
    public String getId()
    {
        return id;
    }
    public void setId(String id)
    {
        //gi reject ang blank spaces nga ID para walay item nga mawad an ug identifier
        if (id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        //gi trim ang leading or trailing spaces para limpyo ang pag store ug pag compare sa ID
        this.id = id.trim();
    }
    public String getTitle()
    {
        return title;
    }
    public void setTitle(String title)
    {
        //di pwede walay title ang item aron ma klaro gihapon sa list ug search results
        if (title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }
    public int getYear()
    {
        return year;
    }
    public void setYear(int year)
    {
        int currentYear = LocalDate.now().getYear();
        if (year < 1450 || year > currentYear){
            throw new IllegalArgumentException("Year must be between 1450 and " + currentYear + ".");
        }
        this.year = year;
    }
    //gi abstract ni kay lahi lahi ug extra info ang matag item type but dapat pareho ug method signature (POLYMORPHISM)
    public abstract String getDetails();

    @Override
    public String toString()
    {
        // mao ning mo provide ug readable summmary string para sayon i display sa lists.
        return id + " - " + title + " (" + year + ")";
    }
}