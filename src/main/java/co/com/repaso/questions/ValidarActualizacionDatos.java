package co.com.repaso.questions;

import co.com.repaso.models.DatosUsuario;
import co.com.repaso.userinterfaces.DatosInicioSesionUserInterface;
import co.com.repaso.userinterfaces.MisDatosUserInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.questions.Text;

public class ValidarActualizacionDatos implements Question<Boolean> {
    DatosUsuario datosUsuario;

    public ValidarActualizacionDatos(DatosUsuario datosUsuario) {
        this.datosUsuario = datosUsuario;
    }


    @Override
    public Boolean answeredBy(Actor actor) {

        String valor = datosUsuario.getNombre();
        boolean result;
        String name =  Attribute.of(MisDatosUserInterface.INPUT_NOMBRE_USUARIO)
                .named("value")
                .answeredBy(actor);
        System.out.println(" NOMBRE QUE SE OBTIENE----------- " + name);
        System.out.println(" NOMBRE DATOS---------- " + valor);
        return valor.equals(name);
    }


    public static ValidarActualizacionDatos toThe(DatosUsuario datosUsuario) {
        return new ValidarActualizacionDatos(datosUsuario);
    }
}
