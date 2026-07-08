# Estado de Migracion - MiErpM

Fecha de corte: 2026-07-06

## Objetivo del proyecto

Migrar el ERP desde el stack anterior Next.js + Prisma hacia un backend Java con Spring Boot y una arquitectura modular preparada para Angular y ecommerce.

El proyecto actual esta en:

```text
C:\Users\GUSTAVO\Documents\MIGRACION\MiErpM
```

Nombre del proyecto:

```text
MiErpM
```

Package base:

```text
com.gustavo.backend
```

## Decisiones confirmadas

- La arquitectura sera por modulos bajo `com.gustavo.backend.modules`.
- Los endpoints usan prefijo `/api/v1`.
- `Customer` era demo y fue eliminado por completo.
- No se migran por ahora y se consideran fuera del alcance:
  - `Asistencia`
  - `SolicitudVacacion`
  - `Planilla`
- SUNAT queda pendiente porque es un modulo mas complejo.
- Ecommerce/web si se migrara porque alimentara la pagina web.
- Multi-tenant se dejara preparado, pero sin activarlo todavia.
- Dinero/montos se guardaran como enteros en centimos, no como `Double` ni `Float`.
- Se retiro Lombok para evitar friccion con distintos IDEs del equipo.
- Se mantiene MapStruct porque funciona por Maven en tiempo de compilacion.

## Dependencias relevantes

En `pom.xml`:

- Spring Boot 4.0.7
- Java 21
- Spring Data JPA
- Spring WebMVC
- PostgreSQL Driver
- Validation
- Spring Security Crypto
- MapStruct

No usar Lombok.

## Configuracion actual

Archivo:

```text
src/main/resources/application.properties
```

Aplicacion:

```properties
spring.application.name=MiErpM
```

Base de datos actual:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bd-MiErpM
```

Importante: por ahora esta activo:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Esto hace que Hibernate cree/actualice tablas al correr la app o tests.

## Estructura actual

```text
com.gustavo.backend
|
|-- MiErpMApplication.java
|-- config
|   |-- PasswordEncoderConfig.java
|
|-- common
|   |-- enums
|   |   |-- EstadoGeneral.java
|   |   |-- EstadoPago.java
|   |   |-- CondicionSerie.java
|   |
|   |-- money
|   |   |-- MoneyUtils.java
|   |
|   |-- tenant
|       |-- package-info.java
|
|-- exceptions
|   |-- ErrorDetails.java
|   |-- GlobalExceptionHandler.java
|   |-- ResourceNotFoundException.java
|
|-- modules
    |-- identity
        |-- usuario
        |-- roles
    |-- organization
        |-- sede
        |-- empleado
    |-- catalog
        |-- marca
        |-- categoria
        |-- producto
    |-- inventory
    |-- purchases
    |-- sales
        |-- destination
    |-- cash
    |-- documents
    |-- reservations
    |-- analytics
