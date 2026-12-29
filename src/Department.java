public class Department {
    private String name;
    private Doctor[] doctors;
    public Department(String name, Doctor[] doctors){
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            this.name = "Not assigned";
        }

        this.doctors = doctors;
    }
    public String getName() {
        return name;
    }
    public Doctor[] getDoctors() {
        return doctors;
    }
    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }
}
