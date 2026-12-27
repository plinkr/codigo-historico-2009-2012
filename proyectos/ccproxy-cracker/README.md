# ccproxy-cracker

> Estudio de seguridad de mi época de estudiante, publicado por su valor histórico. Está obsoleto y no debe usarse contra sistemas ajenos sin autorización.

Decodificador de las claves que el servidor proxy CCProxy guardaba en su configuración.

## Datos

- **Período:** diciembre de 2009 a enero de 2010
- **Última modificación:** 2010-01-08 13:39
- **Tecnología:** Java SE (consola), proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "ccproxy-cracker.jar"
```

Clase principal (`nbproject/project.properties`): `ccproxycracker.CCProxyCracker`.

## Notas

En `dist/` hay también dos archivos de datos binarios de las pruebas (`datos_prueba.bin` y `xaa`).

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
