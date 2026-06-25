package controller;

public class subprocessAccaunt extends Thread {

    private mgAcaunt mga;
    private int cuenta;

    public subprocessAccaunt(
            mgAcaunt mga,
            int cuenta) {

        this.mga = mga;
        this.cuenta = cuenta;
    }

    @Override
    public void run() {

        try {

            sleep(1000);

            mga.createAccaunt(cuenta);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}
