package co.com.repaso.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DatosUsuario {

    String nombre;

    String razonSocial;

    String direccion;

    String perfil;

    String especialidad;

}
