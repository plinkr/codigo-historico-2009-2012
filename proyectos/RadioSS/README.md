# RadioSS

Modelo de clases para la gestión de una emisora de radio: emisora, artistas, álbumes, géneros y tipos de agrupación. Quedó incompleto.

## Datos

- **Período:** junio de 2009
- **Última modificación:** 2009-06-04 10:49
- **Tecnología:** Java SE, proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

No se recuperó la carpeta `dist/`. Era un proyecto Ant de NetBeans: al compilarlo (*Build*, o `ant jar` desde la raíz del proyecto), NetBeans generaba `dist/RadioSS.jar` y un `dist/README.TXT` que indicaba ejecutarlo desde `dist` con:

```sh
cd dist
java -jar "RadioSS.jar"
```

Clase principal (`nbproject/project.properties`): `radioss.Main`.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
