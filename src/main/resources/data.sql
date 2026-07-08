-- Insert Modulos
INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(1, 'OTROS', 'Otros Módulos', '', 'Otros módulos del sistema', 99, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(2, 'AUDITORIA', 'Auditorías', 'Shield', 'Modulo de auditorías y logs', 1, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(3, 'RRHH', 'Empleados y Recursos Humanos', 'Users', 'Módulo de recursos humanos', 2, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(4, 'PRODUCTOS', 'Productos', 'Box', 'Catálogo de productos', 3, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(5, 'INGRESOS', 'Ingreso de Mercadería', 'Truck', 'Órdenes de compra e ingresos', 4, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(6, 'INVENTARIO', 'Inventarios y Traslados', 'Package', 'Control de stock y traslados', 5, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(7, 'VENTAS', 'Ventas', 'ShoppingCart', 'Módulo de ventas y POS', 6, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO modulo (id, clave, nombre, icono, descripcion, orden, activo, es_sistema, created_at) VALUES
(8, 'ADMIN', 'Administración del Sistema', 'Settings', 'Configuración del sistema', 99, true, true, NOW())
ON CONFLICT (clave) DO NOTHING;

-- Reset sequence for modulo
SELECT setval('modulo_id_seq', COALESCE((SELECT MAX(id) FROM modulo), 1));

-- Insert Permisos
INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(1, 'admin.roles.ver', 'Ver Roles', 8, 'Permite ver roles', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(2, 'admin.roles.crear', 'Crear Roles', 8, 'Permite crear roles', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(3, 'admin.roles.editar', 'Editar Roles', 8, 'Permite editar roles', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(4, 'admin.roles.eliminar', 'Eliminar Roles', 8, 'Permite eliminar roles', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(5, 'admin.permisos.ver', 'Ver Permisos', 8, 'Permite ver permisos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(6, 'admin.permisos.crear', 'Crear Permisos', 8, 'Permite crear permisos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(7, 'admin.usuarios.permisos.gestionar', 'Gestionar Permisos por Usuario', 8, 'Permite gestionar overrides', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(8, 'auditoria.ver', 'Ver Auditorías', 2, 'Permite ver logs de auditoría', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(9, 'auditoria.exportar', 'Exportar Logs', 2, 'Permite exportar logs', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(10, 'empleados.ver', 'Ver Empleados', 3, 'Permite ver empleados', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(11, 'empleados.crear', 'Crear Empleados', 3, 'Permite crear empleados', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(12, 'empleados.editar', 'Editar Empleados', 3, 'Permite editar empleados', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(13, 'empleados.deshabilitar', 'Deshabilitar Empleados', 3, 'Permite deshabilitar empleados', true, NOW())
ON CONFLICT (clave) DO NOTHING;



INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(16, 'productos.ver', 'Ver Productos', 4, 'Permite ver productos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(17, 'productos.ver_precio_compra', 'Ver Precio de Compra', 4, 'Permite ver precio de compra de productos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(18, 'productos.crear', 'Crear Productos', 4, 'Permite crear productos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(19, 'productos.editar', 'Editar Productos', 4, 'Permite editar productos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(20, 'productos.eliminar', 'Eliminar Productos', 4, 'Permite eliminar productos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(21, 'productos.publicar_web', 'Publicar en Web', 4, 'Permite publicar productos en la web', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(22, 'ingresos.ver', 'Ver Órdenes de Compra', 5, 'Permite ver ingresos and órdenes de compra', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(23, 'ingresos.crear', 'Crear Ingreso', 5, 'Permite registrar compras e ingresos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(24, 'ingresos.verificar', 'Verificar Recepción', 5, 'Permite verificar mercadería recibida', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(25, 'ingresos.anular', 'Anular Ingreso', 5, 'Permite anular ingresos de almacén', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(26, 'inventario.ver', 'Ver Stock', 6, 'Permite ver inventario y stock', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(27, 'inventario.trasladar', 'Trasladar entre Sedes', 6, 'Permite realizar transferencias de stock', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(28, 'inventario.ajustar', 'Ajustar Stock', 6, 'Permite realizar ajustes de inventario', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(29, 'inventario.prestamos', 'Gestionar Préstamos', 6, 'Permite gestionar préstamos de mercadería', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(30, 'inventario.kardex', 'Ver Kardex', 6, 'Permite ver el kardex de movimientos', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(31, 'ventas.ver', 'Ver Ventas', 7, 'Permite ver ventas locales', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(32, 'ventas.crear', 'Crear Venta', 7, 'Permite crear ventas y boletas/facturas', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(33, 'ventas.anular', 'Anular Venta', 7, 'Permite anular ventas', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(34, 'ventas.nota_credito', 'Emitir Nota de Crédito', 7, 'Permite emitir notas de crédito', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(35, 'ventas.descuento_especial', 'Aplicar Descuento Especial', 7, 'Permite aplicar descuentos especiales en ventas', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(36, 'ventas.ver_todas', 'Ver Ventas Globales (todas las sedes)', 7, 'Permite ver ventas de todas las sedes', true, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(37, 'ventas.cotizaciones.ver', 'Gestionar Cotizaciones', 7, 'Permite ver, crear y anular cotizaciones y reservas', false, NOW())
ON CONFLICT (clave) DO NOTHING;

INSERT INTO permiso (id, clave, nombre, modulo_id, descripcion, es_sistema, created_at) VALUES
(38, 'clientes.ver', 'Ver Clientes', 7, 'Permite ver y listar clientes', true, NOW()),
(39, 'clientes.crear', 'Crear Clientes', 7, 'Permite registrar nuevos clientes', true, NOW()),
(40, 'clientes.editar', 'Editar Clientes', 7, 'Permite modificar datos de clientes', true, NOW()),
(41, 'clientes.eliminar', 'Eliminar Clientes', 7, 'Permite eliminar clientes del sistema', true, NOW())
ON CONFLICT (clave) DO NOTHING;

-- Reset sequence for permiso
SELECT setval('permiso_id_seq', COALESCE((SELECT MAX(id) FROM permiso), 1));

-- Insert RolPermiso mappings
INSERT INTO rolpermiso (permiso_id, rol_id) VALUES
(16, 1), -- productos.ver
(31, 1), -- ventas.ver
(32, 1), -- ventas.crear
(38, 1), -- clientes.ver
(39, 1)  -- clientes.crear
ON CONFLICT (rol_id, permiso_id) DO NOTHING;

