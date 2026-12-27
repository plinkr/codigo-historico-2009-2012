# ProyectoBiblioteca

Proyecto final de la asignatura Base de Datos en la UNISS: sistema de gestión de una biblioteca. Maneja libros, libros infantiles, revistas y otros materiales, usuarios fijos y eventuales, préstamos y devoluciones, un archivo histórico y el inicio de sesión con contraseñas MD5.

## Datos

- **Período:** mayo a julio de 2011
- **Última modificación:** 2011-07-12 16:11
- **Tecnología:** Java SE, Swing, Swing Application Framework, PostgreSQL (JDBC), JTattoo (*look and feel*), proyecto de NetBeans
- **IDE:** NetBeans 6.8 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "ProyectoBiblioteca.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`), el driver JDBC de PostgreSQL y JTattoo.

Clase principal (`nbproject/project.properties`): `proyectobiblioteca.ProyectoBibliotecaApp`.

## Notas

Necesita un servidor PostgreSQL con la base de datos del proyecto. El esquema de la base de datos no se recuperó.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
