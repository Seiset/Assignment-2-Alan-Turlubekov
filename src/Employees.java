public class Employees extends Person {
    private int  salary;
    private String position;


    public Employees(String name, int id, String surname,int salary , String position) {
        super(name, id, surname);
        this.salary=salary;
        this.position=position;
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }


    @Override
    public String toString() {
        return "Employee: " + super.toString()+ this.position;
    }
}
