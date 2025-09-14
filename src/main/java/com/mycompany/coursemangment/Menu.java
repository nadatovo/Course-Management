/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author nada1
 */
public class Menu {
//    private static int Student =0;
//    private static int admin =0;
//    private static int instractor =0;
    static Scanner input = new Scanner(System.in);
    boolean admcont=true;//one more operation or stop
    int contORout;//variable taken from the user to decide if continue or logout
    

    
    public static String login (){
        
        System.out.println("Hello in the course management system program :) ");
              System.out.println("Enter your email : ");
              String email=input.next();
              System.out.println("Enter your password : ");
              String password=input.next();
       
        if(email.contains("std@gmail.com")){
            String s= Admin.Login("Student\\", email, password);
            return "Student\\"+s;
        }else if(email.contains("adm@gmail.com")){
            String d = Admin.Login("Admin\\", email, password);
            return "Admin\\"+d;
        }else if(email.contains("ins@gmail.com")) {
             String i = Admin.Login("Instructor\\", email, password);
             return "Instructor\\"+i;
        }else{
            System.out.println("basha mosh fahmak");
        }
        return null;
    }
    
   
    
    public void menu(String filename){
        if(filename.contains("null")){
             System.out.println("login faild");
             
        }else if(filename.contains("Admin")){
               String newName,newId,newEmail,newPassword,oldEmail,userORfake;
                        while(admcont) {
                        System.out.println("Hello admin . What do you want to da today ?!");
                        System.out.println("1\\Add\n2\\Update information\n3\\Delete\n4\\Show all Student\n5\\Show all Instructor\n6\\Add couese\n7\\Update course\n8\\Delete course\n");
                        int adminChoice = input.nextInt();
                        if (adminChoice >= 1 && adminChoice <= 8) {
                        switch(adminChoice){
                            case 1 :   {
                                System.out.println("Add the new information ");
                                System.out.println("Enter the new name : ");
                                 newName=input.next();
                                System.out.println("Enter the new email : ");
                                 newEmail=input.next();
                                System.out.println("Enter the new password : ");
                                 newPassword=input.next();
                                if(Admin.Add(newName,newEmail,newPassword)==1){
                                    System.out.println("Add Successfully : ");
                                }else{
                                    System.out.println("Add Failed : ");
                                }
                                break;
                            }
                            case 2 :{
                                System.out.println("What you want to update  ");
                                System.out.println("1\\Strdent\n2\\Admin\n3\\Instructor\nenter choice");
                                int foldername =input.nextInt();
                                System.out.println("Enter the name and id: ");
                                String filenametochnge = input.next();  
                                System.out.println("What you want to update: ");
                                System.out.println("1\\Id\n   2\\Nmae\n   3\\Email\n   4\\Password\n enter choice");
                                int feildTOShange=input.nextInt();
                                System.out.println("Enter the new information : ");
                                String newinfo=input.next();
                                switch(foldername){
                                    case 1:{
                                    if(Admin.updateInfo("Student\\",filenametochnge,feildTOShange,newinfo)==1){
                                    System.out.println("update Successfully : ");
                                     }else{
                                     System.out.println("update Failed : ");
                                     }
                                    break;
                                  }
                                    case 2:{
                                     if(Admin.updateInfo("Admin\\",filenametochnge,feildTOShange,newinfo)==1){
                                    System.out.println("update Successfully : ");
                                     }else{
                                    System.out.println("update Failed : ");
                                     }
                                     break;
                                  }
                                    case 3:{
                                     if( Admin.updateInfo("Instructor\\",filenametochnge,feildTOShange,newinfo)==1){
                                    System.out.println("update Successfully : ");
                                     }else{
                                    System.out.println("update Failed : ");
                                     }
                                     break;
                                }
                                    default:{
                                System.out.println("Invaild choice : ");
                                } 
                               }
                                break;
                               }
                            case 3 : {
                                System.out.println("to delet: ");
                                System.out.println("Enter the name and id : ");
                                String nameiD =input.next();
                                System.out.println("Enter email : ");
                                 String emailToDelet=input.next();
                                if(Admin.Delete(nameiD,emailToDelet)==1){
                                    System.out.println("delate Successfully : ");
                                }else{
                                    System.out.println("delete Failed : ");
                                }
                                break;
                            }
                            case 4:{
                                Course.ShowallStudents();
                                break;
                            }
                            case 5:{
                                Course.ShowAllInstructors();
                                break;
                            }
                            case 6:{
                                System.out.println("Add the new information ");
                                System.out.println("enter name");
                                String name = input.next();
                                System.out.println("enter room");
                                String room = input.next();
                                System.out.println("enter instructor");
                                String instructor = input.next();
                                System.out.println("enter branch");
                                String branch = input.next();
                                System.out.println("enter parent_course");
                                String parent_course = input.next();
                                System.out.println("enter grade_of_course");
                                int grade_of_course = input.nextInt();
                                System.out.println("enter price");
                                int price = input.nextInt();
                                Course c1=new Course(name,instructor,room,branch,parent_course,grade_of_course,price);
                                if(c1.addCourse()==1){
                                    System.out.println("Add Successfully : ");
                                }else{
                                    System.out.println("Add Failed : ");
                                }
                                break;
                                
                            }
                            case 7:{
                                System.out.println("What you want to update ");
                                System.out.println("Enter the name of feild ");
                                String filenametochnge =input.next();
                                System.out.println("Enter the course name: ");
                                String coursename = input.next();
                                System.out.println("Enter the new information : ");
                                String newinfo=input.next();
                                if(Course.updateCoursInfo(coursename, filenametochnge.toLowerCase(), newinfo)==1){
                                    System.out.println("update Successfully : ");
                                }else{
                                    System.out.println("update Failed : ");
                                }
                                break; 
                            }
                            case 8:{
                                System.out.println("to delet: ");
                                System.out.println("Enter course name ");
                                String namecourse =input.next();
                                if(Course.deleteCourse(namecourse)==1){
                                    System.out.println("delate Successfully : ");
                                }else{
                                    System.out.println("delete Failed : ");
                                }
                                break;  
                            }
                            default:{
                                System.out.println("Invaild choice : ");
                            } 
                        } 
                        }

                        System.out.println("Do you ant to continue ?!");
                        System.out.println("1\\Continue        2\\Logout ");
                        contORout= input.nextInt();
                        if(contORout==2)
                        {
                            Admin d=new Admin();
                            d.toString();
                            admcont=false;
                            
                        }

                    }//admin continuation
        }//نهاية الادمن
        else if(filename.contains("Student")){
            String newName,newId,newEmail,newPassword,oldEmail,userORfake;
            String name = FileHandler.readLine(filename, 2);
             while(admcont) {
                        System.out.println("Hello"+FileHandler.getSubstringAfterComma(name, 1)+" What do you want to da today ?!");
                        System.out.println("1\\update password    2\\Add course \n3\\delet course     4\\see Specific Grade\n5\\Show My Courses     6\\feedBack\n    ");
                        int studentChoice = input.nextInt();
                        if (studentChoice >= 1 && studentChoice <= 6) {
                        switch(studentChoice){
                            case 1:{
                                System.out.println("Enter the new password: ");
                                String password = input.next();
                                Student.updateStudentInfo(filename, "password", password);
                                break;
                            }
                            case 2:{
                                System.out.println("Available courses: ");
                                Course.Showallcourses();
                                System.out.println("Enter name of course you want to Add: ");
                                String nameOfCourse = input.next();
                                if(Student.addcourse(filename, nameOfCourse)==1){
                                    System.out.println("Added successfully");
                                }else{
                                    System.out.println("Added failed");
                                }
                                break;
                            }
                            case 3:{
                                System.out.println("Enter name of course you want to delet: ");
                                String nameOfCourse = input.next();
                                if(Student.deletcourse(filename, nameOfCourse)==1){
                                    System.out.println("Removed successfully");
                                }else{
                                     System.out.println("Removed faild");
                                }
                                break;
                            }
                            case 4:{
                                System.out.println("Enter the name of the course whose grade you want to see: ");
                                String nameOfCourse = input.next();
                                String grade =Student.seeSpecificGrade(Student.getStuID(filename), nameOfCourse);
                                if(grade == null){
                                    System.out.println("You don't have this course");
                                }else{
                                    System.out.println(grade);
                                }
                                break;
                            }
                            case 5:{
                                ArrayList<String> listcourse= new ArrayList<>();
                                int id=Student.getStuID(filename);
                                listcourse=Student.ShowMyCourses(id);
                                if(listcourse==null){
                                        System.out.println("Sorry, there is no registered course");
                                }else{
                                for (int i = 0; i < listcourse.size(); i++){
                                         System.out.println(listcourse.get(i));
                                         //Report.report(filename, listcourse.get(i));
                                    }
                                } 
                                break;
                            }
                            case 6:{
                                System.out.println("Share your opinion with us ");
                                System.out.println("Enter the name of  course");
                                String coursename =input.next();
                                System.out.println("Enter your feedback: ");
                                input.nextLine();  
                                String feedback = input.nextLine();
                                int id=Student.getStuID(filename);
                                if( Student.feedBack(id, feedback, coursename)==1){
                                 System.out.println("Thank you for providing us with your opinion");
                                 }else{
                                 System.out.println("You are not a participant in this course");
                                 }
                                 break;
                            }
                            default:{
                                System.out.println("Invaild choice : ");
                            } 
                            }//end switch
                        }//end (if) befor (switch)
                        System.out.println("Do you ant to continue ?!");
                        System.out.println("1\\Continue        2\\Logout ");
                        contORout= input.nextInt();
                        if(contORout==2)
                        {
                            Admin d=new Admin();
                            d.toString();
                            admcont=false;
                            
                            
                           
                            
                        }
             }//end while loop  
    }//end Student
        else if(filename.contains("Instructor")){
         
            String name,newId,newEmail,newPassword,oldEmail,userORfake;
             name = FileHandler.readLine(filename, 2);
             while(admcont) {
                        System.out.println("Hello "+FileHandler.getSubstringAfterComma(name, 1)+ "What do you want to da today ?!");
                        System.out.println("1\\Add grade  ");
                        int studentChoice = input.nextInt();
                        if (studentChoice >= 1 && studentChoice <= 1) {
                        switch(studentChoice){
                            case 1:{
                                System.out.println("Enter the name and id: ");
                                String stuname = input.next();
                                int studentid= Student.getStuID("Student\\"+stuname+".txt");
                                System.out.println("Enter the name of course: ");
                                String coursename = input.next();
                                System.out.println("Enter grade: ");
                                int grade = input.nextInt();
                                if(Instructor.addgrade(studentid, coursename, grade)==1){
                                    System.out.println("Add grade succssfuly ");
                                }else{
                                     System.out.println("Add grade Faild ");
                                }
                                break;
                            }
                            default:{
                                System.out.println("Invaild choice : ");
                            } 
                            }//end switch
                        
                        }//end (if) befor (switch)
                        System.out.println("Do you ant to continue ?!");
                        System.out.println("1\\Continue        2\\Logout ");
                        contORout= input.nextInt();
                        if(contORout==2)
                        {
                            Admin d=new Admin();
                            d.toString();
                            admcont=false;
                           
                            
                        }
             }//end while loop  
    }//end instructor     
         
}//end menu method
}//and menu class
