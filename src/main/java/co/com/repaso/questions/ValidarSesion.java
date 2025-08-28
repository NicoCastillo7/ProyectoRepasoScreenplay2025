package co.com.repaso.questions;

import co.com.repaso.models.DatosUsuarioInicioSesion;
import co.com.repaso.userinterfaces.DatosInicioSesionUserInterface;
import io.cucumber.java.it.Dati;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ValidarSesion implements Question<Boolean> {

    DatosUsuarioInicioSesion datosInicioSesion;

    public ValidarSesion(DatosUsuarioInicioSesion datosInicioSesion) {
        this.datosInicioSesion = datosInicioSesion;
    }


    @Override
    public Boolean answeredBy(Actor actor) {

        String valor = datosInicioSesion.getSesion();
        boolean result;
        String nameSesion = Text.of(DatosInicioSesionUserInterface.NAME_SESION).answeredBy(actor);
        if(valor.equals(nameSesion)){
            result = true;
            System.out.println(datosInicioSesion.getSesion());

        }
        else{
            result = false;

        }

        return result;
    }

    public static  ValidarSesion toThe(DatosUsuarioInicioSesion datosInicioSesion){
        return new ValidarSesion(datosInicioSesion);
    }
}
