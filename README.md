# Código histórico 2009-2012

Archivo de algunos proyectos que escribí como estudiante entre 2009 y 2012 en la
Universidad de Sancti Spíritus (UNISS), Cuba. Son 25 proyectos,
casi todos en Java (NetBeans 6.0, 6.5 y 6.8), más uno en PHP y uno en C/C++.

Los archivos salieron de un disco duro de esa época que se rompió y que, años
después, pude reparar para recuperar su contenido.

Autor: **Aliet Expósito García**. En los fuentes de la época aparezco con otros
nombres: `under`, `UnDeR-PLINKer`, `undertaker`, `JIv` y `exposito`.

> En esa época no usaba control de versiones. Los commits se crearon en 2026; la fecha de autor de cada commit es aproximada y se tomó de las fechas de modificación de los archivos recuperados de un disco antiguo.

El código se conserva tal como estaba: no lo corregí, no lo reformateé ni lo
actualicé. Muchos proyectos dependen de bibliotecas de NetBeans de la época
(Swing Application Framework, Beans Binding, AbsoluteLayout), de rutas absolutas
de mi máquina de entonces (`/home/under/...`) o de herramientas externas, así que
no compilan "tal cual" con un JDK moderno. Cada proyecto tiene su propio
`README.md` con lo que hace, la tecnología y cómo se ejecutaba.

## Línea temporal

Ordenada por la fecha de la última modificación, que es la que lleva cada commit.

| # | Proyecto | Período | Última modificación | Descripción |
|---|----------|---------|---------------------|-------------|
| 1 | [Ping_standalone](proyectos/Ping_standalone) | feb 2009 | 2009-02-07 05:10 | Ping por consola que avisa cuando cae el enlace |
| 2 | [PingOld](proyectos/PingOld) | feb 2009 | 2009-02-08 23:25 | Interfaz Swing del ping |
| 3 | [JavaPing](proyectos/JavaPing) | feb 2009 | 2009-02-09 21:17 | Ping con Swing Application Framework |
| 4 | [RadioSS](proyectos/RadioSS) | jun 2009 | 2009-06-04 10:49 | Modelo de clases de una emisora (artistas, álbumes), incompleto |
| 5 | [JavaPingNativo](proyectos/JavaPingNativo) | sep 2009 | 2009-09-14 19:01 | Ping con `InetAddress.isReachable` |
| 6 | [phptest](proyectos/phptest) | may-nov 2009 | 2009-11-07 15:41 | Odontograma con PHP GD |
| 7 | [PINGTRAY](proyectos/PINGTRAY) | feb 2009-ene 2010 | 2010-01-06 01:56 | Ping en la bandeja del sistema, versión final de la serie |
| 8 | [ccproxy-cracker](proyectos/ccproxy-cracker) | dic 2009-ene 2010 | 2010-01-08 13:39 | Estudio de seguridad: decodificador de claves guardadas por CCProxy |
| 9 | [SingleExploitTest](proyectos/SingleExploitTest) | ene 2010 | 2010-01-11 13:08 | Estudio de seguridad sobre un servicio POP3 local |
| 10 | [CrackFreeBSDMD5](proyectos/CrackFreeBSDMD5) | ago 2009-ene 2010 | 2010-01-26 02:51 | Estudio: ataque de diccionario a hashes MD5-crypt (`$1$`) con JNI |
| 11 | [Pi_Generator](proyectos/Pi_Generator) | mar 2010 | 2010-03-13 01:18 | Dígitos de Pi con `BigDecimal` (fórmula de Machin) y frecuencia de dígitos |
| 12 | [MetodoSecante](proyectos/MetodoSecante) | mar 2010 | 2010-03-16 02:52 | Método numérico de la secante |
| 13 | [FastMD5Crack](proyectos/FastMD5Crack) | ago 2009-may 2010 | 2010-05-12 06:15 | Estudio: crackeador MD5 por diccionario (raw, vBulletin, e107, IPB) y md5sum |
| 14 | [defcivil](proyectos/defcivil) | abr 2009-jun 2010 | 2010-06-01 21:20 | Defensa Civil: reparto de núcleos familiares en puntos de evacuación |
| 15 | [SolGrafCli](proyectos/SolGrafCli) | jul 2010 | 2010-07-16 01:21 | Prueba de SQLite para SolGrafica |
| 16 | [7zCrack](proyectos/7zCrack) | mar 2010-mar 2011 | 2011-03-03 11:59 | Estudio: diccionario contra un 7z de prueba usando `7za` |
| 17 | [GameOfLifeOWN](proyectos/GameOfLifeOWN) | may 2010-mar 2011 | 2011-03-18 09:36 | Juego de la Vida de Conway en AWT |
| 18 | [ProyectilResistenciaAire](proyectos/ProyectilResistenciaAire) | may 2010-mar 2011 | 2011-03-25 23:37 | Laboratorio de Física: trayectoria con resistencia del aire |
| 19 | [SolGrafica](proyectos/SolGrafica) | jul 2010-jun 2011 | 2011-06-09 09:15 | Programación lineal por método gráfico, con SQLite |
| 20 | [Tetris](proyectos/Tetris) | jun-jul 2011 | 2011-07-12 15:00 | Tetris en Swing |
| 21 | [ProyectoBiblioteca](proyectos/ProyectoBiblioteca) | may-jul 2011 | 2011-07-12 16:11 | Proyecto final de Base de Datos: biblioteca con PostgreSQL |
| 22 | [RelojBinario](proyectos/RelojBinario) | ago 2011 | 2011-08-17 21:21 | Reloj binario en consola |
| 23 | [COJ-C++](proyectos/COJ-C++) | feb-mar 2012 | 2012-03-20 22:12 | Dos soluciones del Caribbean Online Judge en C/C++ |
| 24 | [COJ](proyectos/COJ) | feb-jun 2012 | 2012-06-29 19:10 | Soluciones Java del Caribbean Online Judge y `lshwclient` |
| 25 | [JSendSMS](proyectos/JSendSMS) | jul-nov 2012 | 2012-11-14 10:54 | Interfaz Swing para enviar SMS con `gsmsendsms` (gsmlib) |

