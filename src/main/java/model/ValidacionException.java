//Es una excepción personalizada.
// En lugar de que el programa se caiga con un error genérico de Java
// cuando alguien escribe 0 envíos o un correo malo, el modelo lanza esta excepción con
// un mensaje claro para que la pantalla se lo muestre al usuario

package model;

public class ValidacionException extends Exception {

  public ValidacionException(String mensaje) {
    super(mensaje);
  }
}