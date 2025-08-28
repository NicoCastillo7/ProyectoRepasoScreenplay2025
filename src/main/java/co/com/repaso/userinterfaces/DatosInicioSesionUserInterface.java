package co.com.repaso.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatosInicioSesionUserInterface {

    public static final Target SPAN_INGRESAR = Target.the("Boton para iniciar sesion").located(By.xpath("(//span[contains(text(),'Ingresar')])[1]"));

    public static final Target INPUT_CORREO = Target.the("Campoo para ingresar el usuario").located(By.xpath("//input[@id-autqa='cc-home-login-email-input']"));

    public static final Target INPUT_CLAVE= Target.the("Campo para ingresar la contraseña").located(By.xpath("//input[@id-autqa='cc-home-login-password-input']"));

    public static final Target BTN_INICIAR_SESION = Target.the("Boton para iniciar sesion").located(By.xpath("//button[@class='login__submit-btn']"));

    public static final Target NAME_SESION = Target.the("Extrae el nombre de la sesion").located(net.serenitybdd.core.annotations.findby.By.xpath("(//div[contains(text(),' NS ')])[1]"));


}
