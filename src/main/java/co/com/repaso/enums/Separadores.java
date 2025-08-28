package co.com.repaso.enums;

public enum Separadores {

    VACIO(""),
    ESPACIO(" "),
    DOBLE_ESPACIO("  "),
    PUNTO("."),
    DOS_PUNTOS(":"),
    SALTO_LINEA("\n"),
    COMILLAS("\""),

    COMILLA_SIMPLE("'"),

    PARENTESIS_CERRRAR(")"),
    STRING_FORMAT("%s");

    private final String valor;

    Separadores(String valor){
        this.valor=valor;
    }

    public String getValor() {
        return valor;
    }

}
