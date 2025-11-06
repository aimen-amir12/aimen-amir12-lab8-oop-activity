class UnderGraduate extends Student{

    public UnderGraduate(String name, String ID, String contactInfo, int creditHours, int rollNumber,double gpa){
        super(name, ID, contactInfo,creditHours,rollNumber,gpa);
    }

    public void getRole(){
        System.out.println("Under-graduate Student.");
    }
    public void displayDashboard(){
        System.out.println("==============DASHBOARD==========");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+ getID());
        System.out.println("Contact Information: "+getContactInfo());
        System.out.println("Gpa: "+ getGpa());


    }
}
