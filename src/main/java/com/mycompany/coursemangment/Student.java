/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author nada1
 */
public class Student extends User{
    private static int stdID;
    
    
    
    public Student (){
        super();
    }

    public Student(String Name,String Email,String Password)
    {
        super(Name,Email,Password);
    }
     public static int getStuID(String filename) {
        String id= FileHandler.getSubstringAfterComma(FileHandler.readLine(filename, 1), 1);
        stdID = Integer.parseInt(id);
        return stdID;
    }

    public void setStdID(int stdID) {
        this.stdID = stdID;
    }
    
        public static int getID (String type){
        ArrayList<String> listOfid= new ArrayList<>();
        listOfid = FileHandler.reedInFolder(type+"\\",1);
        stdID=FileHandler.GnerateID(type)+1+20220;
        String Sid = ""+stdID;
         for(int i=0;i<listOfid.size();i++){
             String id= FileHandler.getSubstringAfterComma(listOfid.get(i),1);
             id.trim();
               int myint = Integer.parseInt(id);
                if(myint== stdID){
            stdID++;
            }
        }
         return stdID;
    }
    
    public static void updateStudentInfo (String filename ,String feildTOShange ,String newInfo){
        if(feildTOShange.equals("password")){
            String OldString =FileHandler.readLine(/*"Student\\"+*/filename, 4);
            FileHandler.substituteString(/*"Student\\"+*/filename, OldString, "password : "+newInfo);
            System.out.println("update Successfully");
        }else{
            System.out.println("can not change this feild");
        }
    }
    
    public static int addcourse(String filename,String coursename){
        if(FileHandler.searchStringInFile(filename, coursename)!=0){
            System.out.println("You are already enrolled in this course");
            return 0;
        }else{
            FileHandler.writeLine(/*"Student\\"+*/filename/*+".txt"*/, "course : "+coursename);
            FileHandler.writeLine("course\\"+coursename+".txt", "student : "+FileHandler.getSubstringAfterComma(FileHandler.readLine(filename, 2), 1));
        }
        return 1;
    }
    
    public static int deletcourse(String filename,String coursename){
       if(FileHandler.deleteLineWithString(/*"Student\\"+*/filename/*+".txt"*/, "course : "+coursename)){
           if(FileHandler.deleteLineWithString("course\\"+coursename+".txt", "student : "+FileHandler.getSubstringAfterComma(FileHandler.readLine(filename, 2), 1))){
           return 1;
       }
       }
       return 0;
    }
    
    public static String seeSpecificGrade (int id,String coursename){
           String filename=FileHandler.serchinfolder("Student", "ID:"+id);
           String grade="";
            if(filename!=null){
            int line= FileHandler.searchStringInFile("Student\\"+filename, "course : "+coursename);
            if(line !=0){
                 grade = FileHandler.readLine("Student\\"+filename, line); 
            }
            }
         return grade;
    }
    
    
    public static ArrayList<String> ShowMyCourses (int id){
        int line;
        String filename=FileHandler.serchinfolder("Student", "ID:"+id);
        
        ArrayList<String> listAllfile= new ArrayList<>();
        ArrayList<String> oldlistcourse= new ArrayList<>();
        ArrayList<String> newlistOfcourse= new ArrayList<>();
        listAllfile = FileHandler.reedInFolder("Student\\",filename);
         for (int i = 0; i < listAllfile.size(); i++) {
         String element = listAllfile.get(i);
         
         if(listAllfile.get(i).contains("course :")){
             oldlistcourse.add(element);
         } 
       }
         
        for (int i = 0; i < oldlistcourse.size(); i++){
            String[] part = oldlistcourse.get(i).split(" ");
            newlistOfcourse.add(part[2].trim());
            
        }
        return newlistOfcourse;
    }
    
    public static int feedBack(int id,String feedBack,String coursename){
        String filename=FileHandler.serchinfolder("Student", "ID:"+id);
        if(Student.ShowMyCourses(id).contains(coursename)){
            FileHandler.writeLine("Student\\"+filename, "Feedback on "+coursename+":"+ feedBack);
            return 1;
        }
        return 0;
    }
    
}
