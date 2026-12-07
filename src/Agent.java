public class Agent
{
    private String name;
    private int age;
    private String phoneNumber;
    private String property;
    private String time;
    private String date;
   
    public String getDate() {
    	return date;
    }
    public String getTime(){
    	return time;
    }
    
    public Agent(String agent,String time,String date) {
    	name = agent;
    	this.time = time;
    	this.date = date;
    }
    public Agent(String name, int age, String phoneNumber,String property) {
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.property = property;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public String toString() {
        return "Name: " + name + "\nAge: " + age + "\nPhone Number: " + phoneNumber + "\nProperty: " + property + "\n";
    }
    
    
}