# Flujo agéntico de desarrollo

## Objetivo

Analizar el repositorio existente, integrar el patrón GoF Composite dentro de un Boss Rush jugable
de principio a fin y entregar documentación, pruebas y diagramas UML.

## Entradas

- Solicitud de integración de Composite en español.
- Proyecto Java Maven existente con `README.md`, `pom.xml` y `.gitignore`.
- JDK 17, Apache Maven y acceso a terminal PowerShell.
- Criterios de entrega: código modular, pruebas, documentación, SVG UML y repositorio nuevo.

## Pasos seguidos

1. Se inspeccionó el repositorio y se confirmó que no existía código fuente bajo `src`.
2. Se creó una jerarquía temática donde `ElementoCombate` es el Componente uniforme.
3. Se implementaron hojas concretas y `SecuenciaTactica` como Compuesto recursivo.
4. Se creó la mecánica completa Boss Rush con tres jefes, vida, pociones y victoria o derrota.
5. Se añadió una demostración interactiva y una prueba ejecutable del patrón.
6. Se incorporaron pruebas JUnit para ejecución uniforme, recursividad y gestión de hijos.
7. Se redactó el README y se crearon los dos diagramas SVG solicitados.
8. Se compila y ejecuta el proyecto para validar los criterios finales.

## Agentes o herramientas utilizadas

- **GitHub Copilot / Copilot SDK en VS Code:** análisis del repositorio, diseño, generación y edición
  del código Java, pruebas, README y documentación.
- **Herramientas de terminal PowerShell:** inspección de archivos, compilación, pruebas y ejecución.
- **Apache Maven:** gestión del proyecto Java, compilación y pruebas JUnit.
- **Git y GitHub:** inicialización y publicación previstas del repositorio nuevo llamado
  `GoF Composite`.

## Archivos creados o modificados

### Modificados

- `pom.xml`: nombre del artefacto y configuración ejecutable.
- `README.md`: documentación completa del problema, patrón, estructura y ejecución.

### Creados

- `src/main/java/composite/ElementoCombate.java`
- `src/main/java/composite/ContextoCombate.java`
- `src/main/java/composite/ResultadoAtaque.java`
- `src/main/java/hojas/AtaqueEspada.java`
- `src/main/java/hojas/AtaqueMagico.java`
- `src/main/java/hojas/DefensaGuardia.java`
- `src/main/java/compuesto/SecuenciaTactica.java`
- `src/main/java/juego/Cazador.java`
- `src/main/java/juego/Jefe.java`
- `src/main/java/juego/BossRush.java`
- `src/main/java/ui/Principal.java`
- `src/test/java/compuesto/SecuenciaTacticaPrueba.java`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases_composite.svg`
- `docs/uml/diagrama_secuencia_composite.svg`

## Validación humana realizada

La validación humana consiste en comprobar visualmente y funcionalmente:

- Que el cliente pueda iniciar el Boss Rush desde el menú.
- Que pueda derrotar a los tres jefes o recibir una derrota controlada.
- Que una hoja y un compuesto respondan a la misma operación.
- Que un compuesto recorra hojas y compuestos internos.
- Que agregar y quitar hijos cambie la estructura mostrada.
- Que `mvn clean test` complete las pruebas sin fallos.
- Que `mvn clean package` genere el JAR ejecutable.
- Que la ejecución del JAR muestre el menú y se pueda terminar desde el menú.
- Que ambos diagramas SVG sean legibles y estén ubicados únicamente dentro de `docs/uml/`.
