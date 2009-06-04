/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package radioss;

/**
 *
 * @author under
 *
 * Class Emisora
 */
public class Emisora {

  //
  // Fields
  //

  private Artista[] listaArtistas;
  private int conteoRealArtistas = 0;

  //
  // Constructors
  //
  /**
   * Constructor de Emisora
   * @param maxColeccionArtistas La maxima capacidad de Artistas q
   * tendra la Emisora.
   */
  public Emisora (int maxColeccionArtistas) {
      listaArtistas = new Artista[maxColeccionArtistas];
  };

  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of listaArtistas
   * @param newVar the new value of listaArtistas
   */
  private void setListaArtistas ( Artista[] newVar ) {
    listaArtistas = newVar;
  }

  /**
   * Get the value of listaArtistas
   * @return the value of listaArtistas
   */
  private Artista[] getListaArtistas ( ) {
    return listaArtistas;
  }

  //
  // Other methods
  //

  /**
   * Agrega un artista a la lista de Artistas dentro de la Emisora.
   * @param        nombre El nombre del artista para adicionar al arreglo de
   * Artistas
   * @param        codigoId El codigo q lo identifica.
   * @param        nacionalidad La nacionalidad del artista, cubano o su pais de
   * procedencia.
   * @param        tipoAgrupacion El tipo de agrupacion q es, solista, duo o grupo.
   */
  public void agregarArtista( String nombre, int codigoId, String nacionalidad, TipoAgrupacion tipoAgrupacion ) {

  }


  /**
   * Elimina un artista de la lista de Artistas de la Emisora.
   * @param        nombre Nombre del artista para eliminar del arreglo de Artistas
   */
  public void eliminarArtista( String nombre )
  {

  }


  /**
   * Agrega un album a un artista determinado.
   * @param        nombre
   * @param        Album
   */
  public void agregarAlbum( String nombre, Artista.Album album ) {

  }


  /**
   * Elimina un album de un artista determinado.
   * @param        nombre
   * @param        Album
   */
  public void eliminarAlbum( String nombre, String album )
  {

  }


  /**
   * Muestra las canciones de determinado album(CD).
   * @param        Album Nombre del Album para mostrar las Canciones
   */
  public void mostrarTracksDeAlbum( String album )
  {

  }


  /**
   * Muestra la cancion mas larga de determinado album(CD).
   * @return       String
   * @param        Album Nombre del Album para mostrar la Cancion mas larga.
   */
  public String mostrarLongestTrack( String album ){
    return "";
  }


  /**
   * Chequea si el artista tiene al menos un tema de salsa.
   * @return       boolean
   * @param        nombre Nombre de un artista para verificar si tiene temas de
   * salsa.
   */
  public boolean tieneTemasDeSalsa( String nombre ){
    return false;
  }


  /**
   * Muestra los datos de un artista, incluyendo nombres de los albums(CD).
   * @param        nombre Nombre del artista para mostrar todos sus datos.
   */
  public void mostrarDatosArtista( String nombre ){

  }


}
