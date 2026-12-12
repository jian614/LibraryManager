package com.library.service;

import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

//service class ni nga nag handle sa collection sa items ug sa main library operations.
public class Library
{
    //akong gi private ang list aron ma control ang pinaagi sa methods diri ug dili ma tamper sa gawas
    private ArrayList<LibraryItem> items;

    public Library() {
        this.items = new ArrayList<>();
    }
    public void addItem(LibraryItem item)
    {
        if (item == null){
            throw new IllegalArgumentException("Item cannot be null.");
        }
        items.add(item);
    }
    public boolean removeItemById(String id) {
        //diri i check ang null or blank spaces lang nga ID para dili mag error ug sayon ra i reject.
        if (id == null || id.trim().isEmpty()){
    return false;
        }
        //diri gi gamit ang equalsignorecase ug trim para forgiving ang search bisan naay extra space or casing diff
        for (int i = 0; i < items.size(); i++){
            if (items.get(i).getId().equalsIgnoreCase(id.trim())){
                items.remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean updateItem(LibraryItem updatedItem)
    {
        //for safety lang para kung null ang i pass kay mo return ug false
       if (updatedItem == null){
           return false;
       }
       //gi match ang pinaagi sa ID aron ma replace ang existing item sa exact position niya sa list
       for (int i = 0; i < items.size(); i++){
           if (items.get(i).getId().equalsIgnoreCase(updatedItem.getId())){
               items.set(i, updatedItem);
               return true;
           }
       }
       return false;
    }
    public List<LibraryItem> getAll(){
        return new ArrayList<>(items);
    }
    public List<LibraryItem> search(String keyword)
    {
        List<LibraryItem> results = new ArrayList<>();
        //kung walay keyword gi type kay ibalik ang tanang items para makita gihapon ang full list
        if (keyword == null || keyword.trim().isEmpty()){
            return getAll();
        }
        // gi normalize sa lowercase arun case insensitive ang pagpangita sa title or details
        String query = keyword.trim().toLowerCase();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(query) || item.getDetails().toLowerCase().contains(query)){
                results.add(item);
            }
        }
        return results;
    }
    public void borrowItem(String id, String borrowerName)
    {
        LibraryItem item = findById(id);
        //unahon pag check kung nag exist ba gyud ang item sa dili pa mag borrow
        if (item == null){
            throw new IllegalArgumentException("Item not found.");
        }
        //ari mo check kung borrowable ba ang item
        if (!(item instanceof Borrowable)){
            throw new IllegalStateException("This item cannot be borrowed.");
        }
        Borrowable borrowableItem =  (Borrowable) item;
        borrowableItem.borrow(borrowerName);
    }
    public void returnItem(String id)
    {
        LibraryItem item = findById(id);
        if (item == null) {
            throw new IllegalArgumentException("Item not found.");
        }
        // same sa borrowitem gi make sure nga borrowable gyud ang item before i return
        if (!(item instanceof Borrowable)) {
            throw new IllegalStateException("This item cannot be returned.");
        }
        Borrowable borrowableItem = (Borrowable) item;
        borrowableItem.returnItem();
    }
    public LibraryItem findById(String id)
    {
        //helper method ni aron dili magbalik balik ang ID lookup logic sa borrowitem and returnitem
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        for (LibraryItem item : items) {
            if (item.getId().equalsIgnoreCase(id.trim())){
                return item;
            }
        }
        return null;
    }
}