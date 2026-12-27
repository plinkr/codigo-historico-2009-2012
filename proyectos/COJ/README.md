# COJ

Soluciones en Java de problemas del Caribbean Online Judge (COJ). Cada problema está en su propio paquete con una clase `Main`, que es el formato que pedía el juez. Algunos problemas: Goldbach's Conjecture, Skew Binary, Kimbits, cifrado y descifrado de Vigenere, palíndromos, números pitagóricos y Binary to Roman.

El proyecto incluye también `lshwclient` (`src/lshwclient/lshwclient.java`), un cliente para el inventario de hardware basado en `lshw`.

## Datos

- **Período:** febrero a junio de 2012
- **Última modificación:** 2012-06-29 19:10
- **Tecnología:** Java SE (consola), proyecto de NetBeans
- **IDE:** NetBeans 6.8 (`javac.source=1.5`)
- **Autor:** Aliet Expósito García

## Cómo se ejecutaba

Según `dist/README.TXT` (el texto estándar que generaba NetBeans), se ejecutaba desde la carpeta `dist`:

```sh
cd dist
java -jar "COJ.jar"
```

El JAR tiene `asencoingtowers.Main` como clase principal. Las demás soluciones se ejecutaban indicando la clase y pasando la entrada por la entrada estándar, por ejemplo:

```sh
java -cp "COJ.jar" goldbachsconjecture.Main < entrada.txt
```

Clase principal (`nbproject/project.properties`): `asencoingtowers.Main`.

## Licencia

MIT. Ver el [LICENSE](../../LICENSE) y la nota sobre las cabeceras GPL-3 de NetBeans en el [README principal](../../README.md#licencia).
