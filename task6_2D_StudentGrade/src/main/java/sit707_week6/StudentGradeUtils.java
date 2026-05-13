package sit707_week6;

public class StudentGradeUtils {

	public static String calculateGrade(int mark) {
		if (mark < 0 || mark > 100) {
			throw new IllegalArgumentException("Mark must be between 0 and 100");
		}

		if (mark >= 85) {
			return "HD";
		} else if (mark >= 75) {
			return "D";
		} else if (mark >= 65) {
			return "C";
		} else if (mark >= 50) {
			return "P";
		} else {
			return "N";
		}
	}

	public static boolean isPassingMark(int mark) {
		if (mark < 0 || mark > 100) {
			throw new IllegalArgumentException("Mark must be between 0 and 100");
		}

		return mark >= 50;
	}

	public static boolean isHighAchievement(int mark) {
		if (mark < 0 || mark > 100) {
			throw new IllegalArgumentException("Mark must be between 0 and 100");
		}

		return mark >= 85;
	}
}