## Licencia

Mi código se publica bajo la licencia **MIT** (ver [LICENSE](LICENSE)).

Muchos fuentes Java llevan una cabecera que menciona la GPL-3. Esa cabecera era la
plantilla por defecto que NetBeans insertaba en cada archivo nuevo, no una
licencia que yo eligiera. Para mi código rige la MIT.

Hay dos excepciones de terceros que conservan su licencia original:

| Archivo(s) | Origen | Licencia |
|------------|--------|----------|
| `proyectos/FastMD5Crack/src/fastmd5crack/MD5*.java` | Santeri Paavolainen y Timothy W. Macinta | LGPL 2.1 |
| `proyectos/phptest/index.php` | RoundCube Webmail 0.2.2 | GPL-2 |

## Proyectos de seguridad

`ccproxy-cracker`, `SingleExploitTest`, `CrackFreeBSDMD5`, `FastMD5Crack` y `7zCrack`
fueron estudios de seguridad que hice como estudiante. Los publico por su valor
histórico. Hoy están obsoletos y no deben usarse contra sistemas ajenos sin
autorización.

## Qué no se incluyó

Dejé fuera a propósito:

- **UNISSChess**: deriva de Chess Mantis (Universidad de Glasgow), que no tiene
  licencia.
- Proyectos de compañeros de estudio.
- Software de terceros que tenía en el disco: Mediocre, MagicCube4D, MiniCopier,
  fast-md5 y hash_cracker.

También se excluyen, vía `.gitignore`, los artefactos de compilación (`build/`),
las bases de datos SQLite, los volcados `hs_err_pid*.log`, las copias de respaldo
`*~` y los archivos de bloqueo `.LCK*`. Los JAR de `dist/` sí se conservan.
