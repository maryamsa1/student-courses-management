public class Course {
    private String code;
    private String title;
    private int units;

    public Course(String code, String title, int units) {
        this.code = code;
        this.title = title;
        this.units = units;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUnits() {
        return units;
    }

    public String toFileLine() {
        return code + "|" + title + "|" + units;
    }

    public static Course fromFileLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid line format.");
        }

        String code = normalizeCode(parts[0]);
        String title = normalizeTitle(parts[1]);
        int units = Integer.parseInt(parts[2].trim());

        return new Course(code, title, units);
    }

    public static String normalizeCode(String code) {
        if (code == null || code.trim().equals("")) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        return code.trim().toUpperCase();
    }

    public static String normalizeTitle(String title) {
        if (title == null || title.trim().equals("")) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }

        title = title.trim();
        String[] words = title.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                result = result + Character.toUpperCase(words[i].charAt(0));
                if (words[i].length() > 1) {
                    result = result + words[i].substring(1).toLowerCase();
                }
                if (i < words.length - 1) {
                    result = result + " ";
                }
            }
        }

        return result;
    }
}
