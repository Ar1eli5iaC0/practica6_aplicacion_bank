package controller;

public class subprocessDeposito extends Thread {

    private mgAcaunt mga;
    private int cuenta;
    private double monto;

    public subprocessDeposito(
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

            mga.deposito(
                    cuenta,
                    monto);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
}
