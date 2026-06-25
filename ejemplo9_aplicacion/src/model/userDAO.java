package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class userDAO {

    private final String path = "src/resources/usuarios.txt";

    public boolean validarUsuario(String usuario, String password) {

        try {

            File archivo = new File(path);

            if (!archivo.exists()) {
                return false;
            }

            BufferedReader br = new BufferedReader(new FileReader(archivo));

            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(";");

                if (datos[0].equals(usuario)
                        && datos[1].equals(password)) {

                    br.close();
                    return true;
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean registrarUsuario(String usuario,
            String password) {

        try {

            FileWriter fw =
                    new FileWriter(path, true);

            fw.write(usuario + ";"
                    + password
                    + "\n");

            fw.close();

            return true;

        } catch (IOException e) {

            e.printStackTrace();
        }

        return false;
    }
}
