package co.com.certificacion.colmedica.automatizacion.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import static co.com.certificacion.colmedica.automatizacion.page.Telemedicina.CITAS_MEDICAS_Y_TELEMEDICINA;
import static co.com.certificacion.colmedica.automatizacion.page.Telemedicina.TELEMEDICINA;

public class SelccionarOpcion implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CITAS_MEDICAS_Y_TELEMEDICINA),
                Click.on(TELEMEDICINA)
        );
    }

    public static SelccionarOpcion citasMedicasYTelemedicina(){
        return Tasks.instrumented(SelccionarOpcion.class);
    }
}
