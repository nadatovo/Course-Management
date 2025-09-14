/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

import java.util.ArrayList;

/**
 *
 * @author nada1
 */
public class Instructor extends User {
    private static int insID;

    public void setInsID(int insID) {
        this.insID = insID;
    }
    
      public Instructor(String Name,String Email,String Password)
    {
        super(Name,Email,Password);
    }
/// لو ينفع ناخد الاي دي من الفايل نيم
    public static int getInsID(String filename) {
        String id= FileHandler.getSubstringAfterComma(FileHandler.readLine("Instructor\\"+filename+".txt", 1), 1);
        insID = Integer.parseInt(id);
        return insID;
    }
      
    
        public static int getID (String type){
        ArrayList<String> listOfid= new ArrayList<>();
        listOfid = FileHandler.reedInFolder(type+"\\",1);
        insID=FileHandler.GnerateID(type)+1+1900;
        String Sid = ""+insID;
         for(int i=0;i<listOfid.size();i++){
             String id= FileHandler.getSubstringAfterComma(listOfid.get(i),1);
             id.trim();
            int myint = Integer.parseInt(id);
            if(myint== insID){
            insID++;
            }
        }  
                return insID;
    }
        
        public static int addgrade(int id,String coursename,int grade){
            String filename=FileHandler.serchinfolder("Student", "ID:"+id);
            if(filename!=null){
                int line= FileHandler.searchStringInFile("Student\\"+filename, "course : "+coursename);
                FileHandler.substituteString("Student\\"+filename, "course : "+coursename, "course : "+coursename+" grade: "+grade+"/100");
                return 1;
            }
            return 0;
        }
        
        
        
}
