package co.com.repaso.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static co.com.repaso.enums.Constantes.URL_CIENCUADRAS;

public class Ingresa implements Task {

    public static Ingresa ciencuadras(){return Tasks.instrumented(Ingresa.class);}

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(URL_CIENCUADRAS.getValor()));
    }
}
