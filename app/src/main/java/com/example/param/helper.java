package com.example.param;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class helper {
    public static  int difference_In_Time;
    public static int  difference_In_Seconds;
    public static int  difference_In_Minutes;
    public static  int  difference_In_Hours;
    public static   int  difference_In_Years;
    public static  int  difference_In_Days;
    private static String total;

    public static String
    findDifference(String start_date,
                   String end_date,String fare)
    {

        // SimpleDateFormat converts the
        // string format to date object
        SimpleDateFormat sdf
                = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss");

        // Try Block
        try {

            // parse method is used to parse
            // the text from a string to
            // produce the date
            Date d1 = sdf.parse(start_date);
            Date d2 = sdf.parse(end_date);

            // Calucalte time difference
            // in milliseconds
            difference_In_Time
                    = (int) (d2.getTime() - d1.getTime());

            // Calucalte time difference in
            // seconds, minutes, hours, years,
            // and days
          difference_In_Seconds
                    = (difference_In_Time
                    / 1000)
                    % 60;

            difference_In_Minutes
                    = (difference_In_Time
                    / (1000 * 60))
                    % 60;

             difference_In_Hours
                    = (difference_In_Time
                    / (1000 * 60 * 60))
                    % 24;

           difference_In_Years
                    = (int)(difference_In_Time
                    / (1000l * 60 * 60 * 24 * 365));

             difference_In_Days
                    = (difference_In_Time
                    / (1000 * 60 * 60 * 24))
                    % 365;

            // Print the date difference in
            // years, in days, in hours, in
            // minutes, and in seconds

            System.out.print(
                    "Difference "
                            + "between two dates is: ");

            System.out.println(
                    difference_In_Years
                            + " years, "
                            + difference_In_Days
                            + " days, "
                            + difference_In_Hours
                            + " hours, "
                            + difference_In_Minutes
                            + " minutes, "
                            + difference_In_Seconds
                            + " seconds");

            int f=Integer.parseInt(fare);
            int time=0;
            if(difference_In_Hours==0||difference_In_Minutes>0||difference_In_Seconds>0)
                time+=1;
            time+=(difference_In_Days*24)+(difference_In_Hours);

            f= (time*f);
            System.out.println("fare "+f+" time "+time);
            total=String.valueOf(f);

        }

        // Catch the Exception
        catch (ParseException e) {
            e.printStackTrace();
            System.out.println(e.getMessage()+"@@@helper");
        }
        return total;
    }



}
