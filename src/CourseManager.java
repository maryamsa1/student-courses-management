import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Course> courses = new ArrayList<Course>();

    public void addCourse(String code, String title, int units) {
        code = Course.normalizeCode(code);
        title = Course.normalizeTitle(title);

        if (units < 1 || units > 6) {
            throw new IllegalArgumentException("Credit units must be between 1 and 6.");
        }

        if (searchRecursive(code, 0) != null) {
            throw new IllegalArgumentException("Course code already exists.");
        }

        courses.add(new Course(code, title, units));
    }

    public void viewAllCourses() {
        if (courses.size() == 0) {
            System.out.println("No courses on record.");
            return;
        }

        System.out.println("CODE       TITLE                               UNITS");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            System.out.printf("%-10s %-35s %5d%n", c.getCode(), c.getTitle(), c.getUnits());
        }
    }

    public Course searchByCode(String code) {
        code = Course.normalizeCode(code);
        return searchRecursive(code, 0);
    }

    public int getTotalUnits() {
        return sumUnitsRecursive(0);
    }

    public void saveToFile(String path) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        for (int i = 0; i < courses.size(); i++) {
            writer.write(courses.get(i).toFileLine());
            writer.newLine();
        }
        writer.close();
    }

    public void loadFromFile(String path) throws IOException {
        ArrayList<Course> temp = new ArrayList<Course>();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line = reader.readLine();
        int lineNum = 1;

        while (line != null) {
            if (!line.trim().equals("")) {
                try {
                    temp.add(Course.fromFileLine(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping bad line " + lineNum);
                }
            }
            line = reader.readLine();
            lineNum++;
        }

        reader.close();
        courses.clear();
        for (int i = 0; i < temp.size(); i++) {
            courses.add(temp.get(i));
        }
    }

    // recursive search
    private Course searchRecursive(String code, int index) {
        if (index >= courses.size()) {
            return null;
        }
        if (courses.get(index).getCode().equals(code)) {
            return courses.get(index);
        }
        return searchRecursive(code, index + 1);
    }

    // recursive sum
    private int sumUnitsRecursive(int index) {
        if (index >= courses.size()) {
            return 0;
        }
        return courses.get(index).getUnits() + sumUnitsRecursive(index + 1);
    }
}
