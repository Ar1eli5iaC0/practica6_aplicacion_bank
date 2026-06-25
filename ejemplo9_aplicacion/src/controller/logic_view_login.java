package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import model.userDAO;
import view.view_bank;
import view.view_login;

public class logic_view_login implements ActionListener {

    private view_login vl;
    private userDAO udao;

    public logic_view_login(view_login vl) {

        this.vl = vl;
        this.udao = new userDAO();

        this.vl.btn_ingreso.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String usuario =
                vl.txt_user.getText().trim();

        String password =
                String.valueOf(
                        vl.txt_pwd.getPassword());

        if(usuario.isEmpty() ||
                password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Complete todos los campos");

            return;
        }

        if(udao.validarUsuario(
                usuario,
                password)) {

            session.setUsuario(usuario);

            view_bank vb =
                    new view_bank();

            session.setBanco(vb);

            vb.setVisible(true);

            vl.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Usuario o contraseña incorrectos");
        }
    }
}