package co.com.certificacion.colmedica.automatizacion.quetion;

import co.com.certificacion.colmedica.automatizacion.page.Telemedicina;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class Proceso  implements Question {
    @Override
    public Object answeredBy(Actor actor) {
        System.out.println("**********************************************");
        System.out.println("**********************************************");
        System.out.println("**********************************************");
        System.out.println("**********************************************");
        System.out.println(Telemedicina.SOLICITA_Y_RECIBE_TU_CITA.resolveFor(actor).getText());
        return Telemedicina.SOLICITA_Y_RECIBE_TU_CITA.resolveFor(actor).getText();
    }

    public static Proceso exitoso(){
        return new Proceso();
    }
}
