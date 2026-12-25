# Historias de usuario

## Historia de usuario: Registrar gastos personales

**Como** usuario
**Quiero** registrar los gastos personales
**Para** poder llevar los gastos registrados asociando su cantidad, fecha y asociarlos a una categoría.

### Criterios de Validación

**Criterio de Validación del Gasto:**
- **Dado que** el usuario ha ingresado los datos del gasto
- **Cuando** la información esté incompleta o sea inválida
- **Entonces** el sistema debe mostrar el campo necesario a rellenar y/o el que sea inválido

**Criterio de Validación de la Memoria:**
- **Dado que** el usuario ha ingresado los datos del gasto
- **Cuando** la información sea válida
- **Entonces** el sistema debe guardar en memoria persistente los datos del gasto

---

## Historia de usuario: Editar gastos personales

**Como** usuario
**Quiero** editar los gastos personales
**Para** poder cambiar su cantidad, fecha o categoría.

### Criterios de Validación

**Criterio de Validación de la edición:**
- **Dado que** el usuario quiere editar los datos de un gasto
- **Cuando** la información editada sea inválida
- **Entonces** el sistema debe mostrar los campos en los que la información sea inválida

**Criterio de Validación de la memoria:**
- **Dado que** el usuario quiere editar los datos de un gasto
- **Cuando** la información editada sea válida
- **Entonces** el sistema debe modificar en la memoria persistente los datos cambiados

---

## Historia de usuario: Borrar gastos personales

**Como** usuario
**Quiero** borrar los gastos personales
**Para** poder quitar ciertos gastos personales.

### Criterios de Validación

**Criterio de Validación de la memoria:**
- **Dado que** el usuario quiere borrar un gasto
- **Cuando** el borrado sea exitoso y tenga permiso para ello
- **Entonces** el sistema debe borrar de la memoria persistente ese gasto

**Criterio de Validación de cancelación:**
- **Dado que** el usuario quiere borrar un gasto
- **Cuando** el usuario cancela la confirmación
- **Entonces** el sistema no debe borrar el gasto

---

## Historia de usuario: Disponer de categorías predefinidas

**Como** usuario
**Quiero** disponer de categorías predefinidas (como alimentación, transporte o entretenimiento)
**Para** poder registrar gastos sin tener que crear las categorías desde cero.

### Criterios de Validación

**Criterio de Validación de las categorías iniciales:**
- **Dado que** el usuario abre la aplicación por primera vez
- **Cuando** consulta las categorías disponibles
- **Entonces** el sistema debe mostrar las categorías predefinidas

**Criterio de Validación de Persistencia:**
- **Dado que** las categorías predefinidas ya están guardadas
- **Cuando** el usuario cierra y vuelve a abrir la aplicación
- **Entonces** el sistema debe mantener las categorías sin duplicarlas

---

## Historia de usuario: Crear categorías para los gastos

**Como** usuario
**Quiero** crear categorías para los gastos
**Para** agrupar los gastos de la manera que quiera.

### Criterios de Validación

**Criterio de Validación de la creación de grupo:**
- **Dado que** el usuario quiere crear un grupo
- **Cuando** la información sea inválida
- **Entonces** el sistema debe poner un aviso

**Criterio de Validación de la memoria:**
- **Dado que** el usuario quiere crear un grupo
- **Cuando** la información sea válida
- **Entonces** el sistema debe guardar esa categoría en memoria persistente

---

## Historia de usuario: Ver representaciones gráficas de mis gastos

**Como** usuario
**Quiero** visualizar gráficas que representen mis gastos
**Para** facilitar la comprensión y la visualización de mis gastos por categoría.

### Criterios de Validación

**Criterio de Validación de los datos:**
- **Dado que** el usuario quiere visualizar una gráfica
- **Cuando** haya gastos registrados
- **Entonces** mostrar la gráfica indicada con dichos gastos

**Criterio de Validación sin datos:**
- **Dado que** el usuario quiere visualizar una gráfica
- **Cuando** no haya gastos registrados con esos filtros
- **Entonces** mostrar un aviso de que no hay datos

**Criterio de Validación de Actualización:**
- **Dado que** el usuario quiere cambiar el filtro de una gráfica
- **Cuando** sea un filtro válido
- **Entonces** actualizar la gráfica o aviso dado ese filtro

