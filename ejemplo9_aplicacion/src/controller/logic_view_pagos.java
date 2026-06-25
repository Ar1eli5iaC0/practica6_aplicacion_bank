package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import model.accaunt;
import view.view_pagos;

public class logic_view_pagos implements ActionListener {

    private view_pagos vp;
    private mgAcaunt mga;

    public logic_view_pagos(
            view_pagos vp) {

        this.vp = vp;
        this.mga = new mgAcaunt();

        this.vp.btn_pagar
                .addActionListener(this);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        String textoMonto =
                vp.txt_monto.getText()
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

            accaunt datos =
                    mga.consultar(cuenta);

            if(datos == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Cuenta no encontrada");

                return;
            }

            if(monto > datos.getSaldo()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Saldo insuficiente");

                return;
            }

            subprocessPago hilo =
                    new subprocessPago(
                            mga,
                            cuenta,
                            monto);

            hilo.start();

            JOptionPane.showMessageDialog(
                    null,
                    "Retiro realizado");
            logic_view_bank.cargarTabla(
                    session.getBanco());

            vp.dispose();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Monto invalido");

        }
    }
}
