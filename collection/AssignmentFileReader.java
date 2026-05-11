package weeklyassignment.collection;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class AssignmentFileReader {

	public static void main(String[] args)  {
		  File file = new File("C:\\SeleniumAutomation\\Fileread\\Assignment.txt");

	        // Writing lines
	        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
	            bw.write("Java is simple");
	            bw.newLine();
	            bw.write("Threads are powerful");
	            bw.newLine();
	            bw.write("File handling is important");
	            bw.newLine();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // Counters
	        int lineCount = 0;
	        int wordCount = 0;
	        int charCount = 0;
	        String longestWord = "";

	        // Reading back the file
	        System.out.println("Contents of the file:");
	        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                System.out.println(line);

	                // Count lines
	                lineCount++;

	                // Count characters (length of line)
	                charCount += line.length();

	                // Count words
	                String[] words = line.split("\\s+");
	                wordCount += words.length;

	                // Find longest word
	                for (String word : words) {
	                    if (word.length() > longestWord.length()) {
	                        longestWord = word;
	                    }
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // Print statistics
	        System.out.println("Total Lines: " + lineCount);
	        System.out.println("Total Words: " + wordCount);
	        System.out.println("Total Characters: " + charCount);
	        System.out.println("Longest Word: " + longestWord);
	    }
	}