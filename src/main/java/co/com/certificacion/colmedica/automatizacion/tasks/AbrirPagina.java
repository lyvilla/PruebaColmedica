package co.com.certificacion.colmedica.automatizacion.tasks;


import co.com.certificacion.colmedica.automatizacion.page.Telemedicina;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;


public class AbrirPagina implements Task {

    private Telemedicina IrATelemedicina;

   @Override
    public <T extends Actor> void performAs(T theActor) {
       theActor.attemptsTo(Open.browserOn(IrATelemedicina));
    }

    public static AbrirPagina telemedicina(){
        return Tasks.instrumented(AbrirPagina.class);
    }
}
