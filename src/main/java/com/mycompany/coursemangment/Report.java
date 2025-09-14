package com.mycompany.coursemangment;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 *
 * @author nada1
 */
 public class Report  {
    private String crsName = "AI";
  
    
    
    public  void startdate(String coursename){
       int line = FileHandler.searchStringInFile("course\\"+coursename+".txt", "Start date:");
       String datefromfile  = FileHandler.readLine("course\\"+coursename+".txt", line);
       String newdate =    FileHandler.getSubstringAfterComma(datefromfile, 1);
       
//       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");  
//       LocalDate date = LocalDate.parse(newdate.trim(), formatter);  
//       LocalDate now = LocalDate.parse("17-12-2023", formatter);
//       LocalDate nowPlus5dayes = now.plusDays(5);
//       
//       if(date.isBefore(now)){
//           System.out.println("!!!!!There is a course that will start soon!!!!!");
//       }
         ZonedDateTime d = ZonedDateTime.parse(newdate);
         ZonedDateTime n = ZonedDateTime.parse("17-12-2023");
         if(d.isAfter(n)){
           System.out.println("!!!!!There is a course that will end soon!!!!!");
       }  
       
       
    }
    
        public  void enddate(String coursename){
       int line = FileHandler.searchStringInFile("course\\"+coursename+".txt", "end date:");
       String datefromfile  = FileHandler.readLine("course\\"+coursename+".txt", line);
       String newdate =    FileHandler.getSubstringAfterComma(datefromfile, 1);
       
       //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");  
       //LocalDate date = LocalDate.parse(newdate, formatter);  
       ZonedDateTime d = ZonedDateTime.parse(newdate);
       //LocalDate now = LocalDate.parse("17-12-2023", formatter);
       ZonedDateTime n = ZonedDateTime.parse("17-12-2023");
       //LocalDate nowPlus5dayes = n.minusDays(5);
       
       if(d.isAfter(n)){
           System.out.println("!!!!!There is a course that will end soon!!!!!");
       }  
       
    }
        
     public  void report(String filename,String coursname){
        if(FileHandler.searchStringInFile(filename,coursname)!=0){
            Report r=new Report() {} ;
            r.startdate(coursname);
            r.enddate(coursname);
        } 
     }

//    DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd-MM-yyyy");
//    private LocalDateTime currentDay = LocalDateTime.of(2023,12,17,0,0);
//    LocalDateTime startDate = LocalDateTime.of(2023,12,17,0,0);
//    LocalDateTime endDate= LocalDateTime.of(2023,12,17,0,0);
//    private  long  durBetCurEnd= ChronoUnit.DAYS.between( this.currentDay,this.endDate);
//    private long durBetCurStr= ChronoUnit.DAYS.between(this.currentDay,this.startDate);
//    public Report() throws ParseException {
//    }
//
//    public void startOrEnd() throws ParseException {
//        String [] endDateArr=new String[20];
//        String [] startDateArr=new String[20];
//
//            Pattern p=Pattern.compile( "(0?[1-9]|[12][0-9]|3[01])[/|-](0?[1-9]|1[0-2])[/|-][0-9]{4}");
//            String line;
//            int flag=0;
//            try{
//                BufferedReader linereader = new BufferedReader(new FileReader(""));
//                int count=0,i=0;
//                while ((line=linereader.readLine())!=null){
//                    Matcher match=p.matcher(line);
//                    while (match.find()){
//                        count++;
//                        if(count%2==0&& match.group()!=null)
//                        {
//                            endDateArr[i]= match.group();
//                        }else
//                        {
//                            startDateArr[i]= match.group();
//                        }
//                        i++;
//                        flag=1;
//                    }
//                }
//                if(flag==0)
//                    System.out.println("the file doesn't contain date " );
//                linereader.close();
//            }
//            catch (IOException e){
//                System.out.println("Error"+e.getMessage());
//            }
//
//        for (int j = 0; j < startDateArr.length && startDateArr[j] != null && endDateArr[j] != null; j++) {
//            System.out.println("startDateArr[" + j + "]: " + startDateArr[j]);
//            System.out.println("endDateArr[" + j + "]: " + endDateArr[j]);
//
//            startDate = LocalDateTime.parse(startDateArr[j]);
//            endDate = LocalDateTime.parse(endDateArr[j]);
//
//            System.out.println("Parsed startDate: " + startDate);
//            System.out.println("Parsed endDate: " + endDate);
//            if (currentDay.isBefore(startDate)&& durBetCurStr<=7) {
//            this.displayCrsStart(startDate);
//        }
//        else {
//            if (currentDay.isAfter(startDate) && currentDay.isBefore(endDate) && durBetCurEnd <= 7) {
//                this.displayCrsEnd(endDate);
//            }
//        }
//        }
//
//    }
//
//    public void displayCrsStart(LocalDateTime startDate ) {
//        System.out.println("!!!!!There is a course that will start soon!!!!!");
//        System.out.println("    Course name\t\tStart date\t\t");
//        System.out.println(  "      "+this.crsName + "\t\t\t\t" +startDate.format(dtf) );
//    }
//
//    public void displayCrsEnd(LocalDateTime endDate) {
//        System.out.println("!!!!!There is a course that will end soon!!!!!");
//        System.out.println("    Course name \t\tEnd date");
//        System.out.println( "       "+this.crsName + "\t\t\t\t" +endDate.format(dtf));
//    }
}
