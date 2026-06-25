package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.table.DefaultTableModel;

import model.accaunt;
import view.view_bank;
import view.view_cuentas;
import view.view_depositos;
import view.view_pagos;

public class logic_view_bank implements ActionListener {

    private view_bank vb;
    private mgAcaunt mga;

    public logic_view_bank(view_bank vb) {

        this.vb = vb;
        this.mga = new mgAcaunt();

        this.vb.btn_cuentas.addActionListener(this);
        this.vb.btn_depositos.addActionListener(this);
        this.vb.btn_pagos.addActionListener(this);

        cargarTabla(vb);
    }

    public static void cargarTabla(view_bank vb) {

        mgAcaunt mga = new mgAcaunt();

        DefaultTableModel modelo =
                (DefaultTableModel) vb.tb_cuentas.getModel();

        modelo.setRowCount(0);

        List<accaunt> cuentas =
                mga.getAllAccaunts();

        for(accaunt ac : cuentas) {

            Object fila[] = {

                    ac.getCuenta(),
                    ac.getMovimiento(),
                    ac.getMonto(),
                    ac.getSaldo()
            };

            modelo.addRow(fila);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == vb.btn_cuentas) {

            view_cuentas vc =
                    new view_cuentas();

            vc.setVisible(true);
        }

        if(e.getSource() == vb.btn_depositos) {

            view_depositos vd =
                    new view_depositos();

            vd.setVisible(true);
        }

        if(e.getSource() == vb.btn_pagos) {

            view_pagos vp =
                    new view_pagos();

            vp.setVisible(true);
        }
    }
}