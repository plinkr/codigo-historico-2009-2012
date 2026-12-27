# Pi_Generator

Calcula dígitos de Pi con `BigDecimal` usando la fórmula de Machin y cuenta la frecuencia de cada dígito.

## Datos

- **Período:** marzo de 2010
- **Última modificación:** 2010-03-13 01:18
- **Tecnología:** Java SE (consola, `java.math.BigDecimal`), proyecto de NetBeans
- **IDE:** NetBeans 6.5 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

No se recuperó la carpeta `dist/`. Era un proyecto Ant de NetBeans: al compilarlo (*Build*, o `ant jar` desde la raíz del proyecto), NetBeans generaba `dist/Pi_Generator.jar` y un `dist/README.TXT` que indicaba ejecutarlo desde `dist` con:

```sh
cd dist
java -jar "Pi_Generator.jar"
```

Clase principal (`nbproject/project.properties`): `el_internado.Main`.

## Notas

`nbproject/project.properties` declara `main.class=el_internado.Main`, pero el código está en el paquete `pi_generator`. Para ejecutarlo desde NetBeans habría que corregir la clase principal (`pi_generator.Main`).

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
