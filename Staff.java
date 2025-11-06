abstract class Staff extends Person{
    public Staff(String name, String ID, String contactInfo){
        super(name, ID, contactInfo);
    }
    public void getRole(){
        System.out.println("Staff");
    }
}