```

## Common

### Enums globales creados

Ubicacion:

```text
src/main/java/com/gustavo/backend/common/enums
```

Enums:

- `EstadoGeneral`: `ACTIVO`, `INACTIVO`, `BLOQUEADO`
- `EstadoPago`: `PENDIENTE`, `PARCIAL`, `PAGADO`, `ANULADO`, `ABONADO_PARCIAL`, `CANCELADO`
- `CondicionSerie`: `NUEVO`, `USADO`, `REFACCIONADO`, `REACONDICIONADO`, `OPEN_BOX`
- `TipoAlmacen`: `VENTA`, `VIRTUAL`, `REPARACION`, `DEVOLUCIONES`, `ACTIVOS`
- `EstadoRegistro`: `ACTIVO`, `INACTIVO`, `ANULADO`, `COMPLETADO`, `PENDIENTE`
- `MetodoPago`: `EFECTIVO`, `TARJETA`, `TRANSFERENCIA`, `YAPE_PLIN`, `CREDITO`, `PAGO_WEB`, `OTROS`
- `EstadoArqueo`: `ABIERTO`, `CERRADO`, `ANULADO`
- `SyncStatus`: `NOT_REQUIRED`, `PENDING`, `SYNCED`
- `EstadoOrdenCompra`: `PENDIENTE`, `VERIFICADO`, `DISCREPANCIA`, `ANULADO`
- `OperacionIngreso`: `COMPRA`, `PRESTAMO`
- `TipoMovimientoInventario`: `COMPRA`, `VENTA`, `TRANSFERENCIA`, `AJUSTE_INGRESO`, `AJUSTE_SALIDA`, `ENTRADA`, `SALIDA`, `PRESTAMO_ENTRADA`, `PRESTAMO_SALIDA`, `DEVOLUCION_PRESTAMO`, `INGRESO`, `EGRESO`, `RESERVA_SALIDA`, `RESERVA_ENTRADA`
- `TipoMovimientoCaja`: `INGRESO`, `EGRESO`
- `CondicionProducto`: `NUEVO`, `OPEN_BOX`, `REACONDICIONADO`, `GARANTIA`
- `EstadoMovimientoInventario`: `COMPLETADO`, `EN_TRANSITO`, `RECIBIDO`, `DISCREPANCIA`, `ANULADO`
- `EstadoUnidadProducto`: `DISPONIBLE`, `VENDIDO`, `EN_MANTENIMIENTO`, `DADO_DE_BAJA`, `OBSERVADO`, `EN_TRANSITO`, `PRESTADO_EXTERNO`, `SALIDA_POR_CAMBIO`, `RESERVADO`, `RESERVADO_WEB`, `EN_USO`, `DEVUELTO`
- `EstadoGeneralVenta`: `VIGENTE`, `PARCIAL_NCE`, `ANULADA_NCE`, `ANULADA`
- `TipoDocumentoVenta`: `LIBRE`, `BOLETA`, `FACTURA`, `NOTA_VENTA`, `NOTA_CREDITO`
- `EstadoReserva`: `PENDIENTE`, `COMPLETADA`, `CANCELADA`, `FACTURADA`

Nota sobre enums agregados:

- Se agregaron como tipos Java disponibles.
- Ya se refactorizo `Sede.tipoAlmacen` para usar `TipoAlmacen`.
- Ya se refactorizo inventario para usar:
  - `UnidadProducto.estado` -> `EstadoUnidadProducto`
  - `MovimientoInventario.tipo` -> `TipoMovimientoInventario`
  - `MovimientoInventario.estado` -> `EstadoMovimientoInventario`
- Aun no se refactorizaron todas las entidades que hoy guardan `String`; se hara por modulo para evitar cambios automaticos de esquema con `ddl-auto=update` y reducir riesgo.
- No se agregaron enums laborales/planilla/asistencia/vacaciones porque esos modulos fueron descartados.
- No se agregaron enums SUNAT porque SUNAT sigue fuera del alcance actual.
- No se agregaron enums de cupones, pedidos web, entregas web o prestamos porque esos modulos quedaron pausados/no migrados.

### MoneyUtils

Ubicacion:

```text
src/main/java/com/gustavo/backend/common/money/MoneyUtils.java
```

Sirve para convertir:

```text
BigDecimal decimal -> Long centimos
Long centimos -> BigDecimal decimal
Long centimos -> String decimal
```

Regla acordada:

```text
S/ 125.90 -> 12590
```

### Multi-tenant pendiente

Ubicacion:

```text
src/main/java/com/gustavo/backend/common/tenant/package-info.java
```

Contiene notas preparadas para implementar luego:

- `Business`
- `DatabaseConnection`
- `TenantContext`
- `business_id` en tablas transaccionales
- Resolver base operativa en login
- Guardar `businessId` en JWT
- Filtrar por `businessId`

No esta activo todavia.

## Modulo Usuario

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/identity/usuario
```

Capas:

```text
controller
dto
mapper
model
repository
service
```

Entidad:

```text
Usuario
```

Campos principales:

- `id`
- `username`
- `email`
- `passwordHash`
- `estado`
- `intentosFallidos`
- `requiereCambioPass`
- `ultimoAcceso`
- `empleadoId`
- `createdAt`
- `updatedAt`

DTOs:

- `UsuarioRequestDto`: creacion, password obligatorio.
- `UsuarioUpdateRequestDto`: actualizacion, password opcional.
- `UsuarioResponseDto`: respuesta sin exponer `passwordHash`.

Mapper:

- `UsuarioMapper` con MapStruct.

Endpoints:

```text
POST   /api/v1/usuarios
GET    /api/v1/usuarios
GET    /api/v1/usuarios/{id}
PUT    /api/v1/usuarios/{id}
PATCH  /api/v1/usuarios/{id}/estado?estado=ACTIVO
DELETE /api/v1/usuarios/{id}
```

