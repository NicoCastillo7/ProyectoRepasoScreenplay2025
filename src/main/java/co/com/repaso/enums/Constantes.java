package co.com.repaso.enums;

public enum Constantes {

	USER_DIR("user.dir"),
	URL_CIENCUADRAS ("https://www.ciencuadras.com/"),
	MENSAJE_ERROR_LECTURA_ARCHIVO("No se logró leer el archivo de forma exitosa"),

	DATOS_SESION("datosSesion"),
	DATOS_USUARIO("informacionUsuario"),
	RUTA_INFORMACION_SESION(System.getProperty(USER_DIR.getValor()) + "\\src\\test\\resources\\json\\informacion_sesion.json"),
	RUTA_INFORMACION_USUARIO(System.getProperty(USER_DIR.getValor()) + "\\src\\test\\resources\\json\\informacion_usuario.json");


	private final String valor;
	private final Boolean bandera = false;

	Constantes(String valor) {
		this.valor = valor;
	}

	public String getValor() {
		return valor;
	}

}
