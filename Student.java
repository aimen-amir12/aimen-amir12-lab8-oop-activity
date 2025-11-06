abstract class Student extends Person{
    protected int creditHours;
    protected int rollNumber;
    protected double gpa;


    public Student(String name, String ID, String contactInfo, int creditHours, int rollNumber,double gpa){
        super(name, ID, contactInfo);
        this.creditHours = creditHours;
        this.rollNumber = rollNumber;
        this.gpa = gpa;
    }

//setters
    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
//getters
    public double getGpa() {
        return gpa;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getRollNumber() {
        return rollNumber;
    }

}
