package com.johnscodinglab;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

abstract public class ExtractorReport {
    public abstract Pattern getPattern();

    public abstract String getReportName();

    public String parse(String path) throws FileNotFoundException {
        File file = new File(path);
        String output = "";
        Scanner scanner = new Scanner(file);
        if (scanner.hasNext()) {
            scanner.nextLine();
        } else {
            return "Empty File";
        }

        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            Matcher matcher = getPattern().matcher(line);

            boolean matches = matcher.matches();
            if (matches) {
                output += line + "\n";
            }
        }
        return output.isBlank() ? "Empty file" : output;
    }

    public void prepareAndSendReport(String path) throws FileNotFoundException {
        System.out.println("Report for " + getReportName());
        String report = parse(path);
        System.out.println(report);
        System.out.println("End of report for " + getReportName());
    }
}
