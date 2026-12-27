# FastMD5Crack

> Estudio de seguridad de mi época de estudiante, publicado por su valor histórico. Está obsoleto y no debe usarse contra sistemas ajenos sin autorización.

Crackeador de hashes MD5 por diccionario con interfaz gráfica. Soporta MD5 simple y los esquemas salados de vBulletin, e107 e Invision Power Board (IPB). También calcula el md5sum de archivos.

## Datos

- **Período:** agosto de 2009 a mayo de 2010
- **Última modificación:** 2010-05-12 06:15
- **Tecnología:** Java SE 6, Swing, Swing Application Framework, Beans Binding, proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.6`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "FastMD5Crack.jar"
```

En este caso sí se conservó `dist/lib/`, con `appframework-1.0.3.jar`, `beansbinding-1.2.1.jar` y `swing-worker-1.1.jar`, que el manifiesto del JAR referencia en su `Class-Path`.

Clase principal (`nbproject/project.properties`): `fastmd5crack.FastMD5CrackApp`.

## Licencia

Los archivos `src/fastmd5crack/MD5.java`, `MD5State.java` y `MD5InputStream.java` **no son míos**: son la implementación Fast MD5 de Santeri Paavolainen y Timothy W. Macinta y conservan su licencia **LGPL 2.1**. El resto del proyecto está bajo la licencia MIT del repositorio.
