/**
 * Airplane class
 * @author: Keller Yan
 * @version: Java 11
 */
import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Airplane {
    // data members
    private char[][] seatMap;
    private String filename;

    /**
     * Default constructor
     */
    public Airplane() {
        seatMap = new char[9][8];
        for (int i = 0; i < seatMap.length; i++) {
            for (int j = 0; j < seatMap[i].length; j++) {
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * Constructor with one parameter
     * @param filename the name of the file to read the seat map from
     */
    public Airplane(String filename) {
        this();
        this.filename = filename;
        readMap();
    }

    /**
     * Read the seat map from the file
     */
    private void readMap() {
        try {
            File file = new File(filename);
            Scanner readFile = new Scanner(file);

            for (int i = 0; i < seatMap.length; i++) {
                for (int j = 0; j < seatMap[i].length; j++) {
                    seatMap[i][j] = readFile.next().charAt(0);
                }
            }

            readFile.close();
        } catch (FileNotFoundException e) {}
    }

    /**
     * Save the seat map to the file
     */
    public void saveMap() {
        File file = new File(filename);
        try {
            PrintWriter writeFile = new PrintWriter(file);
            for (int i = 0; i < seatMap.length; i++) {
                for (int j = 0; j < seatMap[i].length; j++) {
                    writeFile.print(seatMap[i][j] + " ");
                }
                writeFile.println();
            }
            writeFile.close();
        } catch (IOException e) {
            System.out.println("Error saving seatmap file: " + e.getMessage());
        }
    }

    /**
     * Check if the seat number is valid
     */
    private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException {
        if (!seatNumber.matches("[1-9][A-H]")) {
            throw new InvalidSeatException();
        }

        return true;
    }

    /**
     * Reserve a seat by seat number
     * @param seatNumber the seat number to reserve
     * @return if the seat was reserved successfully
     * @throws InvalidSeatException seat number is invalid
     */
    public boolean reserveSeat(String seatNumber) throws InvalidSeatException {
        if (checkSeatNumber(seatNumber)) {
            int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            if (seatMap[row][col] == 'X') {
                return false;
            } else {
                seatMap[row][col] = 'X';
                saveMap();
                return true;
            }
        }

        return false;
    }

    /**
     * Free a seat by seat number
     * @param seatNumber the seat number to free
     * @return if the seat was freed successfully
     * @throws InvalidSeatException seat number is invalid
     */
    public boolean freeSeat(String seatNumber) throws InvalidSeatException {
        if (checkSeatNumber(seatNumber)) {
            int row = seatNumber.charAt(0) - '1';
            int col = seatNumber.charAt(1) - 'A';
            if (seatMap[row][col] == 'X') {
                seatMap[row][col] = '.';
                return true;
            }
        }

        return false;
    }

    /**
     * Returns a string representation of the Airplane object
     * @return a string representation of the Airplane object
     */
    @Override
    public String toString() {
        String buffer = "     A    B    C    D    E    F    G    H\n";
        for (int i = 0; i < seatMap.length; i++) {
            buffer += (i + 1) + "";
            for (int j = 0; j < seatMap[i].length; j++) {
                buffer += "    " + seatMap[i][j];
            }
            buffer += "\n";
        }

        return buffer;
    }
}