package controller;

import view.view_bank;

public class session {

    private static String usuario;
    private static view_bank banco;

    public static String getUsuario() {
        return usuario;
    }

    public static void setUsuario(String usuario) {
        session.usuario = usuario;
    }

    public static view_bank getBanco() {
        return banco;
    }

    public static void setBanco(view_bank banco) {
        session.banco = banco;
    }
}