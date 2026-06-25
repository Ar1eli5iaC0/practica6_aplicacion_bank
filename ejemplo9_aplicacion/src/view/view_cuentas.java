package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;

public class view_cuentas extends JFrame {

    public JTextField txt_cuenta;
    public JPasswordField txt_password;
    public JButton btn_crear;

    public view_cuentas() {

        setTitle("Crear Cuenta");
        setSize(400,250);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        JLabel lblCuenta = new JLabel("Cuenta");
        lblCuenta.setBounds(20,40,100,25);
        add(lblCuenta);

        txt_cuenta = new JTextField();
        txt_cuenta.setBounds(120,40,220,25);
        add(txt_cuenta);

        JLabel lblPassword = new JLabel("Contraseña");
        lblPassword.setBounds(20,90,100,25);
        add(lblPassword);

        txt_password = new JPasswordField();
        txt_password.setBounds(120,90,220,25);
        add(txt_password);

        btn_crear = new JButton("CREAR");
        btn_crear.setBounds(120,150,120,30);
        add(btn_crear);
        new controller.logic_view_cuentas(this);
    }
}