Regla de password:

- Al crear, `password` es obligatorio.
- Al actualizar, si `password` viene vacio o null, se conserva el hash actual.
- Si viene informado, se valida longitud minima y se vuelve a codificar.

## Modulo Roles y Permisos RBAC

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/identity/roles
```

Entidades creadas:

- `Modulo`
- `Permiso`
- `Rol`
- `RolPermiso`
- `UsuarioRol`
- `UsuarioPermiso`
- `TipoOverride`

Regla RBAC acordada:

```text
permisos efectivos = permisos de rol + overrides ALLOW - overrides DENY
```

`UsuarioPermiso.tipo` puede ser:

```text
ALLOW
DENY
```

### Endpoints Roles

Controlador:

```text
RolController
```

Endpoints:

```text
GET    /api/v1/roles
GET    /api/v1/roles/{id}
POST   /api/v1/roles
PUT    /api/v1/roles/{id}
DELETE /api/v1/roles/{id}
GET    /api/v1/roles/modulos-permisos
POST   /api/v1/roles/usuarios/{usuarioId}/overrides
GET    /api/v1/roles/usuarios/{usuarioId}/permisos-efectivos?sedeId={sedeId}
```

Notas:

- Eliminar rol hace soft delete con `deletedAt`.
- No se permite eliminar roles de sistema.
- `isSuperAdmin=true` entrega todos los permisos activos.

### Endpoints Modulos

Controlador:

```text
ModuloController
```

Endpoints:

```text
GET  /api/v1/modulos
GET  /api/v1/modulos/{id}
POST /api/v1/modulos
PUT  /api/v1/modulos/{id}
```

### Endpoints Permisos

Controlador:

```text
PermisoController
```

Endpoints:

```text
GET    /api/v1/permisos
GET    /api/v1/permisos/{id}
POST   /api/v1/permisos
PUT    /api/v1/permisos/{id}
DELETE /api/v1/permisos/{id}
```

Notas:

- Eliminar permiso hace soft delete con `deletedAt`.
- No se permite eliminar permisos de sistema.

## Modulo Sedes

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/organization/sede
```

Capas:

```text
controller
dto
model
repository
service
```

Entidad:

```text
Sede
```

Campos principales:

- `id`
- `nombre`
- `direccion`
- `telefono`
- `estado`
- `tipoAlmacen`
- `esVendible`
- `publicadoWeb`
- `createdAt`
- `updatedAt`

DTOs:

- `SedeRequestDto`
- `SedeResponseDto`

Endpoints:

```text
GET   /api/v1/sedes
GET   /api/v1/sedes/{id}
POST  /api/v1/sedes
PUT   /api/v1/sedes/{id}
PATCH /api/v1/sedes/{id}/estado?estado=ACTIVO
```

Notas:

- `estado` usa `EstadoGeneral`: `ACTIVO`, `INACTIVO`, `BLOQUEADO`.
- `tipoAlmacen` usa por defecto `VENTA`.
- Los campos relacionados con SUNAT no se modelan en `Sede` porque SUNAT queda fuera del alcance actual.
- Las relaciones con inventario, compras, ventas y empleados se agregaran cuando esos modulos existan.

## Modulo Empleados

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/organization/empleado
```

Capas:

```text
controller
dto
model
repository
service
```

Entidad:

```text
Empleado
```

Campos principales:

- `id`
- `primerNombre`
- `segundoNombre`
- `apellidoPaterno`
- `apellidoMaterno`
- `nombreCompleto`
- `fotoUrl`
- `dni`
- `telefono`
- `direccion`
- `emailPersonal`
- `fechaNacimiento`
- `fechaIngreso`
- `fechaCese`
- `sede`
- `createdAt`
- `updatedAt`

DTOs:

- `EmpleadoRequestDto`
- `EmpleadoResponseDto`

Endpoints:

```text
GET   /api/v1/empleados
GET   /api/v1/empleados?sedeId={sedeId}
GET   /api/v1/empleados/{id}
POST  /api/v1/empleados
PUT   /api/v1/empleados/{id}
```

Notas:

- `dni` es unico.
- `nombreCompleto` se calcula desde nombres y apellidos.
- `sedeId` debe apuntar a una `Sede` existente.
- Puesto funcional ya no se modela en `Empleado`; se definira mediante roles y permisos.
- No se agregan relaciones a asistencia, vacaciones ni planilla porque esos modulos no se migran.

## Modulo Marcas

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/catalog/marca
```

