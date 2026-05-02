import java.util.Scanner;


class Person {
    protected String name;
    protected String address;

    
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    
    public void setAddress(String address) {
        this.address = address;
    }

    
    public String toString() {
        return name + " (" + address + ")";
    }
}


class Student extends Person {

    private int numCourses = 0;
    private String[] courses = new String[10];
    private int[] grades = new int[10];

    
    public Student(String name, String address) {
        super(name, address);
    }

    
    public void addCourseGrade(String course, int grade) {
        courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
    }

    
    public void printGrades() {
        System.out.println("\nDaftar Nilai Mahasiswa:");
        for (int i = 0; i < numCourses; i++) {
            System.out.println(courses[i] + " : " + grades[i]);
        }
    }

    
    public double getAverageGrade() {
        int sum = 0;

        for (int i = 0; i < numCourses; i++) {
            sum += grades[i];
        }

        return (double) sum / numCourses;
    }

    
    public String toString() {
        return "Student: " + super.toString();
    }
}


class Teacher extends Person {

    private int numCourses = 0;
    private String[] courses = new String[10];

    
    public Teacher(String name, String address) {
        super(name, address);
    }

    
    public boolean addCourse(String course) {

        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false;
            }
        }

        courses[numCourses] = course;
        numCourses++;

        return true;
    }

    
    public boolean removeCourse(String course) {

        int index = -1;

        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        for (int i = index; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }

        numCourses--;

        return true;
    }

    
    public void showCourses() {
        System.out.println("\nMata Kuliah yang Diampu:");

        for (int i = 0; i < numCourses; i++) {
            System.out.println("- " + courses[i]);
        }
    }

    
    public String toString() {
        return "Teacher: " + super.toString();
    }
}


public class KampusApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        System.out.println("===== INPUT DATA MAHASISWA =====");

        System.out.print("Nama Mahasiswa : ");
        String namaMhs = input.nextLine();

        System.out.print("Alamat Mahasiswa : ");
        String alamatMhs = input.nextLine();

        Student mahasiswa = new Student(namaMhs, alamatMhs);

        System.out.print("Jumlah Mata Kuliah : ");
        int jumlahMK = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahMK; i++) {

            System.out.print("Nama Mata Kuliah : ");
            String mk = input.nextLine();

            System.out.print("Nilai : ");
            int nilai = input.nextInt();
            input.nextLine();

            mahasiswa.addCourseGrade(mk, nilai);
        }

        
        System.out.println("\n===== INPUT DATA DOSEN =====");

        System.out.print("Nama Dosen : ");
        String namaDosen = input.nextLine();

        System.out.print("Alamat Dosen : ");
        String alamatDosen = input.nextLine();

        Teacher dosen = new Teacher(namaDosen, alamatDosen);

        System.out.print("Jumlah Mata Kuliah Diampu : ");
        int jumlahDosenMK = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahDosenMK; i++) {

            System.out.print("Mata Kuliah : ");
            String mkDosen = input.nextLine();

            boolean berhasil = dosen.addCourse(mkDosen);

            if (berhasil) {
                System.out.println("Mata kuliah berhasil ditambahkan");
            } else {
                System.out.println("Mata kuliah sudah ada");
            }
        }

        
        System.out.println("\n===== DATA MAHASISWA =====");
        System.out.println(mahasiswa);

        mahasiswa.printGrades();

        System.out.println("Rata-rata Nilai : "
                + mahasiswa.getAverageGrade());

        System.out.println("\n===== DATA DOSEN =====");
        System.out.println(dosen);

        dosen.showCourses();

        input.close();
    }
}