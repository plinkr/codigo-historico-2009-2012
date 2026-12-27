# 7zCrack

> Estudio de seguridad de mi época de estudiante, publicado por su valor histórico. Está obsoleto y no debe usarse contra sistemas ajenos sin autorización.

Ataque de diccionario contra un archivo 7z cifrado de prueba. Lanza la herramienta `7za` (p7zip) con cada contraseña candidata.

## Datos

- **Período:** marzo de 2010 a marzo de 2011
- **Última modificación:** 2011-03-03 11:59
- **Tecnología:** Java SE (consola), p7zip (`7za`), proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "7zCrack.jar"
```

Clase principal (`nbproject/project.properties`): `zcrack.Main`.

## Notas

Requiere `7za` instalado. En `dist/` están los archivos de prueba (`testmepassword.7z`, `testmepassword_enc.7z`) y los diccionarios (`dic`, `dicfile.txt`). `src/zcrack/7zCrack.bin` es un ejecutable ELF de Linux i386.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
