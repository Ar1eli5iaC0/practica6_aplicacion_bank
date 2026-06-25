package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import model.userDAO;
import view.view_cuentas;

public class logic_view_cuentas implements ActionListener {

    private view_cuentas vc;
    private mgAcaunt mga;

    public logic_view_cuentas(view_cuentas vc) {

        this.vc = vc;
        this.mga = new mgAcaunt();

        this.vc.btn_crear.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String cuenta =
                vc.txt_cuenta.getText().trim();

        String password =
                String.valueOf(
                        vc.txt_password.getPassword());

        if(cuenta.isEmpty() ||
                password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Complete todos los campos");

            return;
        }

        try {

            int numeroCuenta =
                    Integer.parseInt(cuenta);

            userDAO udao =
                    new userDAO();

            boolean registrado =
                    udao.registrarUsuario(
                            cuenta,
                            password);

            if(!registrado) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error al registrar usuario");

                return;
            }

            subprocessAccaunt hilo =
                    new subprocessAccaunt(
                            mga,
                            numeroCuenta);

            hilo.start();

            JOptionPane.showMessageDialog(
                    null,
                    "Cuenta creada correctamente");
            logic_view_bank.cargarTabla(
                    session.getBanco());

            vc.dispose();

        } catch(NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "La cuenta debe ser numerica");

        }
    }
}
