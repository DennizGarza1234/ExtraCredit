package creditcard;

import javax.swing.JOptionPane;

public class CaseStudy1 {

	public static void main(String[] args) {

		String input;
		double annualSalary;
		int creditRating;

		input = JOptionPane.showInputDialog("What is your annual Salary?");
		annualSalary = Double.parseDouble(input);

		input = JOptionPane.showInputDialog("On a scale of 1 through 10, what is your credit rating? (10 = excellent, 1 = very bad)");
		creditRating = Integer.parseInt(input);

		if (annualSalary >= 20000 && creditRating >= 7) {
			qualify();
		} else {
			noQualify();
		}

		System.exit(0);
	}

	public static void qualify() {
		JOptionPane.showMessageDialog(null, "Congratulations! You qualify for the credit card!");
	}

	public static void noQualify() {
		JOptionPane.showMessageDialog(null, "Sorry, you do not qualify for the credit card.");
	}
}
