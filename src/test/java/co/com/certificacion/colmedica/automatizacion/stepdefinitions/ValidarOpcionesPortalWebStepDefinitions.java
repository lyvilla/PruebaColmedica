package co.com.certificacion.colmedica.automatizacion.stepdefinitions;

import co.com.certificacion.colmedica.automatizacion.page.CentrosMedicos;
import co.com.certificacion.colmedica.automatizacion.quetion.Proceso;
import co.com.certificacion.colmedica.automatizacion.quetion.VerificarQueCarga;
import co.com.certificacion.colmedica.automatizacion.tasks.AbrirPagina;
import co.com.certificacion.colmedica.automatizacion.tasks.IrAcentros;
import co.com.certificacion.colmedica.automatizacion.tasks.SeleccionarOpcionCentros;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import co.com.certificacion.colmedica.automatizacion.tasks.SelccionarOpcion;
import net.serenitybdd.screenplay.GivenWhenThen;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class ValidarOpcionesPortalWebStepDefinitions {


    @Dado("que el {string} se encuentra en la pagina principal del portal web")
    public void que_el_se_encuentra_en_la_pagina_principal_del_portal_web(String actor) {
        theActorCalled(actor).wasAbleTo(AbrirPagina.telemedicina());

    }
    @Cuando("el usuario ingrese a la opcion Telemedicina")
    public void el_usuario_ingrese_a_la_opcion_telemedicina() {
      theActorInTheSpotlight().attemptsTo(SelccionarOpcion.citasMedicasYTelemedicina());
    }
    @Entonces("debera ver el titulo {string}")
    public void debera_ver_el_titulo(String mensaje) {
        theActorInTheSpotlight().should(GivenWhenThen.seeThat(Proceso.exitoso(), equalTo(mensaje)));

    }

    @Cuando("el usuario ingrese a la opcion Centros medicos")
    public void el_usuario_ingrese_a_la_opcion_centros_medicos() {
        theActorInTheSpotlight().attemptsTo(SeleccionarOpcionCentros.odontologicos());
    }
    @Cuando("de clic en la opcion Centros Odontologicos Colmedica")
    public void de_clic_en_la_opcion_centros_odontologicos_colmedica() {
        theActorInTheSpotlight().attemptsTo(IrAcentros.odontologicos());

    }

    @Entonces("debera ver el titulo en el mapa {string}")
    public void debera_ver_el_titulo_en_el_mapa(String titulo) {

        theActorInTheSpotlight().should(GivenWhenThen.seeThat(VerificarQueCarga.Elmapa(), equalTo(titulo)));

    }
}
