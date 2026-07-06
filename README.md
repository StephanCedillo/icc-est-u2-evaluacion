## UNIVERSIDAD POLITECNICA SALESIANA 
## Stephan Axel Cedillo Mendoza
## Fecha = 06/07/2026

### Explicacion del codigo: 

#### - METODO A: 

Se empezo implementando un TreeSet ya que el enunciado dice que se debe ordenar automaticamente, entonces el unico que ordena segun parametros es el TreeSet, posteriormente se implemento una clase anonima para evitar objetos duplicados siguiendo la logica del codigo y su prioridad igual, despues se implento para ordenar mediante su prioridad, si su prioridad era igual se mando a comparar el Tecnico( Atributo ) posteriormente se añadio al Set, y gracias al metodo lamda se llego a cumplir los criterios y despues de mando a imprimir con un metodo aparte.

* ESTRUTURAS IMPLEMENTADAS: 
   Set<TicketSoporte> ticketSoportes 

#### - METODO B:

Se implemento una estructura tipo Map ya que el ejercicio requeria separar la lista mediante criterios de "Alta", "Baja", y "Media ". Esta clase map contiene un String( La clave segun su criterio), y un Set<String> que sirve para almacer el numero de ticket ordenado alfabeticamente.
Despues se recorrio la lista subdividiendo en Sets segun el criterio del problema.

Finalmente se mando a imprimir dependiendo de la clase de los criterios de alta a la mas baja y dentro se imprimio ascendentemente los numeros de ticket.

Escogi el HashMap ya que este como se imprimira obteniendo primero las claves, y nosotros impusimos el orden no se encuentra necesario una implementacion requerida por el momento.

* ESTRUTURAS IMPLEMENTADAS: 
    Map<String, Set<String>> mapaTickets
    Set<String> alta,media,baja ( Aca se escogio TreeSet para que se ordene segun los criterios del codigo)