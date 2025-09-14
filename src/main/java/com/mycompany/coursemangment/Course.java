/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

/**
 *
 * @author nada1
 */
import java.io.File;
import java.util.*;


public class Course {
  
 private int id;
 private String name;
 private String instructor;
 private String room;       
 private String branch; 
 private int price;
 private  String parent_course;      
 private String student;       
 private int grade_of_course;            
 private Date end_date = new Date ();
 private Date start_date = new Date ();
 
//  FileHandler course_file = new FileHandler();//FILE
//  course_file.createFile("COURSESFILE");
//  Instructors instructor_obj= new Instructors();//shahd bahaa
//  Students student_obj = new Students();//nada
 
 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getParent_course() {
        return parent_course;
    }

    public void setParent_course(String parent_course) {
        this.parent_course = parent_course;
    }

    public String getStudent() {
        return student;
    }

    public void setStudent(String student) {
        this.student = student;
    }

    public int getGrade_of_course() {
        return grade_of_course;
    }

//    public void setGrade_of_course(double grade_of_course) {
//        this.grade_of_course = grade_of_course;
//    }

    public void setGrade_of_course(int grade_of_course) {
        this.grade_of_course = grade_of_course;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public Date getStart_date() {
        return start_date;
    }

    public void setStart_date(Date start_date) {
        this.start_date = start_date;
    }

   /* public ArrayList<String> getCourese_list() {
        return courese_list;
    }*/

    /*public void setCourese_list(ArrayList<String> courese_list) {
        this.courese_list = courese_list;*/
    
    
  public Course(){
      
  }
  
  public Course (String name  ,String instructor,String room,String branch,String parent_course,int grade_of_course,int price){
  this.name =name;
  //this.id=id;
  this.instructor=instructor;
  this.room=room;
  this.branch=branch;
  this. parent_course=parent_course;
  //this.student=student;
  this.grade_of_course = grade_of_course;
  this.price=price;
 }
 

 
  
    
    public int addCourse (){
        String path="Course\\";
        id=FileHandler.GnerateID("Course")+1;
        String filename = path.concat(this.getName()+".txt");
        FileHandler.createFile(filename);
        if(FileHandler.createFile(filename)==1 ||FileHandler.createFile(filename)==2 ){
            FileHandler.writeLine(filename, "ID: "+id);
            FileHandler.writeLine(filename, "name: "+this.getName());
            FileHandler.writeLine(filename, "Instructor: "+this.getInstructor());
            FileHandler.writeLine(filename, "Room: "+this.getRoom());
            FileHandler.writeLine(filename, "price: "+this.getPrice());
            FileHandler.writeLine(filename, "braunch : "+this.getBranch());
            FileHandler.writeLine(filename, "parent course: "+this.getParent_course());
            FileHandler.writeLine(filename, "Start date: "+this.getStart_date());
            FileHandler.writeLine(filename, "end date: "+this.getEnd_date());
            return 1;
        }else{
            return 0;
        }
        
    }
    
    public static int updateCoursInfo (String filename ,String feildTOShange ,String newInfo){
       ArrayList<String> listCorseInfo= new ArrayList<>();
       listCorseInfo = FileHandler.reedInFolder("course\\",filename);
       for (int i = 0; i < listCorseInfo.size(); i++) {
         String element = listCorseInfo.get(i);
            
            if(element.contains(feildTOShange)){
            FileHandler.substituteString("course\\"+filename+".txt", element,feildTOShange+" : " +newInfo);
            //System.out.println("succsseful");
            return 1;
        }
         
      }
       return 0;
    }

// public void update_course(String new_course, int id,String old_course){
//      deleteLineWithString("COURSESFILE", old_course);
//      writeLine("COURSESFILE",new_course );
//      System .out.println (new_name +"coures has updated successfully");
// }

    
   public static int deleteCourse(String name){
        
        if(FileHandler.deleteFile("course\\"+name+".txt")==1){
             FileHandler.serchinfolder(name);
             return 1;
        }else{
            return 0;
        }
   }
 
    public static void ShowAllInstructors(){
        ArrayList<String> listName= new ArrayList<>();
        listName = FileHandler.reedInFolder("Instructor\\",2);
        for (int i = 0; i < listName.size(); i++) {
         String element = listName.get(i);
         System.out.println("Instructor ["+(i+1)+"]"+FileHandler.getSubstringAfterComma(element, 1));
      }
    }
    public static void ShowallStudents(){
        ArrayList<String> listName= new ArrayList<>();
        listName = FileHandler.reedInFolder("Student\\",2);
        for (int i = 0; i < listName.size(); i++) {
         String element = listName.get(i);
         System.out.println("Student ["+(i+1)+"]"+FileHandler.getSubstringAfterComma(element, 1));
      }
    }
    
      public static void Showallcourses(){
        ArrayList<String> listName= new ArrayList<>();
        listName = FileHandler.reedInFolder("course\\",2);
        for (int i = 0; i < listName.size(); i++) {
         String element = listName.get(i);
         System.out.println("cuorse ["+(i+1)+"]"+FileHandler.getSubstringAfterComma(element, 1));
      }
    }
}

