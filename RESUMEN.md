# Resumen - Patrones de Diseño (Objetos II)

---

## Java: Conceptos Base

### Modificadores de acceso
| Modificador | Accesible desde |
|---|---|
| `private` | Solo la clase |
| `protected` | La clase y sus subclases |
| `public` | Cualquier lado |

- Atributos: siempre `private` (encapsulamiento). Solo accesibles via getters.
- `public` en atributos rompe encapsulamiento.

### `static` vs instancia
- **Método/atributo de instancia**: pertenece al objeto. Cada objeto tiene su propio estado. Necesita `this`.
- **Método/atributo `static`**: pertenece a la clase, compartido por todos. No depende de ningún objeto.

```java
receta.getNombre();   // instancia — esta receta específica
Math.sqrt(4);         // static — no necesitás objeto Math
```

Regla: si necesita datos del objeto (`this.nombre`) → instancia. Si no depende de ningún objeto → `static`.

### Interfaces
- Todos los métodos son `public abstract` por defecto. No hace falta escribirlo.
- No usar `static` en métodos de interfaz para comportamiento polimórfico.
- La interfaz define **qué métodos** deben existir, no qué atributos tiene la clase.
- La clase decide cómo implementarlos (atributo, cálculo, delegación).

### `implements` vs `extends`
- `implements` → clase implementa interfaz
- `extends` → clase hereda de clase / interfaz extiende interfaz

### Regla clave
> **Programá contra la interfaz, no la implementación.**

```java
List<IReceta> recetas;   // correcto — acepta Receta y decoradores
List<Receta> recetas;    // mal — no acepta decoradores
```

---

## Patrón Decorator

**Cuándo usarlo:** cuando no se puede/debe modificar el objeto base pero hay que agregarle comportamiento.

En este ejercicio: "No se permite modificar las recetas base cada vez que el nutricionista decide agregarle alguno."

### Estructura
```
IReceta (interfaz)
├── Receta (implementación base)
└── RecetaDecorator (clase abstracta, implementa IReceta, envuelve IReceta)
    ├── SemillasDeChia
    ├── RodajasDePalta
    └── FrutosSecos
```

### Cómo funciona
- `RecetaDecorator` recibe una `IReceta` en el constructor y delega todos los getters a ella.
- Solo sobreescribe lo que cambia (valor nutricional).
- Las hijas concretas solo definen su propio aporte.

```java
public abstract class RecetaDecorator implements IReceta {
    private IReceta receta;

    public RecetaDecorator(IReceta receta) {
        this.receta = receta;
    }

    @Override public String getNombre() { return receta.getNombre(); }
    @Override public String getAutor() { return receta.getAutor(); }
    @Override public Boolean esTradicional() { return receta.esTradicional(); }

    @Override
    public Integer getValorNutricionalBase() {
        return receta.getValorNutricionalBase() + valorAdicional();
    }

    protected abstract Integer valorAdicional();
}
```

### Apilar decoradores
```java
IReceta receta = new Receta("Ensalada", "Chef", 300, 5);
receta = new SemillasDeChia(receta);   // +490
receta = new FrutosSecos(receta);      // +594
// valor total: 1384
```

---

## Patrón Template Method

**Cuándo usarlo:** cuando varias subclases hacen lo mismo pero difieren en un paso específico.

En el decorator: `getValorNutricionalBase()` siempre suma, pero cada hija suma distinto número.

```java
// Padre: lógica común
@Override
public Integer getValorNutricionalBase() {
    return receta.getValorNutricionalBase() + valorAdicional(); // llama al abstracto
}

// Abstracto: cada hija define su parte
protected abstract Integer valorAdicional();
```

Regla:
- Si todas las hijas hacen **lo mismo** → implementalo en el padre.
- Si cada hija hace **algo distinto** → dejalo abstracto.

> No aplica si las hijas necesitan lógica completamente distinta (multiplicar, acceder a otros atributos). Ahí conviene dejar el método directamente abstracto.

---

## Patrón Strategy

**Cuándo usarlo:** cuando hay varios algoritmos intercambiables para una misma operación.

En este ejercicio: distintos criterios para saber si una receta le gusta a un cliente.

### Estructura
```
ICriterio (interfaz — Strategy)
├── ComeTutti
├── AltoValorNutricional
├── Premium
└── Tradicional
```

```java
public interface ICriterio {
    Boolean leGusta(IReceta receta);
}
```

- `ICriterio` **no** implementa `IReceta` — son responsabilidades distintas.
- El cliente tiene un `ICriterio` y puede cambiarlo cuando quiera.
- El cliente delega la decisión al criterio: `criterio.leGusta(receta)`.

---

## Patrón Singleton

**Cuándo usarlo:** cuando debe existir una sola instancia en todo el sistema.

En este ejercicio: el Nutricionista es único.

### Estructura
```java
public class Nutricionista {
    private static Nutricionista instance = new Nutricionista();

    private Nutricionista() {}  // constructor private — nadie puede crear otra instancia

    public static Nutricionista getInstance() {
        return instance;
    }
}
```

Reglas:
- Constructor `private` obligatorio.
- `getInstance()` debe ser `static` — es el punto de entrada, no podés tener objeto para llamarlo.
- Buen candidato: clase sin estado propio o con estado global único.

---

## Relación entre patrones en este ejercicio

```
Nutricionista (Singleton)
    └── visita Cliente
           ├── busca primera IReceta que cumpla ICriterio (Strategy)
           ├── si no hay → crea Receta de emergencia
           ├── decora la receta con ingredientes (Decorator)
           └── entrega receta al Cliente
```
