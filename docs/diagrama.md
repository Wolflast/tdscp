
# Diagrama de clases del dominio

```mermaid
classDiagram
    direction TB

    class Gasto {
        -long id
        -float cantidad
        -LocalDate fecha
        -String concepto
    }

    class Categoria {
        -String nombreCategoria
    }

    class Persona {
        -String nombre
    }

    class Cuenta {
        -long id
        -String nombreCuenta
        -List~Persona~ participantes
        -Map~Persona,Float~ porcentajes
        +getSaldoPersona(Persona, List~Gasto~) float
    }

    class TipoCuenta {
        <<enumeration>>
        EQUITATIVA
        PORCENTAJES
    }

    class Alerta {
        -String id
        -float limite
        -TipoAlerta tipo
        -Categoria categoria
        +superaLimite(List~Gasto~) boolean
    }

    class TipoAlerta {
        <<enumeration>>
        SEMANAL
        MENSUAL
    }

    class Notificacion {
        -long id
        -String mensaje
        -LocalDate fecha
        -boolean leida
    }

    class FiltroGastos {
        -List~Categoria~ categorias
        -List~YearMonth~ meses
        -LocalDate fechaInicio
        -LocalDate fechaFin
        +filtrar(List~Gasto~) List~Gasto~
    }

    class ServicioAlertas {
        +comprobar()
        +obtenerHistorial() List~Notificacion~
    }

    Gasto "*" --> "1" Categoria
    Gasto "*" --> "0..1" Persona : pagador
    Gasto "*" --> "0..1" Cuenta : cuenta

    Cuenta --> TipoCuenta
    Cuenta "1" --> "1..*" Persona : participantes

    Alerta --> TipoAlerta
    Alerta --> "0..1" Categoria : categoria opcional
    Notificacion "*" --> "1" Alerta
    ServicioAlertas --> Alerta
    ServicioAlertas --> Notificacion

    FiltroGastos "*" --> "*" Categoria
```
