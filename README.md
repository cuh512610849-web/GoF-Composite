# GoF Composite: Boss Rush

## Problema y caso de uso

Este proyecto es un juego de consola **Boss Rush** completamente jugable de principio a fin.
El jugador avanza contra tres jefes, cada uno con vida y defensa propias. Puede usar ataques
individuales, secuencias tácticas de ataque, pociones y una demostración recursiva del patrón.

El caso de uso temático es una jerarquía de acciones de combate:

- Una hoja representa una acción concreta: golpe de espada, hechizo arcano o defensa.
- Un compuesto representa una combinación o patrón que agrupa hojas y otros compuestos.
- El cliente ejecuta la misma operación `ejecutar(ContextoCombate)` sobre una hoja o sobre un compuesto.
- Las secuencias pueden agregar, quitar y recorrer elementos en tiempo de ejecución.

Así, el Boss Rush usa los patrones tanto durante el combate como en una prueba visible desde el menú.

## Patrón Composite aplicado

### Roles

- **Componente:** `composite.ElementoCombate`. Declara `ejecutar`, además de operaciones opcionales
  uniformes para agregar, quitar y consultar hijos.
- **Hojas:** `hojas.AtaqueEspada`, `hojas.AtaqueMagico` y `hojas.DefensaGuardia`. Implementan
  comportamientos individuales y no contienen hijos.
- **Compuesto:** `compuesto.SecuenciaTactica`. Mantiene una colección de `ElementoCombate`, permite
  agregar y quitar componentes y delega `ejecutar` a cada hijo de forma recursiva.
- **Cliente:** `juego.BossRush` y `ui.Principal`. Ejecutan Componentes sin distinguir entre hoja
  y contenedor.

La interfaz uniforme oculta las diferencias: el cliente llama `ejecutar` sin conocer el tipo concreto.
Las operaciones exclusivas de gestión, como `agregar` y `quitar`, se presentan como métodos opcionales
de la interfaz y lanzan una excepción en hojas si se usan indebidamente. También podrían implementarse
por separado en una interfaz opcional para que las hojas no expongan gestión de hijos; ambos enfoques
preservan la uniformidad de ejecución. Los nodos terminales realizan el comportamiento directo y los
contenedores realizan delegación y suma recursiva.

Los compuestos pueden contener otros compuestos, por lo que la operación puede recorrer estructuras
profundamente anidadas sin lógica especial en el cliente.

## Mecánica jugable

- Tres jefes: Guardián Oxido, Bruja de Ceniza y El Último Titán.
- Vida del cazador, vida del jefe, pociones y recuperación de energía.
- Ataque individual contra compuesto.
- Gestión dinámica: agregar y quitar hijos.
- Recorrido recursivo visible en consola.
- Victoria al derrotar a los tres jefes o derrota si el cazador queda sin vida.

## Estructura de carpetas

```text
src/main/java/
  composite/       Interfaz ElementoCombate, contexto y resultado
  hojas/           Ataques y defensa concretos
  compuesto/       SecuenciaTactica con administración y recorrido recursivo
  juego/           Cazador, Jefe y flujo Boss Rush
  ui/              Menú principal y prueba visible
src/test/java/
  compuesto/       Pruebas de hojas, compuestos, recursividad y gestión de hijos
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_composite.svg
    diagrama_secuencia_composite.svg
pom.xml
README.md
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Una terminal compatible con entrada estándar.

## Compilar y probar

Desde la raíz del proyecto en Windows PowerShell:

```powershell
mvn clean test
mvn clean package
```

## Ejecutar

```powershell
java -jar target\gof-composite-boss-rush-1.0.0.jar
```

Clase principal alternativa:

```powershell
java -cp target\gof-composite-boss-rush-1.0.0.jar ui.Principal
```

## Uso

En el menú principal:

1. Seleccione **Jugar Boss Rush** para iniciar los tres combates.
2. Seleccione **Ejecutar combinación individual** para demostrar una hoja.
3. Seleccione **Ejecutar combinación compuesta** para recorrer hojas y compuestos anidados.
4. Use **Gestionar combinación compuesta** para observar la adición y retirada de un hijo.
5. Use **Ver demostración recursiva** dentro del combate para aplicar hoja y compuesto al jefe.
6. También existe la opción independiente **Ejecutar prueba clara de Composite** en el menú principal.

El juego termina con victoria al derrotar a los tres jefes o con derrota si el cazador pierde toda su vida.