Capas:

```text
controller
dto
model
repository
service
```

Entidad:

```text
Marca
```

Campos principales:

- `id`
- `nombre`
- `descripcion`
- `deletedAt`
- `createdAt`
- `updatedAt`
- `slug`
- `imagen`
- `publicadoWeb`

DTOs:

- `MarcaRequestDto`
- `MarcaResponseDto`

Endpoints:

```text
GET    /api/v1/marcas
GET    /api/v1/marcas?publicadoWeb=true
GET    /api/v1/marcas/{id}
POST   /api/v1/marcas
PUT    /api/v1/marcas/{id}
DELETE /api/v1/marcas/{id}
```

Notas:

- `nombre` es unico.
- `slug` es opcional y unico cuando se informa.
- `publicadoWeb` usa `true` por defecto.
- Eliminar marca hace soft delete con `deletedAt`.
- Este modulo alimentara tanto el ERP como la pagina web.

## Modulo Categorias

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/catalog/categoria
```

Capas:

```text
controller
dto
model
repository
service
```

Entidad:

```text
Categoria
```

Campos principales:

- `id`
- `nombre`
- `descripcion`
- `deletedAt`
- `createdAt`
- `updatedAt`
- `slug`
- `imagen`
- `icono`
- `bannerTitulo`
- `bannerDesc`
- `publicadoWeb`

DTOs:

- `CategoriaRequestDto`
- `CategoriaResponseDto`

Endpoints:

```text
GET    /api/v1/categorias
GET    /api/v1/categorias?publicadoWeb=true
GET    /api/v1/categorias/{id}
POST   /api/v1/categorias
PUT    /api/v1/categorias/{id}
DELETE /api/v1/categorias/{id}
```

Notas:

- `nombre` es unico.
- `slug` es opcional y unico cuando se informa.
- `publicadoWeb` usa `true` por defecto.
- Eliminar categoria hace soft delete con `deletedAt`.
- Este modulo alimentara tanto el ERP como la pagina web.

## Modulo Productos

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/catalog/producto
```

Capas:

```text
controller
dto
model
repository
service
```

Entidad:

```text
Producto
```

Campos principales:

- `id`
- `sku`
- `nombre`
- `descripcion`
- `precioCompra`
- `precioLista`
- `precioVenta`
- `precioMinimo`
- `categoria`
- `marca`
- `requiereSerie`
- `deletedAt`
- `createdAt`
- `updatedAt`
- `slug`
- `publicadoWeb`
- `caracteristicas`
- `especificaciones`
- `imagenes`
- `precioOferta`
- `stockBase`
- `calificacionPromedio`
- `conteoResenas`
- `tipoInventario`
- `tieneVariantes`
- `esDestacado`
- `infoGarantia`

DTOs:

- `ProductoRequestDto`
- `ProductoResponseDto`

Endpoints:

```text
GET    /api/v1/productos
GET    /api/v1/productos?publicadoWeb=true
GET    /api/v1/productos?categoriaId={categoriaId}
GET    /api/v1/productos?marcaId={marcaId}
GET    /api/v1/productos/{id}
POST   /api/v1/productos
PUT    /api/v1/productos/{id}
DELETE /api/v1/productos/{id}
```

Notas:

- `sku` es unico.
- `slug` es opcional y unico cuando se informa.
- `categoriaId` debe apuntar a una categoria activa.
- `marcaId` debe apuntar a una marca activa.
- Precios se guardan como `Long` en centimos: `299900 = 2999.00`.
- `ProductoResponseDto` devuelve tambien textos decimales para precios.
- `caracteristicas`, `especificaciones` e `imagenes` se guardan como texto JSON crudo por ahora.
- Eliminar producto hace soft delete con `deletedAt`.

## Modulo Inventario

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/inventory
```

Capas:

```text
controller
dto
model
repository
service
```

Entidades:

- `StockSede`
- `LoteInventario`
- `UnidadProducto`
- `MovimientoInventario`

Tablas:

- `stocksede`
- `loteinventario`
- `unidadproducto`
- `movimientoinventario`

Endpoints:

```text
GET    /api/v1/inventario/stock
GET    /api/v1/inventario/stock/{id}
POST   /api/v1/inventario/stock
PUT    /api/v1/inventario/stock/{id}
DELETE /api/v1/inventario/stock/{id}

