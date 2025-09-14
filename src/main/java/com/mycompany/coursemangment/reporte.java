/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

/**
 *
 * @author nada1
 */
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.time.temporal.ChronoUnit;
//abstract class reportecourse  implements report {
//
//    private String courseName;
//    private LocalDateTime startDate;
//    private LocalDateTime endDate;
//    private LocalDateTime currentDay;
//    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//    
//    
//
//    public reporte(String courseName, String startDate, String endDate) {
//        this.courseName = courseName;
//        this.startDate = LocalDateTime.parse(startDate, DATE_FORMATTER);
//        this.endDate = LocalDateTime.parse(endDate, DATE_FORMATTER);
//        this.currentDay = LocalDateTime.now();
//    }
//
//    public void displayCourseDetails() {
//        System.out.println("Course Name: " + courseName);
//        System.out.println("Start Date: " + startDate.format(DATE_FORMATTER));
//        System.out.println("End Date: " + endDate.format(DATE_FORMATTER));
//    }
//
//    public void checkCourseStatus() {
//        long daysUntilStart = ChronoUnit.DAYS.between(currentDay, startDate);
//        long daysUntilEnd = ChronoUnit.DAYS.between(currentDay, endDate);
//
//        if (currentDay.isBefore(startDate) && daysUntilStart <= 7) {
//            displayCrsStart();
//        } else if (currentDay.isAfter(startDate) && currentDay.isBefore(endDate) && daysUntilEnd <= 7) {
//            displayCrsEnd();
//        }
//    }
//
//    private void displayCrsStart() {
//        System.out.println("!!!!!There is a course that will start soon!!!!!");
//        displayCourseDetails();
//    }
//
//    private void displayCrsEnd() {
//        System.out.println("!!!!!There is a course that will end soon!!!!!");
//        displayCourseDetails();
//    }
//
//  
//}
//    

