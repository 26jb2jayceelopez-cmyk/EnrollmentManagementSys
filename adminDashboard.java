package enrollment_system;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;

public class adminDashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminDashboard frame = new adminDashboard();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public adminDashboard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 666, 427);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbldashB = new JLabel("Enrollment Management System");
		lbldashB.setHorizontalAlignment(SwingConstants.CENTER);
		lbldashB.setFont(new Font("Bookman Old Style", Font.BOLD, 20));
		lbldashB.setBounds(10, 10, 583, 35);
		contentPane.add(lbldashB);
		
		JPanel AdminDashboard = new JPanel();
		AdminDashboard.setBounds(25, -9, 39, 9);
		contentPane.add(AdminDashboard);
		
		JButton btnStudentManagement = new JButton("Student Management");
		btnStudentManagement.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				studentmanagement studentform = new studentmanagement();
				studentform.setVisible(true);
			}
		});
		btnStudentManagement.setFont(new Font("Bookman Old Style", Font.PLAIN, 15));
		btnStudentManagement.setBounds(25, 93, 245, 59);
		contentPane.add(btnStudentManagement);
		
		JButton btnEnrollment = new JButton("Enrollment");
		btnEnrollment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnEnrollment.setFont(new Font("Bookman Old Style", Font.PLAIN, 15));
		btnEnrollment.setBounds(25, 190, 245, 59);
		contentPane.add(btnEnrollment);
		
		JButton btnCourse = new JButton("Course Management");
		btnCourse.setFont(new Font("Bookman Old Style", Font.PLAIN, 15));
		btnCourse.setBounds(358, 93, 245, 59);
		btnCourse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				course CourseInterface = new course();
				CourseInterface.setVisible(true);
			}
		});
		contentPane.add(btnCourse);
		
		JButton btnSubjects = new JButton("Subjects");
		btnSubjects.setFont(new Font("Bookman Old Style", Font.PLAIN, 15));
		btnSubjects.setBounds(358, 190, 245, 59);
		contentPane.add(btnSubjects);
		
		JButton btnNewButton = new JButton("Logout");
		btnNewButton.setBackground(SystemColor.textHighlight);
		btnNewButton.setFont(new Font("Bookman Old Style", Font.BOLD, 18));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(170, 299, 324, 53);
		contentPane.add(btnNewButton);

	}
}
