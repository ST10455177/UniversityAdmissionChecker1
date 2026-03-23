package com.mycompany.universityadmission;

class Calculator
{
    public String CaculateAverage(String name, int age, double average, boolean mathPassed)
    {
        String message = "";
        
        if (average >= 70 && mathPassed == true)
        {
            message = "ACCEPTED";
        }
        else if (average >= 60 && mathPassed == true)
        {
            message = "WAITLISTED";
        }
        
        if (average < 60 || mathPassed == false)
        {
            message = "REJECTED";
        }
        
        if (age < 17)
        {
            message = "NOT NEGOTIABLE";
        }
        else if (average >= 85)
        {
            message = "SCHOLARSHIP CANDIDATE";
        }
        
        return message;
    }
}