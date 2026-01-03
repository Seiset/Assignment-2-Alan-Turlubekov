public abstract class Person implements Payable, Comparable<Person> {
    private String name;
    private String surname;
    private int id;


    public Person(String name ,int  id,String  surname ){
        this.name=name;
        this.id=id;
        this.surname=surname;
    }
    public int getId(){
        return id;}
    public String getName(){
        return name;}
    public String getSurname(){
        return surname;}

    @Override
    public String toString() {
return id+"." + name + ""+ surname;    }
    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }

}

