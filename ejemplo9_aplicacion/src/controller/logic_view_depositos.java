package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import view.view_depositos;

public class logic_view_depositos implements ActionListener {

    private view_depositos vd;
    private mgAcaunt mga;

    public logic_view_depositos(
            view_depositos vd) {

        this.vd = vd;
        this.mga = new mgAcaunt();

        this.vd.btn_depositar
                .addActionListener(this);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        String textoMonto =
                vd.txt_monto.getText()
                .trim();

        if(textoMonto.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Ingrese un monto");

            return;
        }

        try {

            double monto =
                    Double.parseDouble(
                            textoMonto);

            if(monto <= 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Monto invalido");

                return;
            }

            int cuenta =
                    Integer.parseInt(
                            session.getUsuario());

            subprocessDeposito hilo =
                    new subprocessDeposito(
                            mga,
                            cuenta,
                            monto);

            hilo.start();

            JOptionPane.showMessageDialog(
                    null,
                    "Deposio realizado");
            logic_view_bank.cargarTabla(
                    session.getBanco());

            vd.dispose();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Monto invalido");

        }
    }
}
