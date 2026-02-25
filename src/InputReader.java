//Roni Tiftikci roti5233

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class InputReader {
    private static final ArrayList<InputStream> STREAM_ARRAY_LIST = new ArrayList<>();
    private Scanner input;
    public InputReader(){
        this(System.in);
    }
    public InputReader(InputStream stream){
        if (containsStream(stream)){
            throw new IllegalStateException("Error: Denna scanner finns redan");
        } else {
            input = new Scanner(stream);
            STREAM_ARRAY_LIST.add(stream);
        }
    }
    private boolean containsStream(InputStream stream){
        for (InputStream element : STREAM_ARRAY_LIST){
            if (element.equals(stream)){
                return true;
            }
        }
        return false;
    }
    public int readInt(String description){
        System.out.print(description+"?>");
        Scanner scanner = input;
        int indata = scanner.nextInt();
        scanner.nextLine();
        return indata;
    }
    public double readDouble(String description){
        System.out.print(description+"?>");
        Scanner scanner = input;
        double indata = scanner.nextDouble();
        scanner.nextLine();
        return indata;
    }
    public String readString(String description){
        System.out.print(description+"?>");
        Scanner scanner = input;
        String indata = scanner.nextLine();
        return indata;
    }

}
