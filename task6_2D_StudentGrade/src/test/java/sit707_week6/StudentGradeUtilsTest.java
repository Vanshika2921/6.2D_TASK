package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class StudentGradeUtilsTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "225159328";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Vanshika Dhawan";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testRightHDGrade() {
		Assert.assertEquals("HD", StudentGradeUtils.calculateGrade(90));
	}

	@Test
	public void testRightDGrade() {
		Assert.assertEquals("D", StudentGradeUtils.calculateGrade(80));
	}

	@Test
	public void testRightCGrade() {
		Assert.assertEquals("C", StudentGradeUtils.calculateGrade(70));
	}

	@Test
	public void testRightPGrade() {
		Assert.assertEquals("P", StudentGradeUtils.calculateGrade(55));
	}

	@Test
	public void testRightNGrade() {
		Assert.assertEquals("N", StudentGradeUtils.calculateGrade(40));
	}

	@Test
	public void testBoundaryFailAt49() {
		Assert.assertEquals("N", StudentGradeUtils.calculateGrade(49));
	}

	@Test
	public void testBoundaryPassAt50() {
		Assert.assertEquals("P", StudentGradeUtils.calculateGrade(50));
	}

	@Test
	public void testBoundaryCreditAt65() {
		Assert.assertEquals("C", StudentGradeUtils.calculateGrade(65));
	}

	@Test
	public void testBoundaryDistinctionAt75() {
		Assert.assertEquals("D", StudentGradeUtils.calculateGrade(75));
	}

	@Test
	public void testBoundaryHighDistinctionAt85() {
		Assert.assertEquals("HD", StudentGradeUtils.calculateGrade(85));
	}

	@Test
	public void testErrorNegativeMark() {
		boolean exceptionThrown = false;

		try {
			StudentGradeUtils.calculateGrade(-1);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
			Assert.assertEquals("Mark must be between 0 and 100", e.getMessage());
		}

		Assert.assertTrue(exceptionThrown);
	}

	@Test
	public void testErrorMarkAbove100() {
		boolean exceptionThrown = false;

		try {
			StudentGradeUtils.calculateGrade(101);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
			Assert.assertEquals("Mark must be between 0 and 100", e.getMessage());
		}

		Assert.assertTrue(exceptionThrown);
	}

	@Test
	public void testPassingMarkRightCase() {
		Assert.assertTrue(StudentGradeUtils.isPassingMark(70));
	}

	@Test
	public void testPassingMarkBoundaryAt50() {
		Assert.assertTrue(StudentGradeUtils.isPassingMark(50));
	}

	@Test
	public void testPassingMarkBoundaryAt49() {
		Assert.assertFalse(StudentGradeUtils.isPassingMark(49));
	}

	@Test
	public void testPassingMarkAbove100Error() {
		boolean exceptionThrown = false;

		try {
			StudentGradeUtils.isPassingMark(101);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
			Assert.assertEquals("Mark must be between 0 and 100", e.getMessage());
		}

		Assert.assertTrue(exceptionThrown);
	}

	@Test
	public void testHighAchievementRightCase() {
		Assert.assertTrue(StudentGradeUtils.isHighAchievement(90));
	}

	@Test
	public void testHighAchievementBoundaryAt85() {
		Assert.assertTrue(StudentGradeUtils.isHighAchievement(85));
	}

	@Test
	public void testHighAchievementBoundaryAt84() {
		Assert.assertFalse(StudentGradeUtils.isHighAchievement(84));
	}

	@Test
	public void testHighAchievementNegativeMarkError() {
		boolean exceptionThrown = false;

		try {
			StudentGradeUtils.isHighAchievement(-1);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
			Assert.assertEquals("Mark must be between 0 and 100", e.getMessage());
		}

		Assert.assertTrue(exceptionThrown);
	}
}