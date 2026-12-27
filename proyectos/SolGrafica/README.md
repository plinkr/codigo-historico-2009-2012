# SolGrafica

Aplicación de la UNISS para enseñar programación lineal por el método gráfico. Incluye una explicación teórica, ejercicios resueltos y propuestos, autoexámenes con preguntas y respuestas, y gestión de usuarios con contraseñas cifradas con MD5.

## Datos

- **Período:** julio de 2010 a junio de 2011
- **Última modificación:** 2011-06-09 09:15
- **Tecnología:** Java SE, Swing, Swing Application Framework, SQLite (JDBC), proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "SolGrafica.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`) y el driver JDBC de SQLite.

Clase principal (`nbproject/project.properties`): `solgrafica.SolGraficaApp`.

## Notas

La aplicación abría la base de datos `lib/soluciongrafica.sqlite`, relativa al directorio de ejecución. Esa base de datos no se incluye (`*.sqlite` está en `.gitignore`).

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
