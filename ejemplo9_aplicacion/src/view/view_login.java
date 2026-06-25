package view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class view_login extends JFrame{
	public JTextField txt_user;
	public JPasswordField txt_pwd;
	public JButton btn_ingreso;
	public view_login() {
		getContentPane().setLayout(null);
		
		txt_user = new JTextField();
		txt_user.setBounds(104, 55, 327, 19);
		getContentPane().add(txt_user);
		txt_user.setColumns(10);
		
		txt_pwd = new JPasswordField();
		txt_pwd.setBounds(104, 100, 327, 19);
		getContentPane().add(txt_pwd);
		
		JLabel lblNewLabel = new JLabel("CUENTA");
		lblNewLabel.setBounds(10, 58, 84, 16);
		getContentPane().add(lblNewLabel);
		
		JLabel PASSWORD = new JLabel("CLAVE");
		PASSWORD.setBounds(10, 100, 84, 23);
		getContentPane().add(PASSWORD);
		
		btn_ingreso = new JButton("INGRESAR");
		btn_ingreso.setBounds(104, 148, 256, 20);
		getContentPane().add(btn_ingreso);
		
		setTitle("Login");
		setSize(500,250);
		setResizable(false);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		new controller.logic_view_login(this);
	}
}
