# Suunnittelumallit (Design Patterns) — TX00EY29-3013

Personal assignment solutions for the **Design Patterns** course at Metropolia
University of Applied Sciences (teacher: Vesa Ollikainen).

Course materials & assignment specs: https://github.com/vesavvo/design_patterns

## Assignments

| # | Pattern | Family | Folder | Run |
|---|---------|--------|--------|-----|
| 01 | Factory Method — RPG map generator | Creational | [Assignment01_FactoryMethod](Assignment01_FactoryMethod) | `javac *.java && java Game` |
| 02 | Abstract Factory — ASCII UI toolkit | Creational | [Assignment02_AbstractFactory](Assignment02_AbstractFactory) | `javac *.java && java Main` |
| 03 | Composite — Organization structure | Structural | [Assignment03_Composite](Assignment03_Composite) | `javac *.java && java Main` |
| 04 | Observer — Weather station simulator | Behavioral | [Assignment04_Observer](Assignment04_Observer) | `javac *.java && java Main` |
| 05 | Singleton — Logger system | Creational | [Assignment05_Singleton](Assignment05_Singleton) | `javac *.java && java Main` |
| 06 | Decorator — Customizable printer | Structural | [Assignment06_Decorator](Assignment06_Decorator) | `javac *.java && java Main` |
| 07 | State — Game character development | Behavioral | [Assignment07_State](Assignment07_State) | `javac *.java && java Main` |
| 08 | Template Method — Pig dice game on a framework | Behavioral | [Assignment08_TemplateMethod](Assignment08_TemplateMethod) | `javac *.java && java Main` |
| 09 | Strategy — Sorting algorithm benchmark | Behavioral | [Assignment09_Strategy](Assignment09_Strategy) | `javac *.java && java Main` |
| 10 | Chain of Responsibility — Customer feedback system | Behavioral | [Assignment10_ChainOfResponsibility](Assignment10_ChainOfResponsibility) | `javac *.java && java Main` |
| 11 | Memento — Improved history functionality (undo/redo + history window) | Behavioral | [Assignment11_Memento](Assignment11_Memento) | Maven — see its README |
| 12 | Proxy — Protected documents | Structural | [Assignment12_Proxy](Assignment12_Proxy) | `javac *.java && java Main` |
| 13 | Visitor — File system handling | Behavioral | [Assignment13_Visitor](Assignment13_Visitor) | `javac *.java && java Main` |
| 14 | Builder — Computer builder (+ interactive configurator) | Creational | [Assignment14_Builder](Assignment14_Builder) | `javac *.java && java Main` |
| 15 | Adapter — Calendar adapter | Structural | [Assignment15_Adapter](Assignment15_Adapter) | `javac *.java && java Main` |
| 16 | Bridge — Extending Refactoring Guru's devices & remotes (SmartTv + SmartRemote) | Structural | [Assignment16_Bridge](Assignment16_Bridge) | PDF report — see its README |
| 17 | Flyweight — RPG map rendered with shared tile graphics (JavaFX) | Structural | [Assignment17_Flyweight](Assignment17_Flyweight) | Maven — see its README |
| 18 | Prototype — Book recommendation system (deep cloning) | Creational | [Assignment18_Prototype](Assignment18_Prototype) | `javac *.java && java Main` |
| 19 | Mediator — Chat app with three client windows (JavaFX) | Behavioral | [Assignment19_Mediator](Assignment19_Mediator) | Maven — see its README |
| 20 | Iterator — Fibonacci sequence generator (computed sequence) | Behavioral | [Assignment20_Iterator](Assignment20_Iterator) | `javac *.java && java Main` |
| 21 | Facade — API facade (HTTP request, response and JSON parsing behind one method) | Structural | [Assignment21_Facade](Assignment21_Facade) | Maven — see its README |

Assignments 01–10, 12–15, 18 and 20 are self-contained Java solutions (plain `javac` / `java`, no
build tool), each with its own README describing the pattern and its roles.

**Assignment 11 is the exception.** It extends the teacher's JavaFX example
(`memento.guistate`), so it keeps that package and needs the JavaFX
dependencies. It is therefore a small self-contained **Maven** project rather
than a flat set of `.java` files. Open the folder in IntelliJ IDEA (detected as
a Maven project) and run `Main`, or see its README for the command line.

**Assignment 17 is also a Maven project**, because it renders the map with
JavaFX. Open its folder in IntelliJ IDEA and run `rpgmap.Main`, or see its README.

**Assignment 19 is a Maven project as well**, because the chat clients are
JavaFX windows. Open its folder in IntelliJ IDEA and run `chat.Main`, or see its README.

**Assignment 21 is also a Maven project**, because it uses the JSON.simple
library. Open its folder in IntelliJ IDEA and run `facade.Main`, or see its README.

**Assignment 16 is returned as a PDF report.** Its folder contains the report and
only the new classes; the original Refactoring Guru files it extends are licensed
CC BY-NC-ND 4.0 and are not committed (see its README).