GET    /api/v1/inventario/lotes
GET    /api/v1/inventario/lotes/{id}
POST   /api/v1/inventario/lotes
PUT    /api/v1/inventario/lotes/{id}
DELETE /api/v1/inventario/lotes/{id}

GET    /api/v1/inventario/unidades
GET    /api/v1/inventario/unidades/{id}
POST   /api/v1/inventario/unidades
PUT    /api/v1/inventario/unidades/{id}
DELETE /api/v1/inventario/unidades/{id}

GET    /api/v1/inventario/movimientos
GET    /api/v1/inventario/movimientos/{id}
POST   /api/v1/inventario/movimientos
PUT    /api/v1/inventario/movimientos/{id}
DELETE /api/v1/inventario/movimientos/{id}
```

Notas:

- `StockSede` tiene unicidad por `producto_id` + `sede_id`.
- `UnidadProducto.numeroSerie` es unico.
- `UnidadProducto.condicion` usa `CondicionSerie`.
- `LoteInventario.costoUnitario` se guarda como `Long` en centimos.
- La consulta de lotes disponibles permite PEPS con `soloDisponibles=true`.
- Las relaciones con compras, ventas, prestamos y variantes quedan como IDs simples hasta migrar esos modulos.
- Los movimientos registran trazabilidad, pero aun no actualizan stock automaticamente. Esa logica transaccional se conectara con compras, ventas y ajustes formales.

## Modulo Compras

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/purchases
```

Entidades:

- `SocioComercial`
- `OrdenCompra`
- `OrdenCompraDetalle`

Tablas:

- `sociocomercial`
- `ordencompra`
- `ordencompradetalle`

Endpoints proveedores:

```text
GET  /api/v1/proveedores
GET  /api/v1/proveedores/{id}
POST /api/v1/proveedores
PUT  /api/v1/proveedores/{id}
```

Endpoints compras:

```text
GET   /api/v1/compras
GET   /api/v1/compras/{id}
POST  /api/v1/compras
PATCH /api/v1/compras/{id}/estado?estado=RECIBIDO
```

Notas:

- `totalCosto` y `costoUnitario` se guardan como `Long` en centimos.
- Registrar compra es transaccional.
- Al registrar compra se crea `OrdenCompra`, `OrdenCompraDetalle`, `LoteInventario`, se actualiza `StockSede`, se registra `MovimientoInventario` y se crean `UnidadProducto` si el producto requiere serie.
- Las series enviadas en `seriesList` deben coincidir con `cantidadRecibida` cuando `Producto.requiereSerie=true`.
- No se implementa delete fisico de compras por seguridad contable/operativa.

## Modulo Ventas

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/sales
```

Entidades:

- `Cliente`
- `Venta`
- `VentaDetalle`
- `VentaLote`

Tablas:

- `cliente`
- `venta`
- `ventadetalle`
- `ventalote`

Endpoints clientes:

```text
GET    /api/v1/clientes
GET    /api/v1/clientes/{id}
POST   /api/v1/clientes
PUT    /api/v1/clientes/{id}
DELETE /api/v1/clientes/{id}
```

Endpoints ventas:

```text
GET   /api/v1/ventas
GET   /api/v1/ventas/{id}
POST  /api/v1/ventas
PATCH /api/v1/ventas/{id}/anular?motivo=Error operativo
```

Notas:

- `total`, `montoPagado`, `saldoPendiente`, `precioUnitario`, `subtotal`, `gravada` e `igv` se guardan como `Long` en centimos.
- Registrar venta es transaccional.
- Al registrar venta se crea `Venta`, `VentaDetalle`, se descuenta `StockSede`, se consumen `LoteInventario` por PEPS, se crea `VentaLote`, se actualizan series `UnidadProducto` a `VENDIDO` y se registra `MovimientoInventario`.
- Si el producto requiere serie, la cantidad de series enviadas debe coincidir con la cantidad vendida.
- Anular venta revierte stock, restaura cantidades de lotes, devuelve series a `DISPONIBLE`, registra movimiento de anulacion y marca la venta como `ANULADA`.
- Los campos/documentos SUNAT no se implementan en este modulo porque SUNAT queda pendiente por decision del proyecto.

## Modulo Caja

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/cash
```

Entidades:

- `ArqueoCaja`
- `ArqueoCajaMovimiento`

