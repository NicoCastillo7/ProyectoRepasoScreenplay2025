package co.com.repaso.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DatosUsuarioInicioSesion {

    String usuario;
    String clave;
    String sesion;
}
