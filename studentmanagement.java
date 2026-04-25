package enrollment_system;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.DefaultComboBoxModel;
import java.awt.SystemColor;
import javax.swing.table.DefaultTableModel;

public class studentmanagement extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtS_name;
	private JTextField txtAddress;
	private JTextField textStudent_Id;
	private JTable table;
	

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					studentmanagement frame = new studentmanagement();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public studentmanagement() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 597, 396);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblS_info = new JLabel("Student Information");
		lblS_info.setBounds(10, 22, 114, 13);
		contentPane.add(lblS_info);
		
		JLabel lblprogram = new JLabel("Program: ");
		lblprogram.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblprogram.setBounds(10, 104, 62, 25);
		contentPane.add(lblprogram);
		
		JComboBox comboProgram = new JComboBox();
		comboProgram.setModel(new DefaultComboBoxModel(new String[] {"BSIT", "BSBA", "BSCS", "BSCPE", "BSIS"}));
		comboProgram.setBounds(132, 108, 147, 21);
		contentPane.add(comboProgram);
		
		JLabel lblStudentName = new JLabel("Student Name");
		lblStudentName.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblStudentName.setBounds(10, 139, 114, 25);
		contentPane.add(lblStudentName);
		
		txtS_name = new JTextField();
		txtS_name.setBounds(132, 144, 147, 20);
		contentPane.add(txtS_name);
		txtS_name.setColumns(10);
		
		JLabel lblAddress = new JLabel("Address");
		lblAddress.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblAddress.setBounds(10, 182, 114, 25);
		contentPane.add(lblAddress);
		
		txtAddress = new JTextField();
		txtAddress.setColumns(10);
		txtAddress.setBounds(132, 187, 147, 20);
		contentPane.add(txtAddress);
		
		JLabel lblYearLevel = new JLabel("Year Level:");
		lblYearLevel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblYearLevel.setBounds(10, 217, 114, 25);
		contentPane.add(lblYearLevel);
		
		JComboBox comboYearlevel = new JComboBox();
		comboYearlevel.setModel(new DefaultComboBoxModel(new String[] {"1st Year", "2nd Year", "3rd Year", "4th Year"}));
		comboYearlevel.setBounds(132, 221, 147, 21);
		contentPane.add(comboYearlevel);
		
		JButton btnAddButton = new JButton("Add");
		btnAddButton.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnAddButton.setBounds(395, 74, 96, 24);
		contentPane.add(btnAddButton);
		btnAddButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		
		        String name = txtS_name.getText(); // Student Name
		        String address = txtAddress.getText(); // Address (palitan ang var name kung iba)
		        String program = comboProgram.getSelectedItem().toString(); 
		        String yearLevel = comboYearlevel.getSelectedItem().toString();

		        try {
		    
		            Connection con = DbConnect.getConnect(); 
		            
		          
		            String query = "INSERT INTO student (program_name, student_name, student_address, student_yrlevel) VALUES (?, ?, ?, ?)";
		            PreparedStatement pst = con.prepareStatement(query);
		            
		            pst.setString(1, program);
		            pst.setString(2, name);
		            pst.setString(3, address); 
		            pst.setString(4, yearLevel);

		            // 4. I-execute ang update
		            int result = pst.executeUpdate();

		            if (result > 0) {
		                JOptionPane.showMessageDialog(null, "Successfully Added to Database!");
		            
		               txtS_name.setText("");
		               txtAddress.setText("");
		            }

		            pst.close();
		            con.close();

		        }  catch (Exception ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        }
		    }
		});
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String id = textStudent_Id.getText(); 
		        String program = comboProgram.getSelectedItem().toString();
		        String name = txtS_name.getText();
		        String address = txtAddress.getText();
		        String year = comboYearlevel.getSelectedItem().toString();

		        // 2. I-check kung may laman ang ID field
		        if (id.isEmpty() || id.equals("(AUTO)")) {
		            JOptionPane.showMessageDialog(null, "Please select a student record to update first!");
		            return;
		        }

		        String sql = "UPDATE student SET program=?, student_name=?, address=?, year_level=? WHERE student_id=?";

		        try {
		            Connection con = DbConnect.getConnect();
		            PreparedStatement pst = con.prepareStatement(sql);

		            // Ipasok ang mga bagong values
		            pst.setString(1, program);
		            pst.setString(2, name);
		            pst.setString(3, address);
		            pst.setString(4, year);
		            pst.setString(5, id); // Ito ang WHERE clause

		            int result = pst.executeUpdate();

		            if (result > 0) {
		                JOptionPane.showMessageDialog(null, "Student Record Updated Successfully!");
		            } else {
		                JOptionPane.showMessageDialog(null, "Record not found!");
		            }

		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
		        }
		    }
		});

			
		btnUpdate.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnUpdate.setBounds(395, 124, 96, 24);
		contentPane.add(btnUpdate);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnDelete.setBounds(395, 175, 96, 24);
		contentPane.add(btnDelete);
		
		JLabel lblStudentId = new JLabel("Student ID:");
		lblStudentId.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblStudentId.setBounds(10, 60, 91, 25);
		contentPane.add(lblStudentId);
		
		textStudent_Id = new JTextField();
		textStudent_Id.setEditable(false);
		textStudent_Id.setForeground(SystemColor.menu);
		textStudent_Id.setText("(AUTO)");
		textStudent_Id.setColumns(10);
		textStudent_Id.setBounds(132, 65, 147, 20);
		contentPane.add(textStudent_Id);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(20, 252, 500, 97);
		contentPane.add(scrollPane_1);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"student_id", "Year Level", "program", "address", "student_name"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(92);
		table.getColumnModel().getColumn(1).setPreferredWidth(85);
		table.getColumnModel().getColumn(4).setPreferredWidth(106);
		table.setBounds(20, 252, 500, 97);
		contentPane.add(table);

	}
}