Tablas:

- `arqueocaja`
- `arqueocajamovimiento`

Endpoints:

```text
GET  /api/v1/arqueos
GET  /api/v1/arqueos/{id}
POST /api/v1/arqueos/abrir
POST /api/v1/arqueos/{id}/movimientos
POST /api/v1/arqueos/{id}/cerrar
```

Notas:

- `saldoInicial`, `totalEfectivo`, `totalTarjeta`, `totalTransferencia`, `totalYape`, `totalOtros`, `totalVentas` y `monto` se guardan como `Long` en centimos.
- La apertura crea un arqueo por sede, fecha actual y turno. Existe restriccion unica por `sede_id`, `fecha` y `turno`.
- Los movimientos manuales aceptan `INGRESO` y `EGRESO`; impactan el total del metodo de pago indicado.
- El cierre recalcula ventas vigentes del dia por sede, agrupa totales por metodo de pago y marca el arqueo como `CERRADO`.
- Los arqueos cerrados no aceptan nuevos movimientos.
- Este modulo no incluye aun conciliacion avanzada ni diferencias por denominacion; queda para una fase posterior si el negocio lo requiere.

## Modulo Documentos

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/documents
```

Entidad:

- `SerieDocumento`

Tabla:

- `seriedocumento`

Endpoints:

```text
GET    /api/v1/series
GET    /api/v1/series/{id}
POST   /api/v1/series
PUT    /api/v1/series/{id}
PATCH  /api/v1/series/{id}/estado?estado=ACTIVO
PATCH  /api/v1/series/{id}/siguiente
DELETE /api/v1/series/{id}
```

Notas:

- Este modulo administra series y correlativos internos del ERP.
- No implementa emision electronica, envio SUNAT, notas de credito ni archivos XML/CDR; eso sigue fuera del alcance actual.
- `DELETE` inactiva la serie con `EstadoGeneral.INACTIVO`.
- `PATCH /siguiente` incrementa `correlativoActual` y devuelve el siguiente estado de la serie.
- Hay restriccion unica por `tipo`, `serie` y `sede_id`.

## Modulo Destinos de Venta

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/sales/destination
```

Entidad:

- `DestinoVenta`

Tabla:

- `destinoventa`

Endpoints:

```text
GET    /api/v1/destinos-venta
GET    /api/v1/destinos-venta/{id}
POST   /api/v1/destinos-venta
PUT    /api/v1/destinos-venta/{id}
DELETE /api/v1/destinos-venta/{id}
```

Notas:

- `nombre` es unico.
- `DELETE` no borra fisicamente; marca `activo=false`.
- `Venta` ya conserva `destinoVentaId` como ID simple. La validacion estricta contra `DestinoVenta` se puede conectar luego si se quiere cerrar esa regla en el flujo transaccional.

