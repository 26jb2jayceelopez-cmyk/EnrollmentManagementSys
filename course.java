package enrollment_system;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class course extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textCourseName;
	private JTextField textUnit;
	private JTextField textDescription;
	private JTable table;
	private JScrollPane scrollPane;
	private JButton btnAddButton;
	private JButton btnUpdate;
	private JButton btnDelete;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					course frame = new course();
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
	public course() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 660, 359);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblUnit = new JLabel("Units");
		lblUnit.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblUnit.setBounds(10, 82, 90, 13);
		contentPane.add(lblUnit);
		
		textCourseName = new JTextField();
		textCourseName.setBounds(106, 45, 198, 24);
		contentPane.add(textCourseName);
		textCourseName.setColumns(10);
		
		JLabel lblcoursename = new JLabel("Course Name:");
		lblcoursename.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblcoursename.setBounds(10, 48, 90, 13);
		contentPane.add(lblcoursename);
		
		textUnit = new JTextField();
		textUnit.setColumns(10);
		textUnit.setBounds(106, 79, 198, 24);
		contentPane.add(textUnit);
		
		JLabel lblDescription = new JLabel("Description");
		lblDescription.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblDescription.setBounds(10, 130, 90, 13);
		contentPane.add(lblDescription);
		
		textDescription = new JTextField();
		textDescription.setColumns(10);
		textDescription.setBounds(106, 127, 198, 91);
		contentPane.add(textDescription);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(47, 238, 528, 74);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		btnAddButton = new JButton("Add");
		btnAddButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				    String C_name = textCourseName.getText();
			        String units = textUnit.getText(); // String muna ito
			        String desc = textDescription.getText();

			        // 2. Ang SQL query (insert command)
			        String sql = "INSERT INTO course (course_name, units, description) VALUES (?, ?, ?)";
			         if(C_name.isEmpty() || units.isEmpty() || desc.isEmpty()) {
			        	 JOptionPane.showMessageDialog(null,"Please fill all in all fields");
			        	 return;
			         }
			        try {
			            Connection con = DbConnect.getConnect();
			            PreparedStatement pst = con.prepareStatement(sql);
			            
			            // I-convert ang String na 'unitsText' papuntang Integer
			            int unitsInt = Integer.parseInt(units); 
			            pst.setString(1, C_name);
			            pst.setInt(2, unitsInt); 
			            
			            pst.setString(3, desc);

			            // 4. I-save sa database
			            pst.executeUpdate();
			            
			            JOptionPane.showMessageDialog(null, "Data Added Successfully!");

			            textCourseName.setText("");
			            textUnit.setText("");
			            textDescription.setText("");

			        } catch (NumberFormatException ex) {
			           
			            JOptionPane.showMessageDialog(null, "Error: Units must be number!");
			        } catch (Exception ex) {
			            JOptionPane.showMessageDialog(null, "Error!: " + ex.getMessage());
			        }
			    }
			});
		btnAddButton.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnAddButton.setBounds(430, 75, 96, 24);
		contentPane.add(btnAddButton);
		
		btnUpdate = new JButton("Update");
		btnUpdate.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnUpdate.setBounds(430, 123, 96, 24);
		contentPane.add(btnUpdate);
		
		btnDelete = new JButton("Delete");
		btnDelete.setFont(new Font("Bookman Old Style", Font.BOLD, 13));
		btnDelete.setBounds(430, 174, 96, 24);
		contentPane.add(btnDelete);

	}

}
