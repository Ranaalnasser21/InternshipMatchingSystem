public class TrainingCenter implements Matchable {
    private int centerId;
    private String name;
    private String city;
    private String field;
    private String[] relatedCourses;
    private int seats;

    public TrainingCenter(int centerId, String name, String city, String field, String[] relatedCourses, int seats) {
        this.centerId = centerId;
        this.name = name;
        this.city = city;
        this.field = field;
        this.relatedCourses = relatedCourses.clone();
        this.seats = seats;
    }

    @Override
    public int calculateScore(Student student) {
        int score = 0;
        if (student.hasProject() && field.equalsIgnoreCase(student.getProjectField())) {
            score += 60;
        }

        int courseScore = 0;
        for (String course : relatedCourses) {
            if (student.hasCourse(course)) {
                courseScore += 20;
            }
        }
        score += Math.min(courseScore, 40);
        return score;
    }

    public boolean hasSeats() {
        return seats > 0;
    }

    public void takeSeat() {
        if (seats > 0) {
            seats--;
        }
    }

    public int getCenterId() {
        return centerId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getField() {
        return field;
    }

    public String[] getRelatedCourses() {
        return relatedCourses.clone();
    }

    public int getSeats() {
        return seats;
    }
}
