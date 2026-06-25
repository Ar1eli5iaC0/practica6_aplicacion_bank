package controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.accaunt;
import model.accauntDAO;

public class mgAcaunt {

    private accauntDAO adao;

    public synchronized boolean createAccaunt(int cuenta) {

        adao = new accauntDAO();

        if (adao.existeCuenta(cuenta)) {
            return false;
        }

        accaunt ac = new accaunt(
                cuenta,
                200.0,
                0,
                0.0,
                LocalDate.now());

        adao = new accauntDAO(ac);

        try {

            adao.writerAcaunt();

            return true;

        } catch (IOException e) {

            e.printStackTrace();
        }

        return false;
    }

    public synchronized boolean deposito(
            int cuenta,
            double monto) {

        adao = new accauntDAO();

        accaunt ac =
                adao.readAccaunt(cuenta);

        if (ac == null) {
            return false;
        }

        ac.setSaldo(
                ac.getSaldo() + monto);

        ac.setMovimiento(
                ac.getMovimiento() + 1);

        ac.setMonto(monto);

        ac.setFecha(LocalDate.now());

        try {

            new accauntDAO(ac)
                    .writerAcaunt();

            return true;

        } catch (IOException e) {

            e.printStackTrace();
        }

        return false;
    }

    public synchronized boolean retiro(
            int cuenta,
            double monto) {

        adao = new accauntDAO();

        accaunt ac =
                adao.readAccaunt(cuenta);

        if (ac == null) {
            return false;
        }

        if (monto > ac.getSaldo()) {
            return false;
        }

        ac.setSaldo(
                ac.getSaldo() - monto);

        ac.setMovimiento(
                ac.getMovimiento() + 1);

        ac.setMonto(monto);

        ac.setFecha(LocalDate.now());

        try {

            new accauntDAO(ac)
                    .writerAcaunt();

            return true;

        } catch (IOException e) {

            e.printStackTrace();
        }

        return false;
    }

    public synchronized accaunt consultar(
            int cuenta) {

        adao = new accauntDAO();

        return adao.readAccaunt(cuenta);
    }

    public synchronized List<accaunt> getAllAccaunts() {

        List<accaunt> lista =
                new ArrayList<>();

        File carpeta =
                new File("src/resources/");

        File archivos[] =
                carpeta.listFiles();

        if (archivos == null) {
            return lista;
        }

        adao = new accauntDAO();

        for (File archivo : archivos) {

            if (!archivo.getName()
                    .equals("usuarios.txt")) {

                try {

                    String nombre =
                            archivo.getName()
                            .replace(".txt", "");

                    int cuenta =
                            Integer.parseInt(
                                    nombre);

                    accaunt ac =
                            adao.readAccaunt(
                                    cuenta);

                    if (ac != null) {

                        lista.add(ac);

                    }

                } catch (Exception e) {

                }
            }
        }

        return lista;
    }
}