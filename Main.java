import java.io.*;
import java.util.*;

// ---------------- Student Class ----------------
class Student {
    int id;
    String name;
    int age;
    String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + age + "," + course;
    }
}

// ---------------- File Service ----------------
class FileService {
    private static final String FILE_NAME = "students.txt";

    public static void saveData(ArrayList<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.toString());
            }
        } catch (Exception e) {
            System.out.println("Error saving data");
        }
    }

    public static ArrayList<Student> loadData() {
        ArrayList<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                list.add(new Student(
                        Integer.parseInt(d[0]),
                        d[1],
                        Integer.parseInt(d[2]),
                        d[3]
                ));
            }
        } catch (Exception e) {
            // Ignore missing file or bad data
        }
        return list;
    }
}

// ---------------- Student Service ----------------
class StudentService {
    ArrayList<Student> students = FileService.loadData();

    void addStudent(Student s) {
        students.add(s);
        FileService.saveData(students);
        System.out.println("✅ Student added!");
    }

    void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.id == id);
        if (removed) {
            FileService.saveData(students);
            System.out.println("✅ Student deleted!");
        } else {
            System.out.println("⚠️ Student not found");
        }
    }

    void updateStudent(int id, String newName, int newAge, String newCourse) {
        for (Student s : students) {
            if (s.id == id) {
                s.name = newName;
                s.age = newAge;
                s.course = newCourse;
                FileService.saveData(students);
                System.out.println("✅ Student updated!");
                return;
            }
        }
        System.out.println("⚠️ Student not found");
    }

    void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students found");
            return;
        }

        System.out.println("\n------ Student List ------");
        for (Student s : students) {
            System.out.println(
                    "ID: " + s.id +
                    " | Name: " + s.name +
                    " | Age: " + s.age +
                    " | Course: " + s.course
            );
        }
        System.out.println("---------------------------\n");
    }
}

// ---------------- Main Program ----------------
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. View Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    service.addStudent(new Student(id, name, age, course));
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    service.deleteStudent(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Course: ");
                    String newCourse = sc.nextLine();

                    service.updateStudent(uid, newName, newAge, newCourse);
                    break;

                case 4:
                    service.viewStudents();
                    break;

                case 5:
                    System.out.println("✅ Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice");
            }
        }
    }
}
