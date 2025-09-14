/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

import java.io.File;
import java.util.ArrayList;

/**
 *
 * @author nada1
 */

public class Admin extends User{
    private static int AdminID;
    private static int userID;

    public static void setAdminID(int AdminID) {
        Admin.AdminID = AdminID;
    }
    
    public Admin()
    {
        super();
    }
    
    public Admin(String Name,String Email,String Password)
    {
        super(Name,Email,Password);
    }
    
    

    
    private static int getID (String type){
        ArrayList<String> listOfid= new ArrayList<>();
        listOfid = FileHandler.reedInFolder(type+"\\",1);
        AdminID=FileHandler.GnerateID(type)+1+2000;
        String Sid = ""+AdminID;
         for(int i=0;i<listOfid.size();i++){
             String id= FileHandler.getSubstringAfterComma(listOfid.get(i),1);
             id.trim();
             int myint = Integer.parseInt(id);
            if(myint== AdminID){
            AdminID++;
            }
        }
        
        return AdminID;
    }
    
    
    public static String UserType(String Email) {
        // Convert the email to lowercase to perform a case-insensitive search
        String lowerCaseEmail = Email.toLowerCase();
        if(lowerCaseEmail.contains("adm"))
            return "Admin";
        else if (lowerCaseEmail.contains("ins"))
        { return "Instructor";}
        else if(lowerCaseEmail.contains("std"))
        { return "Student"; }
        else
            return"not exist";
    }//UserType
    

    
  public static String Login(String foldername,String email,String password){
        try{
        String filename = FileHandler.serchinfolder(foldername, email);
        if(filename == null){
            System.out.println("incorrect email");
        }else{
             if(FileHandler.searchStringInSpecificLine(foldername+"\\"+filename, 4, password)){
                return filename;
            }else{
                System.out.println("incorrect password");
            }
        }
        
          }
        catch(Exception ex){
            System.out.println("Exception : " + ex.getMessage());
        }
        return null;
    }

public static int Add(String name , String email , String password) {

                String type=UserType(email);
                if(type=="Student"){
                    userID = Student.getID(type);
                }else if(type=="Instructor"){
                    userID = Instructor.getID(type);
                }else if(type=="Admin"){
                    userID = Admin.getID(type);
                }
                      String filename = type.concat("\\"+name+userID+".txt");
                      FileHandler.createFile(filename);
                      if(FileHandler.createFile(filename)==1 ||FileHandler.createFile(filename)==2 ){
                      FileHandler.writeLine(filename, "ID:"+userID);
                      FileHandler.writeLine(filename, "name: "+name);
                      FileHandler.writeLine(filename, "email: "+email);
                      FileHandler.writeLine(filename, "password: "+password);
                       return 1;
                       }
                      return 0;
        }
    

public static int Delete(String name,String email) {

                String type=UserType(email);
                if(FileHandler.deleteFile(type+"\\"+name+".txt")==1){
            return 1;
        }
            return 0;
        }
    
    public static int updateInfo (String foldername,String filename ,int feildTOShange ,String newInfo){
        if(!FileHandler.doesFileExist(foldername+"\\"+filename+".txt")){
            return 0;
        }
        switch (feildTOShange) {
            case 1:
                {
                    String OldString =FileHandler.readLine(foldername+"\\"+filename+".txt", 1);
                    FileHandler.substituteString(foldername+"\\"+filename+".txt", OldString, "ID:"+newInfo);
                    break;
                }
            case 2:
                {
                    String OldString =FileHandler.readLine(foldername+"\\"+filename+".txt", 2);
                    FileHandler.substituteString(foldername+"\\"+filename+".txt", OldString, "name : "+newInfo);
                    break;
                }
            case 3:
                {
                    String OldString =FileHandler.readLine(foldername+"\\"+filename+".txt", 3);
                    FileHandler.substituteString(foldername+"\\"+filename+".txt", OldString, "email : "+newInfo);
                    break;
                }
            case 4:
                {
                    String OldString =FileHandler.readLine(foldername+"\\"+filename+".txt", 4);
                    FileHandler.substituteString(foldername+"\\"+filename+".txt", OldString, "password : "+newInfo);
                    break;
                }
            default:
                break;
        }
        return 1;
    }
    
    
    @Override
      public String toString ()
    {
        return "Logged out successfully ... see you soon!";
    }

    
}
