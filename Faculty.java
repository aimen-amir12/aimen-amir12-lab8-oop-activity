abstract class Faculty extends Person{
    private double salary;

    public Faculty(String name, String ID, String contactInfo, double salary){
        super(name, ID, contactInfo);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
