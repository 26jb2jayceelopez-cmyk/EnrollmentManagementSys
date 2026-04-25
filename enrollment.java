package enrollment_system;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class enrollment extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textDate;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					enrollment frame = new enrollment();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public enrollment() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 491, 364);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblE_Info = new JLabel("Enrollment Information");
		lblE_Info.setBounds(10, 22, 142, 13);
		contentPane.add(lblE_Info);
		
		JLabel lblD_enrolled = new JLabel("Date enrolled ");
		lblD_enrolled.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		lblD_enrolled.setBounds(10, 85, 107, 38);
		contentPane.add(lblD_enrolled);
		
		JComboBox comboBoxStudent = new JComboBox();
		comboBoxStudent.setModel(new DefaultComboBoxModel(new String[] {"Jaycee Nanzo", "Jack Sparrow", "Josh Batungbakal", "Lorenzo Maiz"}));
		comboBoxStudent.setBounds(112, 55, 161, 20);
		contentPane.add(comboBoxStudent);
		
		JLabel lblStudent_1 = new JLabel("Student");
		lblStudent_1.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		lblStudent_1.setBounds(10, 45, 74, 38);
		contentPane.add(lblStudent_1);
		
		textDate = new JTextField();
		textDate.setBounds(112, 96, 161, 20);
		contentPane.add(textDate);
		textDate.setColumns(10);
		
		JLabel lblD_enrolled_1 = new JLabel("Status");
		lblD_enrolled_1.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		lblD_enrolled_1.setBounds(10, 134, 107, 38);
		contentPane.add(lblD_enrolled_1);
		
		JComboBox comboBoxStatus = new JComboBox();
		comboBoxStatus.setModel(new DefaultComboBoxModel(new String[] {"Enrolled", "Not Enrolled", "Pending", "Confirmed", "Cleared"}));
		comboBoxStatus.setBounds(112, 144, 161, 20);
		contentPane.add(comboBoxStatus);
		
		JLabel lblD_enrolled_1_1 = new JLabel("Semester");
		lblD_enrolled_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		lblD_enrolled_1_1.setBounds(10, 182, 107, 38);
		contentPane.add(lblD_enrolled_1_1);
		
		JComboBox comboBoxSem = new JComboBox();
		comboBoxSem.setModel(new DefaultComboBoxModel(new String[] {"1st Semester", "2nd Semester"}));
		comboBoxSem.setBounds(112, 192, 161, 20);
		contentPane.add(comboBoxSem);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}    
			});
		btnAdd.setBounds(342, 63, 84, 20);
		contentPane.add(btnAdd);
		
		JButton btnViewAll = new JButton("View all Student");
		btnViewAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnViewAll.setBounds(342, 117, 84, 20);
		contentPane.add(btnViewAll);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.setBounds(342, 171, 84, 20);
		contentPane.add(btnDelete);
		
		JLabel lblDATES = new JLabel("YYYY - MM - DD");
		lblDATES.setBounds(112, 121, 118, 12);
		contentPane.add(lblDATES);
		


	}
}
