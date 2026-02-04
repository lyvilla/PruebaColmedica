package co.com.certificacion.colmedica.automatizacion.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static co.com.certificacion.colmedica.automatizacion.page.CentrosMedicos.CENTROS_ODONTOLOGICOS;

public class IrAcentros implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CENTROS_ODONTOLOGICOS));
    }
    public static IrAcentros odontologicos(){
        return Tasks.instrumented(IrAcentros.class);
    }

}
