# JavaPing

Otra versión gráfica del ping, esta vez sobre la plantilla *Java Desktop Application* de NetBeans (Swing Application Framework), con ventana principal, cuadro *Acerca de* y una ventana de ayuda de uso (`Usage`).

## Datos

- **Período:** febrero de 2009
- **Última modificación:** 2009-02-09 21:17
- **Tecnología:** Java SE, Swing, Swing Application Framework (JSR 296), proyecto de NetBeans
- **IDE:** NetBeans 6.0 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "JavaPing.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`).

Clase principal (`nbproject/project.properties`): `javaping.JavaPingApp`.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
