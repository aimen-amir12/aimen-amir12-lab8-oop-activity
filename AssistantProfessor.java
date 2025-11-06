public class AssistantProfessor extends Faculty{

    public AssistantProfessor(String name, String ID, String contactInfo, double salary){
        super(name, ID, contactInfo,salary);
    }
    public void getRole() {
        System.out.println("Assistant Professor");
    }
    public void displayDashboard(){
        System.out.println("==============DASHBOARD==========");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+ getID());
        System.out.println("Contact Information: "+getContactInfo());
        System.out.println("Salary: "+ getSalary());
    }
}
