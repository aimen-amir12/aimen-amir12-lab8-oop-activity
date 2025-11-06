
abstract class Person {
    private String name;
    protected String ID;
    protected String contactInfo;

    public Person(String name, String ID, String contactInfo){
        this.name = name;
        this.ID = ID;
        this.contactInfo = contactInfo;
    }
// getter
    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }
//setter
    public void setName(String name) {
        this.name = name;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
// abstract method
    public abstract void getRole();
    public abstract void displayDashboard();

}
