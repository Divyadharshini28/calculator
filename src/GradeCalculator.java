public class GradeCalculator {

    public static String calculateGrade(int mark) {

        if(mark >= 90)
            return "A";
        else if(mark >= 80)
            return "B";
        else if(mark >= 70)
            return "C";
        else if(mark >= 60)
            return "D";
        else
            return "F";
    }
    public static String getRemark(String grade) {

        switch (grade) {
            case "A":
                return "Outstanding";
            case "B":
                return "Very Good";
            case "C":
                return "Good";
            case "D":
                return "Needs Improvement";
            default:
                return "Fail";
        }
    }
}
