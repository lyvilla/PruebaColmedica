package co.com.certificacion.colmedica.automatizacion.page;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class CentrosMedicos {

    public static final Target CENTROS_MEDICOS=Target.the("Click en centros médicos")
            .locatedBy("//*[@data-id='menu_link_content:0b9eb9be-dcef-43b2-891b-d78fa5cd26f3']/span");

    public static final Target CENTROS_ODONTOLOGICOS=Target.the("Click en centros médicos")
            .locatedBy("//*[@data-id='menu_link_content:df361ed3-448e-41c5-a2d0-2ff6b58f8f7d']/a");

    public static final Target CENTROS_ODONTOLOGICOS_COLMEDICA_BOGOTA=Target.the("Revisar el contenido")
            .located(By.xpath("//*[text()='Escribe o selecciona tu ciudad:']"));
}

//*[@class='i4ewOd-pzNkMb-r4nke-LS81yb di8rgd-TEhSn SfQLQb-fI6EEc']/div[3]
