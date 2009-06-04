/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package radioss;

/**
 *
 * @author under
 */
public class Artista {
  //
  // Fields
  //

  /**
   * Nombre del artista.
   */
  private String nombre;
  /**
   * Nacionalidad, o cubano u otra nacionalidad.
   */
  private String nacionalidad;
  /**
   * El codigo q identifica el artista.
   */
  private int codigoId;
  /**
   * El tipo de agrupacion q es, solista, duo o grupo.
   */
  private TipoAgrupacion tipoAgrupacion;
  /**
   * La cantidad de albums q posee.
   */
  private int cantidadAlbums;
  /**
   * El arreglo de los albums q tiene este artista.
   */
  private Album[] arregloAlbums;

  //
  // Constructors
  //
  public Artista () { };

  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of nombre
   * Nombre del artista.
   * @param newVar the new value of nombre
   */
  private void setNombre ( String newVar ) {
    nombre = newVar;
  }

  /**
   * Get the value of nombre
   * Nombre del artista.
   * @return the value of nombre
   */
  private String getNombre ( ) {
    return nombre;
  }

  /**
   * Set the value of nacionalidad
   * Nacionalidad, o cubano u otra nacionalidad.
   * @param newVar the new value of nacionalidad
   */
  private void setNacionalidad ( String newVar ) {
    nacionalidad = newVar;
  }

  /**
   * Get the value of nacionalidad
   * Nacionalidad, o cubano u otra nacionalidad.
   * @return the value of nacionalidad
   */
  private String getNacionalidad ( ) {
    return nacionalidad;
  }

  /**
   * Set the value of codigoId
   * El codigo q identifica el artista.
   * @param newVar the new value of codigoId
   */
  private void setCodigoId ( int newVar ) {
    codigoId = newVar;
  }

  /**
   * Get the value of codigoId
   * El codigo q identifica el artista.
   * @return the value of codigoId
   */
  private int getCodigoId ( ) {
    return codigoId;
  }

  /**
   * Set the value of tipoAgrupacion
   * El tipo de agrupacion q es, solista, duo o grupo.
   * @param newVar the new value of tipoAgrupacion
   */
  private void setTipoAgrupacion ( TipoAgrupacion newVar ) {
    tipoAgrupacion = newVar;
  }

  /**
   * Get the value of tipoAgrupacion
   * El tipo de agrupacion q es, solista, duo o grupo.
   * @return the value of tipoAgrupacion
   */
  private TipoAgrupacion getTipoAgrupacion ( ) {
    return tipoAgrupacion;
  }

  /**
   * Set the value of cantidadAlbums
   * La cantidad de albums q posee.
   * @param newVar the new value of cantidadAlbums
   */
  private void setCantidadAlbums ( int newVar ) {
    cantidadAlbums = newVar;
  }

  /**
   * Get the value of cantidadAlbums
   * La cantidad de albums q posee.
   * @return the value of cantidadAlbums
   */
  private int getCantidadAlbums ( ) {
    return cantidadAlbums;
  }

  /**
   * Set the value of arregloAlbums
   * El arreglo de los albums q tiene este artista.
   * @param newVar the new value of arregloAlbums
   */
  private void setArregloAlbums ( Album[] newVar ) {
    arregloAlbums = newVar;
  }

  /**
   * Get the value of arregloAlbums
   * El arreglo de los albums q tiene este artista.
   * @return the value of arregloAlbums
   */
  private Album[] getArregloAlbums ( ) {
    return arregloAlbums;
  }

  //
  // Other methods
  //

  /**
   * Agrega un album a la lista de albumes de este artista.
   * @param        Album
   */
  public void agregarAlbum( Album Album ){

  }


  /**
   * Elimina un album de este artista.
   * @param        Album
   */
  public void eliminarAlbum( String Album ) {

  }


  /**
   * Devuelve verdadero si el artista tiene al menos una cancion de Salsa.
   * @return       boolean
   */
  public boolean tieneTemasDeSalsa(  )  {
return false;
  }

    public class Album {
   //
  // Fields
  //

  /**
   * El anno del album.
   */
  private int anno;
  /**
   * El titulo del album.
   */
  private String tituloCD;
  /**
   * La cantidad de canciones q tiene.
   */
  private int cantidadCanciones;
  /**
   * El arreglo de canciones q contiene el Album.
   */
  private Cancion[] arregloCanciones;

  //
  // Constructors
  //
  public Album () { };

  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of anno
   * El anno del album.
   * @param newVar the new value of anno
   */
  private void setAnno ( int newVar ) {
    anno = newVar;
  }

  /**
   * Get the value of anno
   * El anno del album.
   * @return the value of anno
   */
  private int getAnno ( ) {
    return anno;
  }

