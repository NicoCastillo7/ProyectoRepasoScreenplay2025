package co.com.repaso.utils;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static co.com.repaso.enums.Constantes.*;
import static co.com.repaso.enums.ConstantesNumericas.CERO;
import static co.com.repaso.enums.Separadores.*;


public class LeerJson {
    private static final Logger LOGGER = Logger.getLogger(LeerJson.class);


    public static String lecturaArchivo(String filePath) {
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filePath))) {
            while ((line = br.readLine()) != null)
                stringBuilder.append(line).append(SALTO_LINEA.getValor());

        } catch (IOException ioException) {
            LOGGER.error(MENSAJE_ERROR_LECTURA_ARCHIVO.getValor());
        }
        return stringBuilder.toString();
    }

    public static String leerDatosSesion(String informacionSesion, String tipoCampo) {
        String archivo = lecturaArchivo(RUTA_INFORMACION_SESION.getValor());
        JSONObject jsonObject = new JSONObject(archivo);
        JSONArray jsonArray = jsonObject.getJSONArray(DATOS_SESION.getValor());
        String informacionInicioSesion;
        informacionInicioSesion = jsonArray.getJSONObject(CERO).getJSONObject(informacionSesion).toString();
        return informacionInicioSesion;
    }


    public static String leerDatosUsuario(String informacionUsuario){
        String archivo = lecturaArchivo(RUTA_INFORMACION_USUARIO.getValor());
        JSONObject jsonObject = new JSONObject(archivo);
        JSONArray jsonArray = jsonObject.getJSONArray(DATOS_USUARIO.getValor());
        String informacionUsuarioCuenta;
        informacionUsuarioCuenta = jsonArray.getJSONObject(CERO).getJSONObject(informacionUsuario).toString();
        return informacionUsuarioCuenta;

    }
}
