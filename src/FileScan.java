import javax.swing.*;
import java.io.*;
import java.util.Scanner;

class FileScan {

    public static void main(String[] args) {

        File fileToScan = null;


        if (args.length > 0) {
            fileToScan = new File(args[0]);

            if (!fileToScan.exists()) {
                System.out.println("ERROR: File not found -> " + args[0]);
                return;
            }

            System.out.println("Scanning file from command line: " + args[0]);
        }
        else {

            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("."));

            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
                System.out.println("Interactive selection: " + fileToScan.getName());
            } else {
                System.out.println("No file selected. Exiting.");
                return;
            }
        }


        try {
            Scanner input = new Scanner(fileToScan);

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            while (input.hasNextLine()) {
                String line = input.nextLine();
                lineCount++;
                charCount += line.length();
                String[] words = line.trim().split("\\s+");

                if (!line.trim().isEmpty())
                    wordCount += words.length;
            }

            input.close();

            System.out.println("\n---- Scan Results ----");
            System.out.println("Lines:      " + lineCount);
            System.out.println("Words:      " + wordCount);
            System.out.println("Characters: " + charCount);
            System.out.println("----------------------");

        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}