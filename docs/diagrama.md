# Diagrama de clases del dominio
 
Basado en el paquete `umu.tds.modelo` del repositorio (estado actual del código).
 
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
        -String DNI
        -String nombre
    }
 
    class Cuenta {
        <<abstract>>
        -long id
        -String nombreCuenta
        -Map~Persona,Float~ porcentajesDeParticipantes
        +getSaldoPersona(Persona, List~Gasto~) float
    }
    class CuentaEquitativa
    class CuentaPorcentajes
    class FactoriaCuentas {
        +crearEquitativa(String, List~Persona~) Cuenta$
        +crearPorcentual(String, Map~Persona,Float~) Cuenta$
    }
    class TipoCuenta {
        <<enumeration>>
        EQUITATIVA
        PORCENTAJES
    }
 
    class Alerta {
        -String id
        -float limite
        -Optional~Categoria~ categoria
        +superaLimite(List~Gasto~) boolean
        +construirMensaje() String
    }
    class EstrategiaAlarma {
        <<interface>>
        +superalimite(List~Gasto~, float) boolean
        +getTipo() TipoAlerta
    }
    class EstrategiaAlarmaSemanal
    class EstrategiaAlarmaMensual
    class TipoAlerta {
        <<enumeration>>
        SEMANAL
        MENSUAL
    }
    class Notificacion {
        -long id
        -String mensaje
        -LocalDate fecha
    }
    class ServicioAlertas {
        +comprobar()
    }
 
    class FiltroGastos {
        <<interface>>
        +filtrar(List~Gasto~) List~Gasto~
    }
    class FiltroCategorias {
        -List~Categoria~ categorias
    }
    class FiltroFechas {
        -LocalDate fechaInicio
        -LocalDate fechaFin
    }
    class FiltroMes {
        -int mes
        -int anno
    }
    class FiltroComposite {
        +addFiltro(FiltroGastos)
        +removeFiltro(FiltroGastos)
    }
 
    Gasto "*" --> "1" Categoria : categoria
    Gasto "*" --> "1" Persona : pagador
    Gasto "*" --> "0..1" Cuenta : cuenta
 
    Cuenta <|-- CuentaEquitativa
    Cuenta <|-- CuentaPorcentajes
    Cuenta "*" --> "1..*" Persona : participantes y porcentaje
    FactoriaCuentas ..> CuentaEquitativa : crea
    FactoriaCuentas ..> CuentaPorcentajes : crea
 
    Alerta "*" --> "1" EstrategiaAlarma : estrategia
    Alerta "*" --> "0..1" Categoria : limitada a
    EstrategiaAlarma <|.. EstrategiaAlarmaSemanal
    EstrategiaAlarma <|.. EstrategiaAlarmaMensual
    EstrategiaAlarma ..> TipoAlerta
    Notificacion "*" --> "1" Alerta : alerta
    ServicioAlertas ..> Alerta : comprueba
    ServicioAlertas ..> Notificacion : genera
 
    FiltroGastos <|.. FiltroCategorias
    FiltroGastos <|.. FiltroFechas
    FiltroGastos <|.. FiltroMes
    FiltroGastos <|.. FiltroComposite
    FiltroComposite "1" o-- "*" FiltroGastos : filtros
    FiltroCategorias "*" --> "*" Categoria
```
 
