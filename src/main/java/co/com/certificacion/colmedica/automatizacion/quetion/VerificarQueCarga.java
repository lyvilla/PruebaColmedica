package co.com.certificacion.colmedica.automatizacion.quetion;

import co.com.certificacion.colmedica.automatizacion.page.CentrosMedicos;
import co.com.certificacion.colmedica.automatizacion.page.Telemedicina;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class VerificarQueCarga implements Question {
    @Override
    public Object answeredBy(Actor actor) {

        return CentrosMedicos.CENTROS_ODONTOLOGICOS_COLMEDICA_BOGOTA.resolveFor(actor).getText();

    }

    public static VerificarQueCarga Elmapa(){
        return new VerificarQueCarga();
    }
}
