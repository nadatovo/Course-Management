/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.coursemangment;

/**
 *
 * @author nada1
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class FileHandler {
       /* Creates file only if not exist */  
    public static int createFile(String fileName) {
        File file = new File(fileName);

        try {
            if (file.createNewFile()) {
                  return 1;
            } else {
                  return 2;
            }
        } catch (IOException e) {
              return 0;
        }
    }
    
    /* Delete file if exist */
    public static int deleteFile(String fileName) {
        File file = new File(fileName);

        if (file.exists()) {
            if (file.delete()) {
                  return 1;
            } else {
                  return 2;
            }
        } else {
              return 0;
        }
    }
    
    
    
    
    /* Check if file is already existed or not*/
    public static boolean doesFileExist(String fileName) {
        File file = new File(fileName);
        return file.exists();
    }
    
    
    
    
    /* Write a new line to file (without overwriting) */
    public static void writeLine(String fileName, String sentence) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(sentence + "\n");
        } catch (IOException e) {
        }
    }
    
    /* Read a line from file (using line number) */
    public static String readLine(String fileName, int lineNumber) {
         try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
             String line;
             int currentLine = 0;

             while ((line = reader.readLine()) != null) {
                 currentLine++;

                 if (currentLine == lineNumber) {
                     return line; // Return the line when the desired line number is reached
                 }
             }
         } catch (IOException e) {
             System.out.println("An error occurred while reading the file.");
             e.printStackTrace();
         }

         return null; // Return null if the specified line number is not found
    }

    
    
    
    /* Check if a given string is found or not */
    public static int searchStringInFile(String fileName, String targetString) {
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int currentLine = 0;

            while ((line = reader.readLine()) != null) {
                currentLine++;

                if ( line.contains(targetString)) {
                    return currentLine; 
                }
            }

        } catch (IOException e) {
        }

        return 0;
    }
    
    /* Check if a given string is found or not in a specific line */
    public static boolean searchStringInSpecificLine(String fileName, int lineNumber, String targetString) {
        if (lineNumber < 1) {
            return false;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int currentLine = 0;

            while ((line = reader.readLine()) != null) {
                currentLine++;

                if (currentLine == lineNumber && line.contains(targetString)) {
                    return true; 
                }
            }
        } catch (IOException e) {
        }

        return false; // Target string not found in the specified line
    }

    
    
    
    /* Substitude a given string with another */
    public static void substituteString(String fileName, String oldString, String newString) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName));
             BufferedWriter writer = new BufferedWriter(new FileWriter("temp.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String modifiedLine = line.replaceAll(oldString, newString);

                // Write the modified line to a temporary file
                writer.write(modifiedLine);
                writer.newLine();
            }
        } catch (IOException e) {
        }

        Path tempPath = Path.of("temp.txt");
        Path originalPath = Path.of(fileName);

        try {
            Files.move(tempPath, originalPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
        }
    }
    
    
    
    
    
    /* Delete the whole line at which a specfic String exists */
    public static boolean deleteLineWithString(String fileName, String targetString) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName));
             BufferedWriter writer = new BufferedWriter(new FileWriter("temp.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                // Skip the line if it contains the target string
                if (line.contains(targetString)) {
                    continue;
                }

                // Write the line to a temporary file
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
        }

        // Rename the temporary file to the original file
        Path tempPath = Path.of("temp.txt");
        Path originalPath = Path.of(fileName);

        try {
            Files.move(tempPath, originalPath, StandardCopyOption.REPLACE_EXISTING);
              return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        
    }
   
    public static String getSubstringAfterComma(String inputString, int commaNumber) {
        if (commaNumber < 1) {
            return null;
        }

        int commaCount = 0;
        int currentIndex = 0;
        int startPos = -1;

        while (currentIndex < inputString.length() && commaCount < commaNumber) {
            if (inputString.charAt(currentIndex) == ':') {
                commaCount++;

                if (commaCount == commaNumber) {
                    startPos = currentIndex + 1;
                }
            }
            currentIndex++;
        }

        if (startPos != -1) {
            return inputString.substring(startPos);
        } else {
            return null;
        }
    }
    

    
    //عمايل ايديا 
    private static int id=2000;
    
 
     public static int GnerateID(String foldername){
        File folder = new File(foldername);
        File[] listOfFiles = folder.listFiles();
        return listOfFiles.length;
    }
     
     public static String serchinfolder(String foldername,String Word){
    //String s=Integer.toString(id);
    // Create a File object for the folder
    File folder = new File(foldername);

    // List all the files in the folder
    File[] listOfFiles = folder.listFiles();

    // Print the names of the files
    for (int i = 0; i < listOfFiles.length; i++) {
         String filename = listOfFiles[i].getName();
         if(FileHandler.searchStringInFile(foldername+"\\"+filename, Word)!=0){
             return filename;
         }
    }
     return null;
    }
     
    public static int serchinfolder(String Word){
    //String s=Integer.toString(id);
    // Create a File object for the folder
    File folder = new File("Student");

    // List all the files in the folder
    File[] listOfFiles = folder.listFiles();

    // Print the names of the files
    for (int i = 0; i < listOfFiles.length; i++) {
         String filename = listOfFiles[i].getName();
         if(FileHandler.searchStringInFile("Student\\"+filename, Word)!=0){
            FileHandler.deleteLineWithString("Student\\"+filename, Word);
            return 1;
         }
    }
     return 0;
    }
     
     
    public static ArrayList<String> reedInFolder(String foldername,int line ){
    ArrayList<String> stringArray = new ArrayList<>();
    String name;
    // Create a File object for the folder
    File folder = new File(foldername);

    // List all the files in the folder
    File[] listOfFiles = folder.listFiles();

    // Print the names of the files
    for (int i = 0; i < listOfFiles.length; i++) {
         String filename = listOfFiles[i].getName();
         name = FileHandler.readLine(foldername+"\\"+filename, line);
         stringArray.add(name);
    }
      return stringArray;

    }
    
    public static ArrayList<String> reedInFolder(String foldername,String filenameToRead ){
    ArrayList<String> stringArray = new ArrayList<>();
    
    // Create a File object for the folder
    File folder = new File(foldername);

    // List all the files in the folder
    File[] listOfFiles = folder.listFiles();

    
    for (int i = 0; i < listOfFiles.length; i++) {
         String filename = listOfFiles[i].getName();
         if(filename.contains(filenameToRead)){
             String Line;
              try {
                 File file=new File(foldername+filename);
                 Scanner fr = new Scanner(file);
                  while(fr.hasNextLine())
                  {   
                  Line = fr.nextLine();
                  stringArray.add(Line);
                  } 
                  fr.close();
                  } catch (Exception ex) {
                   System.out.println("Exception : " + ex.getMessage());
                  }
             
                 }
         
    }
      return stringArray;

    }
     
}
