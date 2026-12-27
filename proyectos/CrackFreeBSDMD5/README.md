# CrackFreeBSDMD5

> Estudio de seguridad de mi época de estudiante, publicado por su valor histórico. Está obsoleto y no debe usarse contra sistemas ajenos sin autorización.

Ataque de diccionario contra hashes MD5-crypt (formato `$1$`, el de FreeBSD y Linux). Tiene una implementación en Java y otra que llama a código nativo mediante JNI (`MD5CryptJNI`).

## Datos

- **Período:** agosto de 2009 a enero de 2010
- **Última modificación:** 2010-01-26 02:51
- **Tecnología:** Java SE, JNI, proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "CrackFreeBSDMD5.jar"
```

Clase principal (`nbproject/project.properties`): `crackfreebsdmd5.CrackFreeBSDMD5Main`.

## Notas

La biblioteca nativa que necesitaba la variante JNI no forma parte de lo que se recuperó.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
