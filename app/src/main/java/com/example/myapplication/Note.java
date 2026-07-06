package com.example.myapplication;

import java.util.Date;

public class Note {
    //Attribute
    String title;
    String content;
    String createdDate;

    //Method
     void getSummary(){
         System.out.println(title+content+createdDate);
         //System.out.println(title+":"+content+"("+createdDate+")");
     }
}
