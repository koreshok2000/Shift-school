package com.company;

import com.sun.xml.internal.ws.protocol.soap.MessageCreationException;

import java.io.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        BufferedReader reader;
        String newline;
        int testint;
        float testfloat;
        String filename = "";
        String filepath = null;
        boolean Sstatistic = Boolean.FALSE;
        boolean Fstatistic = Boolean.FALSE;
        int key;
        String datatype;
        int infosumm = 0;
        int infomax;
        int infomin;
        int infoaverage;
        float infomaxfloat;
        float infominfloat;
        float infosummfloat = 0;
        float infoaveragefloat;
        boolean Tempamodefloats = Boolean.FALSE;
        boolean Tempamodeintegers = Boolean.FALSE;
        boolean Tempamodestrings = Boolean.FALSE;
        boolean TestonRealityName = Boolean.TRUE;
        boolean filenametest = Boolean.FALSE;

        ArrayList<String> tempmainarray = new ArrayList<>();
        ArrayList<String> temparraystring = new ArrayList<>();
        ArrayList<Integer> temparrayinteger = new ArrayList<>();
        ArrayList<Float> temparrayfloat = new ArrayList<>();
        File filestring = null;
        File fileinteger = null;
        File filefloat = null;


        for (key = 0; key < args.length; key++) {
            switch (args[key]) {

                case "-p":
                    filename = args[key + 1];
                    filenametest = Boolean.TRUE;
                    key++;

                    break;

                case "-s":
                    Sstatistic = Boolean.TRUE;
                    break;

                case "-f":
                    Fstatistic = Boolean.TRUE;
                    break;

                case "-a":
                    Tempamodeintegers = Boolean.TRUE;
                    Tempamodefloats = Boolean.TRUE;
                    Tempamodestrings = Boolean.TRUE;
                    break;

                case "-o":
                    filepath = args[key + 1];
                    key++;
                    break;

                default:
                    tempmainarray.add(args[key]);

            }

        }
        if (Fstatistic) {
            Sstatistic = Boolean.FALSE;
        }
        if (filenametest) {
            try {
                File testfile = new File(filename);
                if (testfile.createNewFile()) {
                    testfile.delete();
                }
            } catch (IOException exception) {
                TestonRealityName = Boolean.FALSE;
                System.out.println("    WARNING! An error occurred, the file could not be created, there may be a problem with the prefix");

            }
        }
        if (TestonRealityName) {
            for (int i = 0; i < tempmainarray.size(); i++) {

                try {

                    reader = new BufferedReader(new FileReader(tempmainarray.get(i)));
                    newline = reader.readLine();


                    while (newline != null) {
                        datatype = "String";
                        try {
                            testint = Integer.parseInt(newline);
                            if (testint == Integer.parseInt(newline)) {
                                datatype = "Integer";
                            }
                        } catch (NumberFormatException exception) {
                        }
                        try {
                            testfloat = Float.parseFloat(newline);
                            if (testfloat == Float.parseFloat(newline) & testfloat <= Float.MAX_VALUE & testfloat >= Float.MIN_VALUE & !datatype.equals("Integer")) {
                                datatype = "Float";
                            }
                        } catch (NumberFormatException exception) {

                        }

                        switch (datatype) {
                            case "String":
                                try {
                                    filestring = new File(filename + "Strings.txt");
                                    if (filestring.createNewFile()) {
                                        FileWriter writer = new FileWriter(filename + "Strings.txt", true);
                                        writer.write(newline);
                                        writer.write(System.lineSeparator());
                                        writer.close();

                                        Tempamodestrings = Boolean.TRUE;


                                    } else {
                                        if (Tempamodestrings == Boolean.FALSE) {
                                            Tempamodestrings = Boolean.TRUE;
                                            if (filestring.delete()) {
                                                try {
                                                    FileWriter writer = new FileWriter(filename + "Strings.txt", true);
                                                    writer.write(newline);
                                                    writer.write(System.lineSeparator());
                                                    writer.close();
                                                } catch (IOException exception) {
                                                    System.out.println("    Failed to overwrite file!" + filename + "Strings.txt");
                                                }
                                            }
                                        } else {
                                            try {
                                                FileWriter writer = new FileWriter(filename + "Strings.txt", true);
                                                writer.write(newline);
                                                writer.write(System.lineSeparator());
                                                writer.close();
                                            } catch (IOException exception) {
                                                System.out.println("    Failed to write data to file"+ filename + "Strings.txt");
                                            }

                                        }
                                    }

                                    temparraystring.add(newline);

                                } catch (MessageCreationException exception) {
                                    System.out.println("Invalid file name has been entered, please check the name of this file");
                                } catch (IndexOutOfBoundsException exception) {
                                    System.out.println("Empty element -" + tempmainarray.get(i));
                                }

                                break;
                            case "Integer":
                                try {
                                    fileinteger = new File(filename + "Integers.txt");
                                    if (fileinteger.createNewFile()) {
                                        FileWriter writer = new FileWriter(filename + "Integers.txt", true);
                                        writer.write(newline);
                                        writer.write(System.lineSeparator());
                                        writer.close();
                                        Tempamodeintegers = Boolean.TRUE;


                                    } else {
                                        if (Tempamodeintegers == Boolean.FALSE) {
                                            Tempamodeintegers = Boolean.TRUE;
                                            if (fileinteger.delete()) {
                                                try {
                                                    FileWriter writer = new FileWriter(filename + "Integers.txt", true);
                                                    writer.write(newline);
                                                    writer.write(System.lineSeparator());
                                                    writer.close();
                                                } catch (IOException exception) {
                                                    System.out.println("    Failed to overwrite file!" + filename + "Integers.txt");
                                                }
                                            }
                                        } else {
                                            try {
                                                FileWriter writer = new FileWriter(filename + "Integers.txt", true);
                                                writer.write(newline);
                                                writer.write(System.lineSeparator());
                                                writer.close();
                                            } catch (IOException exception) {
                                                System.out.println("    Failed to write data to file"+ filename + "Integers.txt");
                                            }

                                        }
                                    }
                                    int templine = Integer.parseInt(newline);
                                    temparrayinteger.add(templine);

                                } catch (MessageCreationException exception) {
                                    System.out.println("Invalid file name has been entered, please check the name of this file");
                                } catch (IndexOutOfBoundsException exception) {
                                    System.out.println("Empty element -" + tempmainarray.get(i));
                                }

                                break;

                            case "Float":
                                try {
                                    filefloat = new File(filename + "Floats.txt");
                                    if (filefloat.createNewFile()) {
                                        FileWriter writer = new FileWriter(filename + "Floats.txt", true);
                                        writer.write(newline);
                                        writer.write(System.lineSeparator());
                                        writer.close();
                                        Tempamodefloats = Boolean.TRUE;


                                    } else {
                                        if (Tempamodefloats == Boolean.FALSE) {
                                            Tempamodefloats = Boolean.TRUE;
                                            if (filefloat.delete()) {

                                                try {
                                                    FileWriter writer = new FileWriter(filename + "Floats.txt", true);
                                                    writer.write(newline);
                                                    writer.write(System.lineSeparator());
                                                    writer.close();
                                                } catch (IOException exception) {
                                                    System.out.println("    Failed to overwrite file!" + filename + "Floats.txt");
                                                }
                                            }
                                        } else {
                                            try {
                                                FileWriter writer = new FileWriter(filename + "Floats.txt", true);
                                                writer.write(newline);
                                                writer.write(System.lineSeparator());
                                                writer.close();
                                            } catch (IOException exception) {
                                                System.out.println("    Failed to write data to file"+ filename + "Floats.txt");
                                            }

                                        }
                                    }

                                    float templinef = Float.parseFloat(newline);
                                    temparrayfloat.add(templinef);
                                } catch (IndexOutOfBoundsException exception) {
                                    System.out.println("Empty element -" + tempmainarray.get(i));
                                } catch (MessageCreationException exception) {
                                    System.out.println("Invalid file name has been entered, please check the name of this file");
                                }

                                break;
                            default:

                        }
                        newline = reader.readLine();
                    }


                } catch (FileNotFoundException exepction) {
                    System.out.println("    WARNING!    File " + tempmainarray.get(i) + " not found and will not be processed.");
                } catch (IOException exception) {
                    System.out.println("WARNING! An error occurred, the problem may be in the incorrect prefix name, try changing the prefix            ");

                } catch (NumberFormatException exception) {
                    System.err.println("    NumberFormatException error");
                }

            }
        }
        if (filepath != null) {
            try {
                File newfilestring = new File(filepath + "\\" + filename + "Strings.txt");
                if (filestring.renameTo(newfilestring)) {

                } else {
                    System.out.println("    Failed to change directory");
                }
            } catch (NullPointerException exception) {
                System.out.println("    Exception. " + filestring + " is null");
            }
            try {
                File newfilestring = new File(filepath + "\\" + filename + "Integers.txt");
                if (fileinteger.renameTo(newfilestring)) {
                } else {
                    System.out.println("    Failed to change directory");
                }

            } catch (NullPointerException exception) {

                System.out.println("    Exception. " + fileinteger + " is null");
            }

            try {
                File newfilestring = new File(filepath + "\\" + filename + "Floats.txt");
                if (filefloat.renameTo(newfilestring)) {
                } else {
                    System.out.println("    Failed to change directory");
                }
            } catch (NullPointerException exception) {

                System.out.println("    Exception. " + filefloat + " is null");
            }

        }


        if (Sstatistic == Boolean.TRUE) {
            System.out.println("");
            System.out.println("    Strings brief statistic: \n" + "        total pcs - " + temparraystring.size());
            System.out.println("");


            System.out.println("    Integers brief statistic: \n" + "        total pcs - " + temparrayinteger.size());
            System.out.println("");


            System.out.println("    Floats brief statistic: \n" + "         total pcs - " + temparrayfloat.size());
            System.out.println("");
        }


        if (Fstatistic == Boolean.TRUE) {
            try {
                infomax = temparraystring.get(0).length();
                infomin = temparraystring.get(0).length();
                for (int i = 0; i < temparraystring.size(); i++) {
                    if (infomax < temparraystring.get(i).length()) {
                        infomax = temparraystring.get(i).length();
                    }

                    if (infomin > temparraystring.get(i).length()) {
                        infomin = temparraystring.get(i).length();
                    }

                }


                System.out.println("");
                System.out.println("    Strings full statistic: ");
                System.out.println("        total pcs - " + temparraystring.size());
                System.out.println("        Longest pcs: " + infomax + " symbols");
                System.out.println("        Shortest pcs: " + infomin + " symbols");
                System.out.println("");



            }catch (IndexOutOfBoundsException exepction){

                System.out.println("");
                System.out.println("    String full statistic:");
                System.out.println("        Statistic is empty because no string values were supplied");
                System.out.println("");
            }
            try {
                infomax = temparrayinteger.get(0);
                infomin = temparrayinteger.get(0);
                for (int i = 0; i < temparrayinteger.size(); i++) {
                    infosumm = infosumm + temparrayinteger.get(i);
                    if (infomax < temparrayinteger.get(i)) {
                        infomax = temparrayinteger.get(i);
                    }
                    if (infomin > temparrayinteger.get(i)) {
                        infomin = temparrayinteger.get(i);
                    }
                }
                infoaverage = infosumm / temparrayinteger.size();
                System.out.println("");
                System.out.println("    Integers full statistic: ");
                System.out.println("        total pcs - " + temparrayinteger.size());
                System.out.println("        sum - " + infosumm);
                System.out.println("        minimum number - " + infomin);
                System.out.println("        maximum number - " + infomax);
                System.out.println("        average number - " + infoaverage);
                System.out.println("");
            }catch (IndexOutOfBoundsException exepction){
                System.out.println("");
                System.out.println("    Integer full statistic:");
                System.out.println("        Statistic is empty because no integer values were supplied");
                System.out.println("");
            }

            try {
                infomaxfloat = temparrayfloat.get(0);
                infominfloat = temparrayfloat.get(0);

                for (int i = 0; i < temparrayfloat.size(); i++) {
                    infosummfloat = infosummfloat + temparrayfloat.get(i);
                    if (infomaxfloat < temparrayfloat.get(i)) {
                        infomaxfloat = temparrayfloat.get(i);
                    }
                    if (infominfloat > temparrayfloat.get(i)) {
                        infominfloat = temparrayfloat.get(i);
                    }
                }
                infoaveragefloat = infosummfloat / temparrayfloat.size();
                System.out.println("");
                System.out.println("    Floats full statistic: ");
                System.out.println("        total pcs - " + temparrayfloat.size());
                System.out.println("        sum - " + infosummfloat);
                System.out.println("        minimum number - " + infominfloat);
                System.out.println("        maximum number - " + infomaxfloat);
                System.out.println("        average number - " + infoaveragefloat);
            }catch (IndexOutOfBoundsException exepction){
                System.out.println("");
                System.out.println("    Float full statistic:");
                System.out.println("        Statistic is empty because no float values were supplied");
                System.out.println("");
            }


        }
    }

}
