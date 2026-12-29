public class Doctor extends Person{
    private String specialization;
    private double salary;
    public Doctor(){
        super();
        this.specialization="Not assigned";
        this.salary=0.0;
    }
    public Doctor(String name, int age, String specialization, double salary){
        super(name,age);
        this.specialization="Not assigned";
        this.salary=0.0;
        setSpecialization(specialization);
        setSalary(salary);
    }
    public void setSalary(double salary) {
        if (Double.isFinite(salary)&& salary>=0){
            this.salary = salary;
        }
    }
    public void setSpecialization(String specialization) {
        if(specialization !=null && !specialization.isBlank()){
            this.specialization=specialization;
        }
    }
    public double getSalary() {
        return salary;
    }
    public String getSpecialization() {
        return specialization;
    }
    boolean hasSpecialization(String value) {
        return specialization.equalsIgnoreCase(value);
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Specialization: "+specialization);
        System.out.println("Salary: "+salary);
    }
    @Override
    public  String toString(){
        return super.toString()+" "+"Specialization:" +specialization+" "+" Salary:"+salary;
    }
}
