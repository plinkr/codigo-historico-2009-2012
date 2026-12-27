# SolGrafCli

Programa de consola para probar el acceso a SQLite antes de usarlo en [SolGrafica](../SolGrafica).

## Datos

- **Período:** julio de 2010
- **Última modificación:** 2010-07-16 01:21
- **Tecnología:** Java SE, JDBC, SQLite (`sqlitejdbc-v056`), proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "SolGrafCli.jar"
```

NetBeans copiaba a `dist/lib/` los JAR del classpath del proyecto y los añadía al `Class-Path` del manifiesto. Esa carpeta `lib/` no se recuperó, así que para ejecutar el JAR hay que conseguir esas bibliotecas: el driver JDBC de SQLite (`sqlitejdbc-v056.jar`).

Clase principal (`nbproject/project.properties`): `solgrafcli.Main`.

## Notas

El proyecto referencia el driver en una ruta de mi máquina de entonces (`../../Desktop/trabajo social/`) y abre la base de datos por ruta absoluta (`/home/under/Desktop/trabajo social/soluciongrafica.sqlite`). Ni el driver ni la base de datos están incluidos.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
