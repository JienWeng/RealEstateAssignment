import java.io.*;
import java.util.*;
import java.util.List;
import java.awt.*;
import javax.swing.*;

public class House extends JFrame {

	private String selectedUnit;
    private String unitNumber;
    private String houseType;
    private boolean available;

    public House(String unitNumber, String houseType, boolean available) {
    	super();
        this.unitNumber = unitNumber;
        this.houseType = houseType;
        this.available = available;
    }

   

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setSelectedUnit(String selectedUnit) {
        this.selectedUnit = selectedUnit;
    }

    public String getSelectedUnit() {
        return selectedUnit;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public String getHouseType() {
        return houseType;
    }

    public boolean isAvailable() {
        return available;
    }
    private List<House> houseList;
    private JTextField textField1, tf2;
    private JButton okButton, okButton1;

    public House() {
        houseList = readHouseDataFromFile();

        textField1 = new JTextField(20);
        okButton = new JButton("OK");
        okButton.addActionListener(e -> checkAvailability());

        tf2 = new JTextField(20);
        okButton1 = new JButton("OK");
        okButton1.addActionListener(e -> selectUnit());

        JPanel panel = new JPanel();
        panel.add(new JLabel("Enter house type (High-Rise or Low-Rise): "));
        panel.add(textField1);
        panel.add(okButton);
        panel.add(new JLabel("Select a unit: "));
        panel.add(tf2);
        panel.add(okButton1);

        this.add(panel);
        this.pack();
        this.setVisible(true);
    }

    public void checkAvailability() {
        List<String> availableUnits = new ArrayList<>();
        for (House houseData : houseList) {
            if (houseData.getHouseType().equalsIgnoreCase(textField1.getText()) && houseData.isAvailable()) {
                availableUnits.add(houseData.getUnitNumber());
            }
        }

        if (availableUnits.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No " + textField1.getText() + " units available.");
        } else {
            JFrame frame = new JFrame("Available Units");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(300, 300);

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

            for (String unit : availableUnits) {
                JLabel label = new JLabel(unit);
                panel.add(label);
            }

            JScrollPane scrollPane = new JScrollPane(panel);
            frame.add(scrollPane);

            frame.setVisible(true);
        }
    }

    
    public void selectUnit() {
    
        Client client = new Client();
        
        setSelectedUnit(tf2.getText());

        client.agentSelection(tf2.getText());
    }

    private List<House> readHouseDataFromFile() {
        List<House> houseList = new ArrayList<>();

        try {
            File file = new File("house_availability.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()&& file.exists()) {
                String line = scanner.nextLine();
                String[] components = line.split("\\s+");

                if (components.length == 3) {
                    String unitNumber = components[0];
                    String houseType = components[1];
                    boolean availability = Boolean.parseBoolean(components[2]);

                    House houseData = new House(unitNumber, houseType, availability);
                    houseList.add(houseData);
                }
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "An error occurred while reading house availability data.");
            e.printStackTrace();
        }

        return houseList;
    }

  
}
