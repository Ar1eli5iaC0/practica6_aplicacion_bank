package view;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class view_bank extends JFrame {

    public JTable tb_cuentas;
    public JButton btn_cuentas;
    public JButton btn_depositos;
    public JButton btn_pagos;
    public DefaultTableModel modelo;

    public view_bank() {

        setTitle("Banco");
        setSize(530, 500);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        btn_cuentas = new JButton("CUENTAS");
        btn_cuentas.setBounds(27, 28, 100, 25);
        getContentPane().add(btn_cuentas);

        btn_depositos = new JButton("DEPOSITOS");
        btn_depositos.setBounds(150, 28, 120, 25);
        getContentPane().add(btn_depositos);

        btn_pagos = new JButton("PAGOS");
        btn_pagos.setBounds(300, 28, 100, 25);
        getContentPane().add(btn_pagos);

        modelo = new DefaultTableModel();
        modelo.addColumn("CUENTAS");
        modelo.addColumn("DEPOSITOS");
        modelo.addColumn("RETIROS");
        modelo.addColumn("SALDO");
        setLocationRelativeTo(null);

        tb_cuentas = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tb_cuentas);
        scroll.setBounds(10, 70, 490, 350);
        getContentPane().add(scroll);

        setLocationRelativeTo(null);
        new controller.logic_view_bank(this);
    }
}
