//(Interfaz): Es un contrato que define
// un único metodo: obtenerResumen().
//  Garantiza que cualquier clase que la implemente sabrá entregar un texto corto y legible
//  con sus datos principales y su valor final.

package model;

public interface Resumible {

    String obtenerResumen();
}