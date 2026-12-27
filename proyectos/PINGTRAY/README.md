# PINGTRAY

Versión final de la serie de herramientas de ping: se queda en la bandeja del sistema (`SystemTray`) con un icono que indica el estado del enlace (`ok_icon.png` / `ko_icon.png`). Usa el archivo de configuración `pingtray.conf`.

## Datos

- **Período:** febrero de 2009 a enero de 2010
- **Última modificación:** 2010-01-06 01:56
- **Tecnología:** Java SE 6 (`java.awt.SystemTray`), Swing, Swing Application Framework, proyecto de NetBeans
- **IDE:** NetBeans 6.0 y 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "PINGTRAY.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`).

Clase principal (`nbproject/project.properties`): `pingtray.PINGTRAYApp`.

## Notas

Los iconos `ok_icon.png` y `ko_icon.png` y el archivo `pingtray.conf` están en la raíz del proyecto, que era el directorio de trabajo al ejecutarlo desde NetBeans.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
