# JSendSMS

Interfaz gráfica Swing para enviar mensajes SMS a través de un módem o teléfono GSM conectado al equipo. Por debajo invoca `gsmsendsms`, de gsmlib.

## Datos

- **Período:** julio a noviembre de 2012
- **Última modificación:** 2012-11-14 10:54
- **Tecnología:** Java SE 6, Swing, Swing Application Framework, gsmlib (`gsmsendsms`), proyecto de NetBeans
- **IDE:** NetBeans 6.8 (`javac.source=1.6`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "JSendSMS.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: Swing Application Framework (`appframework-1.0.3.jar`, `swing-worker-1.1.jar`).

Clase principal (`nbproject/project.properties`): `jsendsms.JSendSMSApp`.

## Notas

Requiere `gsmsendsms` (paquete gsm-utils / gsmlib) y un dispositivo GSM. `JSendSMS.sh` es un script de prueba que sólo imprime los parámetros que recibe (dispositivo, velocidad, petición, número y mensaje).

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
