package view;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class view_pagos extends JFrame {

    public JTextField txt_monto;
    public JButton btn_pagar;

    public view_pagos() {

        setTitle("Retiro");
        setSize(350,200);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        JLabel lblMonto = new JLabel("Monto");
        lblMonto.setBounds(20,40,100,25);
        add(lblMonto);

        txt_monto = new JTextField();
        txt_monto.setBounds(100,40,180,25);
        add(txt_monto);

        btn_pagar = new JButton("RETIRAR");
        btn_pagar.setBounds(100,100,140,30);
        add(btn_pagar);
        new controller.logic_view_pagos(this);
    }
}