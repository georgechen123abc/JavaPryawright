package com.example.pages;

import com.microsoft.playwright.*;


public class BasePage {

    protected static Page page;


    public  BasePage(Page page) {
        this.page = page;

    }

    public  void click(String selector) {
        page.click(selector);

    }


    public static void main  (String[] args) {


}}
