package co.com.certificacion.colmedica.automatizacion.page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("https://qa.drupal.colmedica.com/")


public class Telemedicina extends PageObject {

    public static final Target CITAS_MEDICAS_Y_TELEMEDICINA=Target.the("Click en citas medicas y telemedicina")
            .locatedBy(" //*[@class='tb-megamenu-item level-1 mega menu-citas mega-align-left dropdown']/span");

    public static final Target TELEMEDICINA=Target.the("Click en telemedicina")
            .locatedBy("//*[@data-id='menu_link_content:93541311-3f49-4ec0-b5f4-02392ec80eb1']/a");

    public static final Target SOLICITA_Y_RECIBE_TU_CITA=Target.the("Comparar resultado")
            .located(By.id("title-46"));



}
