package co.com.repaso.tasks;

import co.com.repaso.models.DatosUsuarioInicioSesion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static co.com.repaso.enums.ConstantesNumericas.DIEZ;
import static co.com.repaso.userinterfaces.DatosInicioSesionUserInterface.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginCienCuadras implements Task {

    private final DatosUsuarioInicioSesion datosinInicioSesion;

    public LoginCienCuadras(DatosUsuarioInicioSesion datosinInicioSesion) {
        this.datosinInicioSesion = datosinInicioSesion;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SPAN_INGRESAR, isClickable()).forNoMoreThan(Duration.ofSeconds(DIEZ)) ,
                Click.on(SPAN_INGRESAR),
                Enter.theValue(datosinInicioSesion.getUsuario()).into(INPUT_CORREO),
                Enter.theValue(datosinInicioSesion.getClave()).into(INPUT_CLAVE),
                Click.on(BTN_INICIAR_SESION),
                WaitUntil.the(NAME_SESION, isVisible()).forNoMoreThan(Duration.ofSeconds(DIEZ)));

    }

    public static  LoginCienCuadras enCienCuadras(DatosUsuarioInicioSesion datosinInicioSesion){
        return Tasks.instrumented(LoginCienCuadras.class,datosinInicioSesion);
    }
}
