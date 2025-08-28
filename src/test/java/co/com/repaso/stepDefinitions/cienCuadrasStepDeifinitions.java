package co.com.repaso.stepDefinitions;

import co.com.repaso.models.DatosUsuario;
import co.com.repaso.models.DatosUsuarioInicioSesion;
import co.com.repaso.questions.ValidarActualizacionDatos;
import co.com.repaso.questions.ValidarSesion;
import co.com.repaso.tasks.LoginCienCuadras;
import co.com.repaso.tasks.MisDatos;
import co.com.repaso.utils.MapearModelo;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;

import java.io.IOException;

import static co.com.repaso.utils.LeerJson.leerDatosSesion;
import static co.com.repaso.utils.LeerJson.leerDatosUsuario;

public class cienCuadrasStepDeifinitions {
    DatosUsuarioInicioSesion informacioSesion;
    DatosUsuario informacionUsuario;


    @Cuando("{actor} ingresa las  {string}")
    public void el_usuario_ingresa_las(Actor actor, String datosSesion) throws IOException {
        informacioSesion = MapearModelo.deserializarJson(leerDatosSesion(datosSesion, null), DatosUsuarioInicioSesion.class);
        actor.attemptsTo(LoginCienCuadras.enCienCuadras(informacioSesion));

    }

    @Entonces("{actor} valida el inicio de sesion")
    public void el_usuario_valida_el_inicio_de_sesion(Actor actor) {
        actor.should(GivenWhenThen.seeThat(ValidarSesion.toThe(informacioSesion)));
    }

    @Cuando("{actor} elige la opcion mis datos e ingresa los {string}")
    public void el_usuario_elige_la_opcion_mis_datos_e_ingresa_los(Actor actor, String datosUsuario ) throws IOException {
        informacionUsuario =  MapearModelo.deserializarJson(leerDatosUsuario(datosUsuario), DatosUsuario.class);
        actor.attemptsTo(MisDatos.editarDatos(informacionUsuario));
    }
    @Entonces("{actor} valida la actualizacion correcta")
    public void el_usuario_valida_la_actualizacion_correcta(Actor actor) {
        actor.should(GivenWhenThen.seeThat(ValidarActualizacionDatos.toThe(informacionUsuario)));
    }


}
