import java.io.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class User {

	public abstract void check()throws IOException;
	
    private JTextArea textArea;

    public void HouseData() throws IOException {

        JFrame frame = new JFrame();
        textArea = new JTextArea(20, 40);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        frame.add(scrollPane);
        frame.pack();
        frame.setVisible(true);

        readHouseDataFromFile();
    }

    private List<House> houseList = new ArrayList<>();
    private void readHouseDataFromFile() throws IOException {
        try {
            File myObj = new File("house_availability.txt");
            Scanner myReader = new Scanner(myObj);

            

            while (myReader.hasNextLine()&& myObj.exists()) {
                String data = myReader.nextLine();
                String[] components = data.split("\\s+");

                if (components.length == 3) {
                    String unitNumber = components[0];
                    String houseType = components[1];
                    boolean availability = Boolean.parseBoolean(components[2]);
                    House houseData = new House(unitNumber, houseType, availability);
                    houseList.add(houseData);
                } else {
                    textArea.append("Invalid data: " + data + "\n");
                }
            }
            myReader.close();

            textArea.append("\nHigh-Rise\nPrice Range: RM350k - Rm 550k\nLocation: Sungai Residence\n");
            textArea.append("Variation: 4 Rooms 3 Beds | 2 Rooms 3 Beds | Studio\n");
            textArea.append("\nLow-Rise\nPrice Range: RM550k - Rm 7000k\nLocation: Taman Long\n");
            textArea.append("Variation: 4 Rooms 3 Beds | 5 Rooms 4 Beds\n\n");

            for (House houseData : houseList) {

                if (houseData.isAvailable() == true) {
                    textArea.append("Unit Number: " + houseData.getUnitNumber() + "\n");
                    textArea.append("House Type: " + houseData.getHouseType() + "\n");
                    textArea.append("Availability: " + houseData.isAvailable() + "\n\n");
                }

            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(textArea, this, "An error occurred while reading house availability data.", 0);
            e.printStackTrace();
        }
    }
}
