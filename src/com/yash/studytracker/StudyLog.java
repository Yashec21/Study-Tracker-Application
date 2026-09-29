package com.yash.studytracker;

import java.time.LocalDate;

////////////////////////////////////////////////////////////
//
// Class : StudyLog
//
// Description : Represents a single study log containing
//               date, subject, duration and description.
//
// Date :        29/09/2026
//
// Author:       Yash Pralhad Patil
//
////////////////////////////////////////////////////////////

public class StudyLog
{
    private LocalDate Date;
    private String Subject;
    private double Duration;
    private String Description;

    public StudyLog(LocalDate a, String b, double c, String d)
    {
        this.Date = a;
        this.Subject = b;
        this.Duration = c;
        this.Description = d;
    }

    @Override
    public String toString()
    {
        return Date + " | " + Subject + " | " + Duration + " | " + Description;
    }

    public LocalDate getDate()
    {
        return this.Date;
    }

    public String getSubject()
    {
        return this.Subject;
    }

    public double getDuration()
    {
        return this.Duration;
    }

    public String getDescription()
    {
        return this.Description;
    }
}