  /**
   * Set the value of tituloCD
   * El titulo del album.
   * @param newVar the new value of tituloCD
   */
  private void setTituloCD ( String newVar ) {
    tituloCD = newVar;
  }

  /**
   * Get the value of tituloCD
   * El titulo del album.
   * @return the value of tituloCD
   */
  private String getTituloCD ( ) {
    return tituloCD;
  }

  /**
   * Set the value of cantidadCanciones
   * La cantidad de canciones q tiene.
   * @param newVar the new value of cantidadCanciones
   */
  private void setCantidadCanciones ( int newVar ) {
    cantidadCanciones = newVar;
  }

  /**
   * Get the value of cantidadCanciones
   * La cantidad de canciones q tiene.
   * @return the value of cantidadCanciones
   */
  private int getCantidadCanciones ( ) {
    return cantidadCanciones;
  }

  /**
   * Set the value of arregloCanciones
   * El arreglo de canciones q contiene el Album.
   * @param newVar the new value of arregloCanciones
   */
  private void setArregloCanciones ( Cancion[] newVar ) {
    arregloCanciones = newVar;
  }

  /**
   * Get the value of arregloCanciones
   * El arreglo de canciones q contiene el Album.
   * @return the value of arregloCanciones
   */
  private Cancion[] getArregloCanciones ( ) {
    return arregloCanciones;
  }

  //
  // Other methods
  //

  /**
   * Muestra las canciones de determinado album(CD).
   */
  public void mostrarTracksDeAlbum(  ){

  }

  /**
   * Muestra la cancion mas larga de determinado album(CD).
   * @return       String
   */
  public String mostrarLongestTrack(  ){
return "";
  }


  /**
   * Devuelve el tiempo de duracion total del album(CD) en segundos.
   * @return       int
   */
  public int calcularTiempoTotal(  )  {
      int tiempoTotal = 0;
      return tiempoTotal;

  }

 /**
 * Class Cancion
 */
public class Cancion {

  //
  // Fields
  //

  /**
   * El nombre de la cancion.
   */
  private String tituloTrack;
  /**
   * La duracion de la cancion en segundos.
   */
  private int duracion;
  /**
   * El autor de la cancion. El nombre del artista.
   */
  private String autor;  /**

   * El genero de la cancion. Rock, Salsa, Merengue o Bachata.   */

  private GeneroTrack genero;
  /**
   * La posicion q ocupa dentro del album.
   */
  private int posicionEnAlbum;

  //
  // Constructors
  //
  public Cancion () { };

  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of tituloTrack
   * El nombre de la cancion.
   * @param newVar the new value of tituloTrack
   */
  private void setTituloTrack ( String newVar ) {
    tituloTrack = newVar;
  }

  /**
   * Get the value of tituloTrack
   * El nombre de la cancion.
   * @return the value of tituloTrack
   */
  private String getTituloTrack ( ) {
    return tituloTrack;
  }

  /**
   * Set the value of duracion
   * La duracion de la cancion en segundos.
   * @param newVar the new value of duracion
   */
  private void setDuracion ( int newVar ) {
    duracion = newVar;
  }

  /**
   * Get the value of duracion
   * La duracion de la cancion en segundos.
   * @return the value of duracion
   */
  private int getDuracion ( ) {
    return duracion;
  }

  /**
   * Set the value of autor
   * El autor de la cancion. El nombre del artista.
   * @param newVar the new value of autor
   */
  private void setAutor ( String newVar ) {
    autor = newVar;
  }

  /**
   * Get the value of autor
   * El autor de la cancion. El nombre del artista.
   * @return the value of autor
   */
  private String getAutor ( ) {
    return autor;
  }

  /**
   * Set the value of genero
   * El genero de la cancion. Rock, Salsa, Merengue o Bachata.
   * @param newVar the new value of genero
   */
  private void setGenero ( GeneroTrack newVar ) {
    genero = newVar;
  }

  /**
   * Get the value of genero
   * El genero de la cancion. Rock, Salsa, Merengue o Bachata.
   * @return the value of genero
   */
  private GeneroTrack getGenero ( ) {
    return genero;
  }

  /**
   * Set the value of posicionEnAlbum
   * La posicion q ocupa dentro del album.
   * @param newVar the new value of posicionEnAlbum
   */
  private void setPosicionEnAlbum ( int newVar ) {
    posicionEnAlbum = newVar;
  }

  /**
   * Get the value of posicionEnAlbum
   * La posicion q ocupa dentro del album.
   * @return the value of posicionEnAlbum
   */
  private int getPosicionEnAlbum ( ) {
    return posicionEnAlbum;
  }

  //
  // Other methods
  //

  /**
   * Calcula el nivel de aceptacion de la cancion.
   * @return       int
   */
  public int calcNivelAceptacion(  )  {
      int nivelDeAceptacion = 0;
      return nivelDeAceptacion;
  }


}

    }

}
