class GraduateStudent extends Student{
    private String thesis;
    private String advisor;

    public GraduateStudent(String name, String ID, String contactInfo, int creditHours, int rollNumber,double gpa){
        super(name, ID, contactInfo,creditHours,rollNumber,gpa);
        this.thesis = thesis;
        this.advisor = advisor;
    }
    public void getRole(){
        System.out.println("Graduate student.");
    }
    public void displayDashboard(){
        System.out.println("==============DASHBOARD==========");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+ getID());
        System.out.println("Contact Information: "+getContactInfo());
        System.out.println("Gpa: "+ getGpa());


    }
}
