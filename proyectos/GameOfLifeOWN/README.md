# GameOfLifeOWN

Mi propia implementación del Juego de la Vida de John Conway, dibujado con AWT.

## Datos

- **Período:** mayo de 2010 a marzo de 2011
- **Última modificación:** 2011-03-18 09:36
- **Tecnología:** Java SE, AWT, proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

No se recuperó la carpeta `dist/`. Era un proyecto Ant de NetBeans: al compilarlo (*Build*, o `ant jar` desde la raíz del proyecto), NetBeans generaba `dist/GameOfLifeOWN.jar` y un `dist/README.TXT` que indicaba ejecutarlo desde `dist` con:

```sh
cd dist
java -jar "GameOfLifeOWN.jar"
```

Clase principal (`nbproject/project.properties`): `gameoflife.GameOfLife`.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
