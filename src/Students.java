public class Students extends Person{
    private double gpa;
    private static final double scholarship= 520;

    public Students(String name, int id, String surname,double gpa) {
        super(name, id, surname);
        this.gpa= gpa;
    }

public double getGpa(){
        return gpa;
}
public void setGpa(){
        this.gpa=gpa;
}





    @Override
    public double getPaymentAmount() {
        if(gpa>2.67){
            return scholarship;
        }
        else{
            return 0;
        }
    }
    @Override
    public String toString() {
        return "Student: " + super.toString();
    }

    }



