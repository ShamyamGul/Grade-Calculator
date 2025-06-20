package test;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;

public class Student {

	private JFrame frmGradeCalculator;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Student window = new Student();
					window.frmGradeCalculator.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Student() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmGradeCalculator = new JFrame();
		frmGradeCalculator.setTitle("Grade Calculator");
		frmGradeCalculator.setBounds(100, 100, 450, 300);
		frmGradeCalculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmGradeCalculator.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("Add");
		btnNewButton.setBounds(46, 78, 89, 23);
		frmGradeCalculator.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("update");
		btnNewButton_1.setBounds(218, 78, 89, 23);
		frmGradeCalculator.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setBounds(46, 144, 89, 23);
		frmGradeCalculator.getContentPane().add(btnNewButton_2);
	}
}
