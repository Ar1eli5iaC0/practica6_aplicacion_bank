package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class accauntDAO {

    private accaunt cuentaa;

    private final String path = "src/resources/";

    public accauntDAO() {

    }

    public accauntDAO(accaunt cuentaa) {
        this.cuentaa = cuentaa;
    }

    public boolean writerAcaunt() throws IOException {

        FileWriter out =
                new FileWriter(
                        path +
                        cuentaa.getCuenta()
                        + ".txt");

        out.write(cuentaa.toString());

        out.close();

        return true;
    }

    public accaunt readAccaunt(
            int numeroCuenta) {

        try {

            File archivo =
                    new File(path
                    + numeroCuenta
                    + ".txt");

            if (!archivo.exists()) {
                return null;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    archivo));

            String linea =
                    br.readLine();

            br.close();

            String datos[] =
                    linea.split(";");

            return new accaunt(

                    Integer.parseInt(datos[0]),
                    Double.parseDouble(datos[1]),
                    Integer.parseInt(datos[2]),
                    Double.parseDouble(datos[3]),
                    LocalDate.parse(datos[4])

            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public boolean existeCuenta(
            int cuenta) {

        File archivo =
                new File(path
                + cuenta
                + ".txt");

        return archivo.exists();
    }
}
