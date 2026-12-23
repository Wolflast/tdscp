```mermaid
classDiagram
direction TB

namespace Modelo {
    class Gasto {
        -long id
        -float cantidad
        -LocalDate fecha
        -String concepto
        -Categoria categoria
        -Persona pagador
        -Cuenta cuenta
        +editar(float, LocalDate, String, Categoria)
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
        +calcularSaldos(List~Gasto~) Map
    }

    class CuentaEquitativa {
    }

    class CuentaPorcentajes {
    }

    class FactoriaCuentas {
        +crearEquitativa(String, List~Persona~) Cuenta
        +crearPorcentual(String, Map~Persona,Float~) Cuenta
    }

    class TipoCuenta {
        <<enumeration>>
        EQUITATIVA
        PORCENTAJES
    }

    class Alerta {
        -String id
        -float limite
        -Categoria categoria
        -EstrategiaAlarma estrategia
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
        -boolean leida
        +marcarComoLeida()
    }

    class ServicioAlertas {
        +comprobar()
        +generarNotificacion(Alerta)
        +obtenerHistorial() List~Notificacion~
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
        -List~YearMonth~ meses
    }

    class FiltroComposite {
        -List~FiltroGastos~ filtros
        +addFiltro(FiltroGastos)
        +removeFiltro(FiltroGastos)
        +filtrar(List~Gasto~) List~Gasto~
    }
}

namespace Persistencia {
    class Repositorio {
        <<interface>>
    }

    class RepositorioGastos {
        <<interface>>
        +guardar(Gasto)
        +buscarTodos() List~Gasto~
        +buscarPorId(long) Gasto
        +eliminar(long)
    }

    class RepositorioCategorias {
        <<interface>>
        +guardar(Categoria)
        +buscarTodos() List~Categoria~
        +eliminar(Categoria)
    }

    class RepositorioCuentas {
        <<interface>>
        +guardar(Cuenta)
        +buscarTodos() List~Cuenta~
        +buscarPorId(long) Cuenta
        +eliminar(long)
    }

    class RepositorioAlertas {
        <<interface>>
        +guardar(Alerta)
        +buscarTodos() List~Alerta~
        +eliminar(String)
    }

    class RepositorioNotificaciones {
        <<interface>>
        +guardar(Notificacion)
        +buscarTodos() List~Notificacion~
        +actualizar(Notificacion)
    }

    class RepositorioPersonas {
        <<interface>>
        +guardar(Persona)
        +buscarTodos() List~Persona~
    }

    class RepositorioGastosJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class RepositorioCategoriasJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class RepositorioCuentasJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class RepositorioAlertasJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class RepositorioNotificacionesJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class RepositorioPersonasJSON {
        -ObjectMapper mapper
        -String ruta
    }

    class GestorPersistencia {
        -ObjectMapper mapper
        +guardarDatos()
        +cargarDatos()
    }
}

namespace Servicios {
    class ServicioGastos {
        -RepositorioGastos repositorio
        +registrarGasto(Gasto)
        +modificarGasto(Gasto)
        +eliminarGasto(long)
        +obtenerGastos() List~Gasto~
        +filtrarGastos(FiltroGastos) List~Gasto~
    }

    class ServicioCategorias {
        -RepositorioCategorias repositorio
        +crearCategoria(Categoria)
        +obtenerCategorias() List~Categoria~
    }

    class ServicioCuentas {
        -RepositorioCuentas repositorio
        -RepositorioGastos repositorioGastos
        +crearCuenta(Cuenta)
        +obtenerSaldos(long) Map
    }

    class ServicioImportacion {
        -List~ImportadorGastos~ importadores
        +importar(String) ResultadoImportacion
    }

    class ServicioVisualizacion {
        +obtenerGastosPorCategoria(List~Gasto~) Map
        +obtenerGastosPorFecha(List~Gasto~) Map
    }

    class ResultadoImportacion {
        -int gastosImportados
        -int gastosRechazados
        -List~String~ errores
    }
}

namespace Importacion {
    class ImportadorGastos {
        <<interface>>
        +puedeImportar(String) boolean
        +importar(String) List~Gasto~
    }

    class ImportadorCSV
    class ImportadorBancoEjemplo
    class ImportadorGenerico

    class LectorFichero {
        +leer(String) String
    }
}

namespace Presentacion {
    class AplicacionJavaFX {
        +start(Stage)
    }

    class ControladorPrincipal {
        -ServicioGastos servicioGastos
        -ServicioCategorias servicioCategorias
        +mostrarGastos()
        +mostrarGraficas()
    }

    class ControladorGastos {
        -ServicioGastos servicioGastos
        +registrarGasto()
        +modificarGasto()
        +eliminarGasto()
        +filtrarGastos()
    }

    class ControladorCategorias {
        -ServicioCategorias servicioCategorias
        +crearCategoria()
    }

    class ControladorAlertas {
        -ServicioAlertas servicioAlertas
        +crearAlerta()
        +mostrarNotificaciones()
    }

    class ControladorCuentas {
        -ServicioCuentas servicioCuentas
        +crearCuenta()
        +mostrarSaldos()
    }

    class ControladorImportacion {
        -ServicioImportacion servicioImportacion
        +seleccionarFichero()
        +importarGastos()
    }

    class VistaGastos
    class VistaGraficas
    class VistaCalendario
    class VistaAlertas
    class VistaCuentas
    class VistaImportacion

    class GraficaBarras
    class GraficaCircular
    class CalendarioGastos
}

namespace LineaComandos {
    class AplicacionCLI {
        -ServicioGastos servicioGastos
        +ejecutar(String[])
    }

    class ControladorCLI {
        -ServicioGastos servicioGastos
        +registrarGasto()
        +modificarGasto()
        +eliminarGasto()
    }
}

%% Relaciones del modelo

Gasto "*" --> "1" Categoria
Gasto "*" --> "0..1" Persona : pagador
Gasto "*" --> "0..1" Cuenta : cuenta

Cuenta <|-- CuentaEquitativa
Cuenta <|-- CuentaPorcentajes
Cuenta "*" --> "1..*" Persona : participantes
FactoriaCuentas ..> CuentaEquitativa : crea
FactoriaCuentas ..> CuentaPorcentajes : crea

Alerta "*" --> "1" EstrategiaAlarma
Alerta "*" --> "0..1" Categoria : categoria opcional
EstrategiaAlarma <|.. EstrategiaAlarmaSemanal
EstrategiaAlarma <|.. EstrategiaAlarmaMensual
EstrategiaAlarma ..> TipoAlerta
Notificacion "*" --> "1" Alerta
ServicioAlertas ..> Alerta
ServicioAlertas ..> Notificacion

FiltroGastos <|.. FiltroCategorias
FiltroGastos <|.. FiltroFechas
FiltroGastos <|.. FiltroMes
FiltroGastos <|.. FiltroComposite
FiltroComposite o-- "*" FiltroGastos
FiltroCategorias "*" --> "*" Categoria

%% Relaciones de persistencia

Repositorio <|-- RepositorioGastos
Repositorio <|-- RepositorioCategorias
Repositorio <|-- RepositorioCuentas
Repositorio <|-- RepositorioAlertas
Repositorio <|-- RepositorioNotificaciones
Repositorio <|-- RepositorioPersonas

RepositorioGastos <|.. RepositorioGastosJSON
RepositorioCategorias <|.. RepositorioCategoriasJSON
RepositorioCuentas <|.. RepositorioCuentasJSON
RepositorioAlertas <|.. RepositorioAlertasJSON
RepositorioNotificaciones <|.. RepositorioNotificacionesJSON
RepositorioPersonas <|.. RepositorioPersonasJSON

GestorPersistencia ..> Repositorio
GestorPersistencia ..> GestorPersistencia : Jackson

%% Relaciones de servicios

ServicioGastos --> RepositorioGastos
ServicioGastos --> FiltroGastos
ServicioCategorias --> RepositorioCategorias
ServicioCuentas --> RepositorioCuentas
ServicioCuentas --> RepositorioGastos
ServicioAlertas --> RepositorioAlertas
ServicioAlertas --> RepositorioNotificaciones
ServicioImportacion --> ImportadorGastos
ServicioImportacion ..> ResultadoImportacion
ServicioVisualizacion ..> Gasto

%% Relaciones de importación

ImportadorGastos <|.. ImportadorCSV
ImportadorGastos <|.. ImportadorBancoEjemplo
ImportadorGastos <|.. ImportadorGenerico
ImportadorCSV --> LectorFichero
ImportadorBancoEjemplo --> LectorFichero
ImportadorGenerico --> LectorFichero

%% Relaciones de presentación

AplicacionJavaFX --> ControladorPrincipal
ControladorPrincipal --> ControladorGastos
ControladorPrincipal --> ControladorCategorias
ControladorPrincipal --> ControladorAlertas
ControladorPrincipal --> ControladorCuentas
ControladorPrincipal --> ControladorImportacion

ControladorGastos --> ServicioGastos
ControladorCategorias --> ServicioCategorias
ControladorAlertas --> ServicioAlertas
ControladorCuentas --> ServicioCuentas
ControladorImportacion --> ServicioImportacion

ControladorGastos --> VistaGastos
ControladorPrincipal --> VistaGraficas
ControladorPrincipal --> VistaCalendario
ControladorAlertas --> VistaAlertas
ControladorCuentas --> VistaCuentas
ControladorImportacion --> VistaImportacion

VistaGraficas --> GraficaBarras
VistaGraficas --> GraficaCircular
VistaCalendario --> CalendarioGastos
ServicioVisualizacion ..> GraficaBarras
ServicioVisualizacion ..> GraficaCircular
ServicioVisualizacion ..> CalendarioGastos

%% Relaciones CLI
```
AplicacionCLI --> ControladorCLI
ControladorCLI --> ServicioGastos
