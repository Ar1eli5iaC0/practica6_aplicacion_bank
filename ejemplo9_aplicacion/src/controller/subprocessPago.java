package controller;

public class subprocessPago extends Thread {

    private mgAcaunt mga;
    private int cuenta;
    private double monto;

    public subprocessPago(
            mgAcaunt mga,
            int cuenta,
            double monto) {

        this.mga = mga;
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void run() {

        try {

            sleep(1000);

            mga.retiro(
                    cuenta,
                    monto);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}