## Modulo Reservas

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/reservations
```

Entidades:

- `Reserva`
- `ReservaDetalle`

Tablas:

- `reserva`
- `reservadetalle`

Endpoints:

```text
GET   /api/v1/reservas
GET   /api/v1/reservas/{id}
POST  /api/v1/reservas
PATCH /api/v1/reservas/{id}/cancelar
POST  /api/v1/reservas/{id}/facturar
```

Notas:

- Los montos `total`, `precioUnitario` y `subtotal` se guardan como `Long` en centimos.
- Crear reserva bloquea stock en `StockSede`.
- Si el producto requiere serie, marca las series como `RESERVADO_WEB`.
- Cancelar reserva devuelve stock y series a `DISPONIBLE`.
- Facturar reserva libera temporalmente el bloqueo y llama a `SalesService.registrarVenta`, para reutilizar la logica transaccional de ventas y evitar doble descuento.
- Los detalles manuales se permiten, pero no se facturan si no tienen producto asociado.

## Modulo Analytics / Reportes

Ubicacion:

```text
src/main/java/com/gustavo/backend/modules/analytics
```

Tablas:

```text
No crea tablas nuevas; consulta ventas, detalles, productos y sedes.
```

Endpoints:

```text
GET /api/v1/analytics/dashboard
GET /api/v1/analytics/ventas-por-sede
GET /api/v1/analytics/top-productos
```

Notas:

- Devuelve montos en centimos y tambien texto decimal.
- `dashboard` incluye total de ventas, ganancia estimada, cantidad de ventas y ticket promedio.
- La ganancia actual es estimada usando `Producto.precioCompra` actual por cantidad vendida. PEPS real por lote queda para una fase posterior si se requiere contabilidad exacta de costo.
- `ventas-por-sede` agrupa ventas vigentes por sede.
- `top-productos` devuelve productos por mayor cantidad vendida.

## Postman

Coleccion creada:

```text
postman/MyErpM.postman_collection.json
```

Nombre de la coleccion:

```text
MyErpM
```

Carpetas actuales:

```text
1. Usuarios
2. Roles y Permisos
3. Modulos
4. Permisos
5. Sedes
6. Empleados
7. Marcas
8. Categorias
9. Productos
10. Inventario
11. Compras
12. Ventas
13. Caja
14. Documentos
15. Destinos de Venta
16. Reservas
17. Analytics
```

Variables actuales:

```text
baseUrl = http://localhost:8080
usuarioId = 1
estadoUsuario = ACTIVO
rolId = 1
permisoId = 1
moduloId = 1
sedeId = 1
estadoSede = ACTIVO
empleadoId = 1
marcaId = 1
publicadoWeb = true
categoriaId = 1
productoId = 1
stockSedeId = 1
loteId = 1
unidadProductoId = 1
movimientoInventarioId = 1
proveedorId = 1
compraId = 1
estadoCompra = RECIBIDO
clienteId = 1
ventaId = 1
motivoAnulacion = Error operativo
arqueoCajaId = 1
estadoArqueo = ABIERTO
serieDocumentoId = 1
estadoSerie = ACTIVO
destinoVentaId = 1
soloDestinosActivos = true
reservaId = 1
estadoReserva = PENDIENTE
fechaInicio = 2026-07-01
fechaFin = 2026-07-31
limiteTop = 10
```

## Verificaciones realizadas

Se ejecuto:

```text
mvn test
```

Resultado:

```text
BUILD SUCCESS
```

Nota: en el entorno de Codex el sandbox bloquea Maven al resolver dependencias. Cuando ocurre, se debe reintentar con permiso externo.

## Estado de base de datos

Con `ddl-auto=update`, Hibernate ya creo/actualizo tablas en:

```text
bd-MiErpM
```

Tablas creadas hasta ahora:

- `usuario`
- `modulo`
- `permiso`
- `rol`
- `rolpermiso`
- `usuariorol`
- `usuariopermiso`
- `sede`
- `empleado`
- `marca`
- `categoria`
- `producto`
- `stocksede`
- `loteinventario`
- `unidadproducto`
- `movimientoinventario`
- `sociocomercial`
- `ordencompra`
- `ordencompradetalle`
- `cliente`
- `venta`
- `ventadetalle`
- `ventalote`
- `arqueocaja`
- `arqueocajamovimiento`
- `seriedocumento`
- `destinoventa`
- `reserva`
- `reservadetalle`

Nota de limpieza pendiente:

- Como `spring.jpa.hibernate.ddl-auto=update` no elimina tablas ni columnas antiguas, la base local puede conservar estructura previa como tabla `cargo` o columnas laborales removidas de `empleado`.
- Antes de probar altas reales de empleados sobre una base ya creada, preparar una migracion SQL controlada para quitar esa estructura antigua.

## Pendientes inmediatos

### Siguiente modulo natural

Por decision actual, se pausan por ahora:

```text
modules.ecommerce.weborders
modules.marketing
```

Tambien queda pendiente fuera del alcance actual:

```text
SUNAT / notas de credito / XML / CDR
```

Campos principales:

- revisar schema Prisma antes de implementar.

Estado:

```text
No continuar con estos modulos hasta nueva indicacion.
```

SUNAT queda pendiente.

## Cosas a cuidar

- No volver a introducir Lombok.
- No usar `Double` ni `Float` para dinero.
- Mantener dinero como `Long` en centimos cuando lleguen campos monetarios.
- Mantener endpoints con `/api/v1`.
- Mantener modulos separados por dominio.
- No migrar `Asistencia`, `SolicitudVacacion` ni `Planilla`.
- No activar multi-tenant todavia; solo dejar preparado hasta que el modelo base este estable.
- Cada modulo nuevo debe:
  - Crear entidad.
  - Crear DTO request/response.
  - Crear repository.
  - Crear service interface + implementation.
  - Crear controller.
  - Agregar requests a Postman.
  - Ejecutar `mvn test`.