---

## Historia de usuario: Filtrar gastos personales

**Como** usuario
**Quiero** filtrar los gastos personales
**Para** poder ver los gastos de una lista de meses, entre intervalos de fecha, por una lista de categorías o una combinación de estos.

### Criterios de Validación

**Criterio de Validación de filtrado:**
- **Dado que** el usuario quiere filtrar los datos
- **Cuando** los filtros sean válidos
- **Entonces** el sistema debe mostrar únicamente los datos que cumplan los criterios de dichos filtros

**Criterio de Validación de filtros combinados:**
- **Dado que** el usuario quiere filtrar los datos
- **Cuando** aplica varios filtros a la vez 
- **Entonces** el sistema debe mostrar únicamente los gastos que cumplan todos los filtros a la vez

**Criterio de Validación de filtros inválidos:**
- **Dado que** el usuario quiere filtrar los datos
- **Cuando** algún filtro sea inválido
- **Entonces** el sistema debe mostrar un aviso y mostrar dónde está el error

**Criterio de Validación sin resultados:**
- **Dado que** el usuario quiere filtrar los datos
- **Cuando** no haya datos que cumplan con los filtros
- **Entonces** el sistema debe mostrar un aviso de que no hay gastos con esos criterios

---

## Historia de usuario: Establecer alertas

**Como** usuario
**Quiero** poner alertas para los gastos de forma semanal o mensual y opcionalmente en una categoría.
**Para** facilitar el manejo del dinero y recibir notificaciones cuando me pase.

### Criterios de validación

**Criterio de validación de configuración:**
- **Dado que** el usuario configura una alerta
- **Cuando** haya un filtro o el límite de gasto inválido
- **Entonces** el sistema debe mostrar el campo que falla y mandar un aviso

**Criterio de validación del guardado:**
- **Dado que** el usuario configura una alerta
- **Cuando** todos los datos sean válidos
- **Entonces** el sistema debe guardar la alerta en memoria persistente

**Criterio de validación del disparo:**
- **Dada** una alerta configurada
- **Cuando** se supera el límite establecido
- **Entonces** el sistema debe mandar una notificación al usuario y almacenarla en el historial

---

## Historia de usuario: Modificar y borrar alertas

**Como** usuario
**Quiero** modificar o borrar las alertas configuradas
**Para** ajustar los límites a mis necesidades.

### Criterios de validación

**Criterio de validación de la modificación:**
- **Dado que** el usuario quiere modificar una alerta
- **Cuando** los nuevos datos sean inválidos
- **Entonces** el sistema debe mostrar el campo que falla y no modificar la alerta

**Criterio de validación del guardado:**
- **Dado que** el usuario quiere modificar una alerta
- **Cuando** los nuevos datos sean válidos
- **Entonces** el sistema debe modificar la alerta en memoria persistente

**Criterio de validación del borrado:**
- **Dado que** el usuario quiere borrar una alerta
- **Cuando** la alerta existe y el usuario confirma el borrado
- **Entonces** el sistema debe borrarla de la memoria persistente, dejar de evaluarla y mantener las notificaciones que ya generó

---

## Historia de usuario: Revisar historial de notificaciones

**Como** usuario
**Quiero** revisar las notificaciones pasadas
**Para** tener siempre conocimiento de las alertas pasadas.

### Criterios de validación

**Criterio de Validación del historial:**
- **Dado que** el usuario accede al historial de notificaciones
- **Cuando** haya notificaciones guardadas
- **Entonces** el sistema debe mostrar todas las notificaciones guardadas

**Criterio de Validación sin datos del historial:**
- **Dado que** el usuario accede al historial de notificaciones
- **Cuando** no haya notificaciones guardadas
- **Entonces** el sistema debe mandar un aviso de que el historial está vacío

**Criterio de Validación de Persistencia:**
- **Dado que** se han generado notificaciones
- **Cuando** el usuario cierra y abre la aplicación
- **Entonces** debe mantenerse el historial en memoria persistente

---

## Historia de usuario: Crear cuenta compartida

