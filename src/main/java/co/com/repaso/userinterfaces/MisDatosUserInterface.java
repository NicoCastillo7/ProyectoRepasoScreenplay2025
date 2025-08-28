package co.com.repaso.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MisDatosUserInterface {

    public static final Target INPUT_CEUNTA = Target.the("Boton de cuenta").located(By.xpath("(//div[contains(text(),'NS')])[1]"));
    public static final Target INPUT_MIS_DATOS = Target.the("Opcion de mis datos").located(By.xpath("//a[contains(text(),'Mis Datos')]"));

    public static final Target SPAN_EDITAR_DATOS = Target.the("Opcion de mis datos").located(By.xpath("//span[contains(text(),'Editar datos')]"));

    public static final Target INPUT_NOMBRE_USUARIO = Target.the("Campo nombre usuario").located(By.xpath("//input[@placeholder='Nombre de usuario']"));
    public static final Target INPUT_RAZON_SOCIAL = Target.the("Campo Razon Social").located(By.xpath("//input[@placeholder='Razón social']"));

    public static final Target INPUT_DIRECCION = Target.the("Campo Razon Social").located(By.xpath("//input[@placeholder='Dirección oficina principal']"));
    public static final Target INPUT_PERFIL_EMPRESARIAL = Target.the("Campo Perfil Empresarial").located(By.xpath("//textarea[@data-placeholder='Perfil general empresarial']"));

    public static final Target INPUT_ESPECIALIDAD = Target.the("Campo Especialidad").located(By.xpath("//textarea[@placeholder='Especialidad']"));
    public static final Target BTN_GUARDAR_CAMBIOS = Target.the("Campo Especialidad").located(By.xpath("//span[contains(text(),'Guardar Cambios')]"));





}
