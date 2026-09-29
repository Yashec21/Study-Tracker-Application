package com.yash.studytracker;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

////////////////////////////////////////////////////////////
//
// Class : StudyTracker
//
// Description : Manages study logs and provides operations
//               for insertion, display, summary and CSV export.
//
// Date :        29/09/2026
//
// Author:       Yash Pralhad Patil
//
////////////////////////////////////////////////////////////

public class StudyTracker
{
    public ArrayList <StudyLog> Database;

    public StudyTracker()
    {
        Database = new ArrayList<StudyLog>();
    }

    public void InsertLog()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-----------------------------------------");
        System.out.println("---- Enter the details of your study ----");
        System.out.println("-----------------------------------------");

        LocalDate lobj = LocalDate.now();

        System.out.println("We are entering the date as : "+lobj);

        System.out.println("Enter the name of subject like C/C++/Java etc");
        String sub = sobj.nextLine();

        System.out.println("Enetr the time period of your study : ");
        double dur = sobj.nextDouble();

        // Issue resolved
        sobj.nextLine();
        
        System.out.println("Please provide the description of your study : ");
        String desc = sobj.nextLine();

        StudyLog studyobj = new StudyLog(lobj, sub, dur, desc);

        Database.add(studyobj);

        System.out.println("Study log gets inserted succesfully");
        
        System.out.println("-----------------------------------------");
    }

    public void DisplayLog()
    {
        System.out.println("-----------------------------------------");
        
        if(Database.isEmpty())
        {
            System.out.println("Nothing to display - database is empty");
            System.out.println("-----------------------------------------");
            
            return;
        }

        System.out.println("-Log Report of Marvellous Study Tracker- ");
        System.out.println("-----------------------------------------");
 
        for(StudyLog s : Database)
        {
            System.out.println(s);
        }

        System.out.println("-----------------------------------------");

    }

    public void ExportToCSV()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the name that you want to create for CSV file");
        String FileName = sobj.nextLine();
        
        System.out.println("-----------------------------------------");
        
        if(Database.isEmpty())
        {
            System.out.println("Nothing to export - database is empty");
            System.out.println("-----------------------------------------");
            
            return;
        }

        try(FileWriter fwobj = new FileWriter(FileName))
        {
            fwobj.write("Date,Subject,Duration of study,Description of study\n");

            for(StudyLog s : Database)
            {
                fwobj.write(s.getDate()+","+
                s.getSubject()+","+
                s.getDuration()+","+
                s.getDescription()+"\n");
            }

            System.out.println("Data gets exported to CSV succesfully");

            System.out.println("-----------------------------------------");
        }
        catch(IOException iobj)
        {
            System.out.println(iobj);
        }
        catch(Exception eobj)
        {
            System.out.println(eobj);
        }
    }

    public void SummaryByDate()
    {
        System.out.println("-----------------------------------------");
        System.out.println(" Summary by Date from study tracker ");
        System.out.println("-----------------------------------------");
        
        TreeMap <LocalDate, Double> tobj = new TreeMap<LocalDate,Double>();

        LocalDate lobj = null;

        double d = 0.0;

        double old = 0.0;

        for(StudyLog s : Database)
        {
            lobj = s.getDate();
            d = s.getDuration();

            if(tobj.containsKey(lobj))
            {
                old = tobj.get(lobj);
                tobj.put(lobj, d+old);
            }
            else
            {
                tobj.put(lobj, d);
            }
        }

        // Display the details as per date
        for(LocalDate l : tobj.keySet())
        {
            System.out.println("Date : "+l+" Total Study Duration : "+tobj.get(l));
        }

        System.out.println("-----------------------------------------");
    }

    public void SummaryBySubject()
    {
        System.out.println("-----------------------------------------");
        System.out.println(" Summary by Subject from study tracker ");
        System.out.println("-----------------------------------------");
        
        TreeMap <String, Double> tobj = new TreeMap<String,Double>();

        String sobj = null;

        double d = 0.0;

        double old = 0.0;

        for(StudyLog s : Database)
        {
            sobj = s.getSubject();
            d = s.getDuration();

            if(tobj.containsKey(sobj))
            {
                old = tobj.get(sobj);
                tobj.put(sobj, d+old);
            }
            else
            {
                tobj.put(sobj, d);
            }
        }

        // Display the details as per subject

        for(String str : tobj.keySet())
        {
            System.out.println("Subject : "+str+" Total Study Duration : "+tobj.get(str));
        }

        System.out.println("-----------------------------------------");
    }
}