**Como** usuario
**Quiero** crear cuentas de gasto compartidas y definir el porcentaje de gasto asumido por cada persona
**Para** gestionar los pagos entre varios en una cuenta.

### Criterios de validación

**Criterio de validación de las personas:**
- **Dado que** el usuario crea una cuenta compartida
- **Cuando** la lista de personas está vacía o hay nombres repetidos
- **Entonces** el sistema debe mostrar un error

**Criterio de validación de los porcentajes:**
- **Dado que** el usuario define porcentajes personalizados
- **Cuando** la suma de los porcentajes no sea 100%
- **Entonces** el sistema debe mostrar un error

**Criterio de validación de inmutabilidad:**
- **Dada** una cuenta compartida ya creada
- **Cuando** el usuario intente cambiar la lista de personas
- **Entonces** el sistema debe mostrar un aviso e impedir la modificación

**Criterio de validación de saldos:**
- **Dada** una cuenta compartida con un gasto introducido a nombre de una persona
- **Cuando** se registra el pago
- **Entonces** el sistema debe actualizar los saldos pendientes de cada persona según la distribución

---

## Historia de usuario: Importar desde fuentes externas

**Como** usuario
**Quiero** importar datos de gasto de fuentes externas
**Para** incorporar datos externos a los gastos en la aplicación.

### Criterios de validación

**Criterio de validación del archivo externo:**
- **Dado que** el usuario importa un archivo externo
- **Cuando** el archivo no existe, no sea legible, no soporte el formato o contenga líneas inválidas
- **Entonces** el sistema debe avisar del problema correspondiente

**Criterio de validación de la importación:**
- **Dado que** el usuario importa un archivo externo
- **Cuando** se procesa correctamente
- **Entonces** el sistema debe incorporar los gastos a la memoria persistente

---

## Historia de usuario: Uso de terminal

**Como** usuario
**Quiero** poder usar la aplicación desde la terminal
**Para** gestionar los gastos.

### Criterios de validación

**Criterio de validación del registro:**
- **Dado que** el usuario ejecuta el comando de registro en terminal
- **Cuando** algún dato sea inválido
- **Entonces** el sistema debe mostrar el error indicando el campo a corregir

**Criterio de validación de modificación y borrado:**
- **Dado que** el usuario ejecuta un comando de modificación o borrado en terminal
- **Cuando** el gasto indicado no existe o los nuevos datos sean inválidos
- **Entonces** el sistema debe mostrar el error correspondiente

**Criterio de validación de la memoria:**
- **Dado que** el usuario ejecuta un comando en terminal
- **Cuando** la operación finaliza con éxito
- **Entonces** el sistema debe reflejar los cambios en la memoria persistente

---

## Historia de usuario: Modificar y borrar gastos desde la terminal

**Como** usuario
**Quiero** modificar y borrar gastos desde la terminal
**Para** gestionar los gastos sin usar la interfaz gráfica.

### Criterios de validación

**Criterio de validación de modificación y borrado:**
- **Dado que** el usuario ejecuta un comando de modificación o borrado en terminal
- **Cuando** el gasto indicado no existe o los nuevos datos sean inválidos
- **Entonces** el sistema debe mostrar el error correspondiente
  
**Criterio de validación de la memoria:**
- **Dado que** el usuario ejecuta un comando de modificación o borrado en terminal
- **Cuando** la operación finaliza con éxito
- **Entonces** el sistema debe reflejar los cambios en la memoria persistente


#Diagramas de Clase

Para diseñar las clases se utilizarán los siguientes patrones:

- Patrón estrategia en las alertas.
- Patrón Adaptador junto con el método factoría para el importador de datos.
- Patrón Singleton en las clases de los repositorios, ya que será necesarios llamarlos desde sus controladores correspondientes. (RepositorioCuenta, RepositorioNotificaciones, RepositorioGasto, RepositorioCategoría)

Para los filtros no será necesario un patrón repositorio ya que de cara al usuario se podrán poner filtros acumulables, eso me da la idea de hacerlo con el patrón composite (intersección de filtros).

- Método Factoría para las cuentas. Como necesitamos crear varios tipos de cuenta, pues que, "factoriaCuentas" por ejemplo, cree las clases hijas de Cuenta directamente y dentro variamos métodos.
