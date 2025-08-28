# language: es
Característica: Iniciar sesion en la pagina de cuencuadras y realizar la busqueda de algun producto

  Antecedentes:
    Dado el usuario ha ingresado  a la pagina principal de ciencuadras

  @login
  Esquema del escenario: iniciar sesion
    Cuando el usuario ingresa las  "<credenciales>"
    Entonces el usuario valida el inicio de sesion
    Ejemplos:
      | credenciales  |
      | credenciales1 |

    @ActualizarDatos
    Esquema del escenario: Actualizar datos
    Cuando el usuario ingresa las  "<credenciales>"
    Y el usuario elige la opcion mis datos e ingresa los "<datosActualizados>"
    Entonces el usuario valida la actualizacion correcta
    Ejemplos:
      | credenciales  | datosActualizados  |
      | credenciales1 | datosActualizados1 |