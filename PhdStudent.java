class PhdStudent extends Student{
    private String dissertation;
    private String research;

    public PhdStudent(String name, String ID, String contactInfo,int creditHours,int rollNumber,double gpa,String dissertation, String research){
        super(name, ID, contactInfo,creditHours,rollNumber,gpa);
        this.dissertation = dissertation;
        this.research = research;

    }

    @Override
    public void getRole() {
        System.out.println("Phd Student.");
    }
    public void displayDashboard(){
        System.out.println("==============DASHBOARD==========");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+ getID());
        System.out.println("Contact Information: "+getContactInfo());
        System.out.println("Gpa: "+ getGpa());
    }
}
