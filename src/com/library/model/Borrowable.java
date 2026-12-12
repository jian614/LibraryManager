package com.library.model;

public interface Borrowable
{
    //diri gi record ang names sa nag borrow
    void borrow(String name);
    //ibalik sa available state ang item ug i clear ang borrower info
    void returnItem();
    //i check kung naka borrow ang item para ma avoid ang double borrowing or invalid nga return
    boolean isBorrowed();
}