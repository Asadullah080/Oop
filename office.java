
import java.util.Date;

class Person {
    String name;
    String address;
    String phone;
    String email;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}

class Student extends Person {
    String status;

    void display() {
        super.display();
        System.out.println("Status: " + status);
    }
}

class Employee extends Person {
    String office;
    double salary;
    Date dateHired;

    void display() {
        super.display();
        System.out.println("Office: " + office);
        System.out.println("Salary: " + salary);
        System.out.println("Date Hired: " + dateHired);
    }
}

class Faculty extends Employee {
    String officeHours;
    String rank;

    void display() {
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank: " + rank);
    }
}

class Staff extends Employee {
    String title;

    void display() {
        super.display();
        System.out.println("Title: " + title);
    }
}

class runner{
    public static void main(String[] args) {

        Student s = new Student();
        s.name = "Ali";
        s.address = "Lahore";
        s.phone = "03001234567";
        s.email = "ali@gmail.com";
        s.status = "Freshman";

        System.out.println("Student Details");
        s.display();

        System.out.println("\nFaculty Details");

        Faculty f = new Faculty();
        f.name = "Ahmed";
        f.address = "Lahore";
        f.phone = "03111234567";
        f.email = "ahmed@gmail.com";
        f.office = "Room 101";
        f.salary = 80000;
        f.dateHired = new Date();
        f.officeHours = "9 AM - 2 PM";
        f.rank = "Professor";

        f.display();

        System.out.println("\nStaff Details");

        Staff st = new Staff();
        st.name = "Usman";
        st.address = "Islamabad";
        st.phone = "03221234567";
        st.email = "usman@gmail.com";
        st.office = "Room 202";
        st.salary = 50000;
        st.dateHired = new Date();
        st.title = "Administrator";

        st.display();
    }
}
