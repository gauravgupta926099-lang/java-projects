package babyNames;

/**
 * Analytics for baby name CSV data.
 * @author Duke Software Team (Modified)
 */
import edu.duke.*;
import org.apache.commons.csv.*;
import java.io.*;

public class BabyBirths {
    
    public void printNames() {
        FileResource fr = new FileResource();
        for (CSVRecord record : fr.getCSVParser(false)) {
            int numBorn = Integer.parseInt(record.get(2));
            if (numBorn <= 100) {
                System.out.println("Name " + record.get(0) + " Gender " + record.get(1) + " Num Born " + record.get(2));
            }
        }
    }
    
    public void totalBirths() {
        int total = 0, m = 0, f = 0, mNames = 0, fNames = 0;
        FileResource fr = new FileResource();
        CSVParser parser = fr.getCSVParser(false);
        for (CSVRecord record : parser) {
            if ((record.get(1)).equalsIgnoreCase("F")) {
                f = f + Integer.parseInt(record.get(2));
                fNames++;
            } else {
                m = m + Integer.parseInt(record.get(2));
                mNames++;
            }
        }
        total = m + f;
        System.out.println("total no.of males=" + m);
        System.out.println("total no.of females=" + f);
        System.out.println("total no.of male names=" + mNames);
        System.out.println("total no.of female names=" + fNames);
        System.out.println("total no.of people=" + total);
        System.out.println("total no.of people names=" + (fNames + mNames));
    }
    
    public int getRank(int year, String name, String gender) {
        int rank = 1;
        FileResource fr = new FileResource("C:\\Users\\hp\\Documents\\gaurav certificates\\project files\\babyNames\\data\\yob" + year + ".csv");
        CSVParser parser = fr.getCSVParser(false);
        for (CSVRecord record : parser) {
            if ((record.get(1)).equalsIgnoreCase(gender)) {
                if ((record.get(0)).equalsIgnoreCase(name)) {
                    return rank;
                }
                rank++;
            }
        }
        return -1;
    }
    
    public String getName(int year, int rank, String gender) {
        int r = 1;
        FileResource fr = new FileResource("C:\\Users\\hp\\Documents\\gaurav certificates\\project files\\babyNames\\data\\yob" + year + ".csv");
        CSVParser parser = fr.getCSVParser(false);
        for (CSVRecord record : parser) {
            if (gender.equalsIgnoreCase(record.get(1))) {
                if (r == rank) {
                    return record.get(0);
                }
                r++;
            }
        }
        return "NO NAME";
    }
    
    public void whatIsNameInYear(String name, int year, int newYear, String gender) {
        int rank = getRank(year, name, gender);
        if (rank != -1) {
            System.out.println(getName(newYear, rank, gender));
        } else {
            System.out.println("nothing");
        }
    }
    
    public int yearOfHighestRank(String name, String gender) {
        int rankyear = -1, rank = -1;
        for (int i = 1880; i <2014; i++) {
            int r = getRank(i, name, gender);
            if (r != -1) {
                if (rank < 0 || rank > r) {
                    rankyear = i;
                    rank = r;
                }
            }
        }
        if (rank == -1) return -1;
        else return rankyear ;
    }
    
    public double getAverageRank(String name, String gender) {
        int avg = 0;
        int l = 0;
        for (int i = 1880; i <= 2014; i++) {
            int r = getRank(i, name, gender);
            if (r != -1) {
                avg = avg + r;
                l++;
            }
        }
        if (l == 0) {
            return -1.0;
        } else {
            return ((double) avg) / l;
        }
    } 
    
    public int getTotalBirthsRankedHigher(int year, String name, String gender) {
        int totalBirths = 0;
        FileResource fr = new FileResource("C:\\Users\\hp\\Documents\\gaurav certificates\\project files\\babyNames\\data\\yob" + year + ".csv");
        CSVParser parser = fr.getCSVParser(false);
        
        for (CSVRecord record : parser) {
            // First, make sure we are looking at the correct gender
            if (record.get(1).equalsIgnoreCase(gender)) {
                
                // If we hit the target name, we stop entirely and return our sum
                if (record.get(0).equalsIgnoreCase(name)) {
                    return totalBirths;
                }
                
                // Otherwise, add this baby's birth count to our total running sum
                totalBirths += Integer.parseInt(record.get(2));
            }
        }
        
        // If the loop finished and we never found the name, return 0 (or whatever default behavior you prefer)
        return totalBirths;
    }
}
