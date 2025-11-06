class Professor extends Faculty{

    public Professor(String name, String ID, String contactInfo, double salary){
        super(name, ID, contactInfo,salary);
    }

    @Override
    public void getRole() {
        System.out.println("Professor");
    }

    public void displayDashboard(){
        System.out.println("==============DASHBOARD==========");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+ getID());
        System.out.println("Contact Information: "+getContactInfo());
        System.out.println("Salary: "+ getSalary());
    }
}
