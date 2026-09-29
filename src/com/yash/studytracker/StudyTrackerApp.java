package com.yash.studytracker;

import java.util.*;

////////////////////////////////////////////////////////////////////
//
// Class : StudyTrackerApp (main class)
//
// Description :   Main class of the Study Tracker application.
//                Handles user interaction and menu operations.
//
// Date :         29/09/2026
//
// Author:        Yash Pralhad Patil
//
//////////////////////////////////////////////////////////////////////

public class StudyTrackerApp
{
    public static void main(String A[])
    {
        int iChoice = 0;

        StudyTracker stobj = new StudyTracker();
        Scanner sobj = new Scanner(System.in);

        System.out.println("-----------------------------------------");
        System.out.println("-- Welcome to Marvellous Study Tracker --");
        System.out.println("-----------------------------------------");

        do
        {
            System.out.println("-----------------------------------------");
            System.out.println("Please select appropriate option : ");
            System.out.println("-----------------------------------------");
            
            System.out.println("1 : Insert new study log");
            System.out.println("2 : View all study logs");
            System.out.println("3 : Export study log to CSV");
            System.out.println("4 : Summary of study log by date");
            System.out.println("5 : Summary of study log by subject");
            System.out.println("6 : Exit the application");
            
            System.out.println("-----------------------------------------");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                // Insert new log
                case 1:
                    stobj.InsertLog();
                    break;
                
                // View all study logs
                case 2:
                    stobj.DisplayLog();
                    break;
                  
                // Export to CSV
                case 3:
                    stobj.ExportToCSV();
                    break;
                
                // Summary by date
                case 4:
                    stobj.SummaryByDate();
                    break;
                 
                // Summary by subject
                case 5:
                    stobj.SummaryBySubject();
                    break;
                
                // Terminate the project    
                case 6:
                    break;
                 
                default:
                    System.out.println("Please enter valid option");
                    break;
            }

        }while(iChoice != 6);

        System.out.println("-----------------------------------------");
        System.out.println("----- Thank for using Study Tracker -----");
        System.out.println("-----------------------------------------");

    }   // End of main
}       // End of class