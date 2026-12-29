public class Score {
    private final double chinese;
    private final double english;
    private final double math;

    public Score(double chinese, double english, double math) {
        this.chinese = chinese;
        this.english = english;
        this.math = math;
    }

    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }
}