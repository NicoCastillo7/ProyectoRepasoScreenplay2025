package co.com.repaso.tasks;


import co.com.repaso.models.DatosUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.EnterValue;
import net.serenitybdd.screenplay.actions.Scroll;

import static co.com.repaso.userinterfaces.MisDatosUserInterface.*;

public class MisDatos implements Task {

    private final DatosUsuario datosUsuario;

    public MisDatos(DatosUsuario datosUsuario) {
        this.datosUsuario = datosUsuario;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(INPUT_CEUNTA),
                Click.on(INPUT_MIS_DATOS),
                Click.on(SPAN_EDITAR_DATOS),
                Enter.theValue(datosUsuario.getNombre()).into(INPUT_NOMBRE_USUARIO),
                Enter.theValue(datosUsuario.getRazonSocial()).into(INPUT_RAZON_SOCIAL),
                Enter.theValue(datosUsuario.getDireccion()).into(INPUT_DIRECCION),
                Enter.theValue(datosUsuario.getPerfil()).into(INPUT_PERFIL_EMPRESARIAL),
                Enter.theValue(datosUsuario.getEspecialidad()).into(INPUT_ESPECIALIDAD),
                Scroll.to(BTN_GUARDAR_CAMBIOS),
                Scroll.to(BTN_GUARDAR_CAMBIOS),
                Click.on(BTN_GUARDAR_CAMBIOS),
                Scroll.to(INPUT_NOMBRE_USUARIO)

                );

    }

    public static MisDatos editarDatos(DatosUsuario datosUsuario){
        return Tasks.instrumented(MisDatos.class,datosUsuario);
    }

}
