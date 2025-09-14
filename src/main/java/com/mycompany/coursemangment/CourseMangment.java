/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.coursemangment;

import java.util.Scanner;
import java.util.*;

/**
 *
 * @author nada1
 */
public class CourseMangment {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
          Menu m=new Menu();
          
          while(true){
           String filename=m.login();
            if(filename!=null){
               m.menu(filename);
           }
          }
       
    
    }
}

