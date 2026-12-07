import java.io.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Client extends User{

	
	public void userInterface() throws IOException {
		List<Client> appointmentList = readAppointmentsFromFile("client_timeslot.txt");
		Scanner input = new Scanner(System.in);
		Client appointmentManager = new Client();
	    // Create JFrame
	    JFrame frame = new JFrame("Client Appointment System");
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setSize(400, 300);
	    frame.setLayout(new BorderLayout());

	    // Create JPanel for buttons
	    JPanel buttonPanel = new JPanel();
	    buttonPanel.setLayout(new GridLayout(6, 1));

	    // Create buttons
	    JButton bookAppointmentButton = new JButton("Book Appointment");
	    JButton checkAppointmentButton = new JButton("Check Appointment");
	    JButton reminderButton = new JButton("Reminder");
	    JButton changeDetailsButton = new JButton("Change Details");
	    JButton listPropertyButton = new JButton("View of Property");
	    JButton exitButton = new JButton("Exit");

	    // Add buttons to the panel
	    buttonPanel.add(bookAppointmentButton);
	    buttonPanel.add(checkAppointmentButton);
	    buttonPanel.add(reminderButton);
	    buttonPanel.add(changeDetailsButton);
	    buttonPanel.add(listPropertyButton);
	    buttonPanel.add(exitButton);

	    // Add the button panel to the frame
	    frame.add(buttonPanel, BorderLayout.CENTER);

	    // Add action listeners to the buttons
	    bookAppointmentButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            House house = new House();
	            house.checkAvailability();
	        }
	    });

	    checkAppointmentButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            try {
					check();
				} catch (IOException e1) {
					
					e1.printStackTrace();
				}
	        }
	    });

	    reminderButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            // Implement your reminder logic here
	        }
	    });

	    changeDetailsButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            Client client = new Client(appointmentList, appointmentManager);
	            client.changeAppointment(input);
	        }
	    });

	    listPropertyButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e){
	            try {
					HouseData();
				} catch (IOException e1) {
					e1.printStackTrace();
				}
	        }
	    });

	    exitButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e){
	        	frame.dispose();
	        	//System.exit(0); // Exit the program
	        }
	    });

	    // Make the frame visible
	    frame.setVisible(true);
	}
	
	public static List<Client> readAppointmentsFromFile(String filePath) {
        List<Client> appointments = new ArrayList<>();

        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()&& file.exists()) {
                String data = scanner.nextLine();
                String[] components = data.split("\\|");
                if (components.length == 6) {
                    String name = components[1];
                    String agent = components[2];
                    String unitSelected = components[3];
                    String time = components[5];
                    String date = components[4];

                    appointments.add(new Client(name, agent, date, time, unitSelected));
                } else {
                    System.out.println("Invalid data: " + data);
                }
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred while reading appointment data.");
            e.printStackTrace();
        }

        return appointments;
    }
	private List<Client> appointmentList;
    private Client appointmentManager;

    public Client(List<Client> appointmentList, Client appointmentManager) {
    	super();
        this.appointmentList = appointmentList;
        this.appointmentManager = appointmentManager;
    }

    public void changeAppointment(Scanner input) {
        JFrame frame = new JFrame("Change Appointment");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Enter client's name: ");
        panel.add(label);

        JTextField clientNameField = new JTextField(10);
        panel.add(clientNameField);

        JButton button = new JButton("Submit");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String clientName = clientNameField.getText();

                Client appointmentToChange = findAppointmentByName(clientName);

                if (appointmentToChange == null) {
                    JOptionPane.showMessageDialog(frame, "Appointment not found for " + clientName);
                    return;
                }

                boolean continueLoop = true;
                do {
                    String[] options = {"Agent", "Time-Slot", "Cancel"};
                    String choice = (String) JOptionPane.showInputDialog(frame, "What to change:", "Change Appointment", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

                    if (choice == null) {
                        continueLoop = false;
                    } else if (choice.equalsIgnoreCase("Agent")) {
                        changeTimeSlot(frame, appointmentToChange);
                    } else if (choice.equalsIgnoreCase("Time-Slot")) {
                        changeTimeSlot(frame, appointmentToChange);
                    } else if (choice.equalsIgnoreCase("Cancel")) {
                        appointmentList.remove(appointmentToChange);
                        JOptionPane.showMessageDialog(frame, "Appointment canceled.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Invalid choice.");
                    }

                    int result = JOptionPane.showConfirmDialog(frame, "Do you want to continue changing?", "Continue Changing", JOptionPane.YES_NO_OPTION);
                    continueLoop = (result == JOptionPane.YES_OPTION);

                } while (continueLoop);

                updateFile();
            }
        });
        panel.add(button);
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        panel.add(closeButton);
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    private void changeTimeSlot(JFrame frame, Client appointmentToChange) {
        String[] agentOptions = {"Lai Jien Weng", "John Doe", "Alice Johnson", "Agent4"};
        String agentNumber = (String) JOptionPane.showInputDialog(frame, "Enter agent name:", "Agent Name Selection", JOptionPane.QUESTION_MESSAGE, null, agentOptions, agentOptions[0]);

        List<Agent> availableTimeSlots = appointmentManager.getAvailableTimeSlots(agentNumber);

        if (availableTimeSlots.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No available time slots for Agent " + agentNumber);
            return;
        } else {
            String[] options = new String[availableTimeSlots.size()];
            for (int i = 0; i < availableTimeSlots.size(); i++) {
                Agent agentData = availableTimeSlots.get(i);
                options[i] = "Date: " + agentData.getDate() + " | Time: " + agentData.getTime();
            }

            String slotToUpdateStr = (String) JOptionPane.showInputDialog(frame, "Select a time slot:", "Time Slot Selection", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            int slotToUpdate = Arrays.asList(options).indexOf(slotToUpdateStr) + 1;

            if (slotToUpdate >= 1 && slotToUpdate <= availableTimeSlots.size()) {
                Agent selectedSlot = availableTimeSlots.get(slotToUpdate - 1);
                appointmentToChange.setTime(selectedSlot.getTime());

                appointmentManager.removeTimeSlot(agentNumber, selectedSlot.getDate(), selectedSlot.getTime());
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid slot number.");
            }
        }
    }

 
    
    private Client findAppointmentByName(String name) {
        for (Client appointment : appointmentList) {
            if (appointment.getName().equalsIgnoreCase(name)) {
                return appointment;
            }
        }
        return null;
    }


    private void updateFile() {
        try {
            FileWriter writer = new FileWriter("client_timeslot.txt");
            for (Client data : appointmentList) {
                writer.write("Client:|" + data.getName() + "|" + data.getAgent() + "|" + data.getSelectedUnit() + "|" +
                        data.getTime() + "|" + data.getDate() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred while updating the file.");
            e.printStackTrace();
        }
    }
	private String name;
	public String getName() {
		return name;
	}
	private String agent;
	public String getAgent() {
		return agent;
	}
	private String selectedUnit;
	public String getSelectedUnit() {
        return selectedUnit;
    }
	private String date;
	public String getDate() {
        return date;
    }
	private String time;
    public String getTime() {
        return time;
    }
    public void setTime(String time) {
    	this.time = time;
    }
	public Client(String name, String agent, String time, String date, String selectedUnit) {
		super();
		this.name = name;
        this.agent = agent;
        this.time = time;
        this.date = date;
        this.selectedUnit = selectedUnit;
	}
	
	private String[] data = new String[5];
	
	public void check() throws IOException {
	    File myObj = new File("client_timeslot.txt");
	    Scanner myReader;
	    try {
	        myReader = new Scanner(myObj);
	    } catch (FileNotFoundException e) {
	        System.out.println("An error occurred.");
	        e.printStackTrace();
	        return;
	    }

	    List<Client> appointmentList = new ArrayList<>();

	    while (myReader.hasNextLine()) {
	        String data = myReader.nextLine();
	        String[] components = data.split("\\|");
	        if (components.length == 6) {
	            String name = components[1];
	            String agent = components[2];
	            String unitSelected = components[3];
	            String time = components[5];
	            String date = components[4];

	            Client appointmentData = new Client(name, agent, time, date, unitSelected);
	            appointmentList.add(appointmentData);
	        } else {
	            System.out.println("Invalid data: " + data);
	        }
	    }
	    myReader.close();

	    JFrame frame = new JFrame("Appointment Checker");
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setSize(600, 400);

	    JPanel contentPanel = new JPanel(new BorderLayout());

	    JPanel searchPanel = new JPanel(new FlowLayout());
	    JLabel nameLabel = new JLabel("Enter your name:");
	    JTextField nameField = new JTextField(30);
	    JButton searchButton = new JButton("Search");
	    searchPanel.add(nameLabel);
	    searchPanel.add(nameField);
	    searchPanel.add(searchButton);

	    JTextArea resultArea = new JTextArea(10, 50);
	    resultArea.setEditable(true);

	    contentPanel.add(searchPanel, BorderLayout.NORTH);
	    contentPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

	    JButton closeButton = new JButton("Close");
	    contentPanel.add(closeButton, BorderLayout.SOUTH);

	    frame.add(contentPanel);


	    searchButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            String name = nameField.getText().trim().toLowerCase();
	            boolean found = false;
	            resultArea.setText("");

	            for (Client appointmentData : appointmentList) {
	                if (appointmentData.getName().equalsIgnoreCase(name)) {
	                    resultArea.append("Client: " + appointmentData.getName() + "\n");
	                    data[0] = appointmentData.getName();
	                    resultArea.append("Agent: " + appointmentData.getAgent() + "\n");
	                    data[1] = appointmentData.getAgent();
	                    resultArea.append("Unit: " + appointmentData.getSelectedUnit() + "\n");
	                    data[2] = appointmentData.getSelectedUnit();
	                    resultArea.append("Date: " + appointmentData.getDate() + "\n");
	                    data[3] = appointmentData.getDate();
	                    resultArea.append("Time: " + appointmentData.getTime() + "\n\n");
	                    data[4] = appointmentData.getTime();
	                    found = true;
	                }
	            }

	            if (!found) {
	                resultArea.append("\nNo record found.\n");
	            }
	        }
	    });
	    closeButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            frame.dispose(); // Close the current frame 
	        }
	    });
	    frame.setVisible(true);
	}

	private List<Agent> timeList;
	
	public Client() {
		super();
		timeList = new ArrayList<>();
        readFile();
	}


    public void readFile() {
        try {
            File file = new File("timeslot.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()&& file.exists()) {
                String line = scanner.nextLine();
                String[] components = line.split("\\,");

                if (components.length == 3) {
                    String agent = components[0];
                    String time = components[1];
                    String date = components[2];

                    Agent agentData = new Agent(agent, time, date);
                    timeList.add(agentData); 
                }
            }
            scanner.close();
        } catch (IOException e) {
            System.out.println("An error occurred while reading appointment time data.");
            e.printStackTrace();
        }
    }
    public List<Agent> getAvailableTimeSlots(String agent) {
        List<Agent> availableTimeSlots = new ArrayList<>();

        for (Agent agentData : timeList) {
            if (agentData.getName().equalsIgnoreCase( agent)) {
                availableTimeSlots.add(agentData);
            }
        }

        return availableTimeSlots;
    }

    public void removeTimeSlot(String agent, String date, String time) {
        timeList.removeIf(agentData -> agentData.getName().equalsIgnoreCase(agent)
                && agentData.getDate().equals(date) && agentData.getTime().equals(time));
        saveTimeDataToFile();
    }

    public void updateAppointment(String agent, String date, String time, String clientName, String unitSelection) {
        for (Agent agentData : timeList) {
            if (agentData.getName().equalsIgnoreCase(agent)
                    && agentData.getDate().equals(date) && agentData.getTime().equals(time)) {
                timeList.remove(agentData);
                saveTimeDataToFile();

                // Append the selected time slot with the client's name to a separate file
                try {
                    FileWriter writer = new FileWriter("client_timeslot.txt", true);
                    writer.write("Client:|" + clientName + "|" + agent + "|" + unitSelection + "|" + time + "|" + date + "\n");
                    writer.close(); // Close the FileWriter after appending
                } catch (IOException e) {
                    System.out.println("An error occurred while updating client appointment data.");
                    e.printStackTrace();
                }

                System.out.println("Appointment updated successfully.");
                
                Receipt(clientName, agent, unitSelection, time, date);
            
                return;
            }
        }
        System.out.println("Invalid appointment selection.");
    }

    private void saveTimeDataToFile() {
        try {
            FileWriter writer = new FileWriter("timeslot.txt");
            for (Agent agentData : timeList) {
                writer.write(agentData.getName() + "," + agentData.getTime() + "," + agentData.getDate() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred while updating appointment time data.");
            e.printStackTrace();
        }
    }
    
    public void agentSelection(String unit) {
        JFrame frame = new JFrame("Agent Selection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Enter Agent (1(Lai Jien Weng)/2(John Doe)/3(Alice Johnson)/4): ");
        panel.add(label);

        JTextField agentField = new JTextField(10);
        panel.add(agentField);

        JButton button = new JButton("Submit");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String agent = agentField.getText();
                List<Agent> available = getAvailableTimeSlots(agent);

                if (available.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No available time slots for Agent " + agent);
                } else {
                    String[] options = new String[available.size()];
                    for (int i = 0; i < available.size(); i++) {
                        Agent agentData = available.get(i);
                        options[i] = "Date: " + agentData.getDate() + " | Time: " + agentData.getTime();
                    }

                    String slotToUpdateStr = (String) JOptionPane.showInputDialog(frame, "Select a time slot:", "Time Slot Selection", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                    int slotToUpdate = Arrays.asList(options).indexOf(slotToUpdateStr) + 1;

                    if (slotToUpdate >= 1 && slotToUpdate <= available.size()) {
                        Agent selectedSlot = available.get(slotToUpdate - 1);

                        String clientName = JOptionPane.showInputDialog(frame, "Enter your name:");
                        
                        if (unit == null) {
                            JOptionPane.showMessageDialog(frame, "Selected unit is null.");
                            //return;
                        }
                        updateAppointment(agent, selectedSlot.getDate(), selectedSlot.getTime(), clientName, unit);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Invalid slot number.");
                    }
                }
            }
        });
        panel.add(button);
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        panel.add(closeButton);
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    
    

    public void Receipt(String clientName, String agent, String unitSelection, String time, String date) {
    	
    	JLabel clientLabel, agentLabel, unitLabel, timeLabel, dateLabel;
    	JFrame frame = new JFrame();
        clientLabel = new JLabel("Client: " + clientName);
        agentLabel = new JLabel("Agent: " + agent);
        unitLabel = new JLabel("Unit: " + unitSelection);
        timeLabel = new JLabel("Time: " + time);
        dateLabel = new JLabel("Date: " + date);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Receipt:"));
        panel.add(clientLabel);
        panel.add(agentLabel);
        panel.add(unitLabel);
        panel.add(timeLabel);
        panel.add(dateLabel);
        
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
    }
}

