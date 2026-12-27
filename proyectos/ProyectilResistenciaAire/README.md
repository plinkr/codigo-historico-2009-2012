# ProyectilResistenciaAire

Laboratorio de Física: simula y dibuja la trayectoria de un proyectil teniendo en cuenta la resistencia del aire. Los cálculos están en `Fisica.java`.

## Datos

- **Período:** mayo de 2010 a marzo de 2011
- **Última modificación:** 2011-03-25 23:37
- **Tecnología:** Java SE, Swing, Swing Application Framework, AbsoluteLayout, proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "ProyectilResistenciaAire.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`) y AbsoluteLayout de NetBeans.

Clase principal (`nbproject/project.properties`): `proyectilresistenciaaire.ProyectilResistenciaAireApp`.

## Notas

`src (copy)/` es una copia de respaldo del código fuente que hice entonces. Se conserva tal cual.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
