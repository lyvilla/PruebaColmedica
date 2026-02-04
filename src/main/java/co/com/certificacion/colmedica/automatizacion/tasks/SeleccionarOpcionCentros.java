package co.com.certificacion.colmedica.automatizacion.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static co.com.certificacion.colmedica.automatizacion.page.CentrosMedicos.CENTROS_MEDICOS;
import static co.com.certificacion.colmedica.automatizacion.page.CentrosMedicos.CENTROS_ODONTOLOGICOS;

public class SeleccionarOpcionCentros implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CENTROS_MEDICOS));
    }

    public static SeleccionarOpcionCentros odontologicos(){
        return Tasks.instrumented(SeleccionarOpcionCentros.class);
    }
}
