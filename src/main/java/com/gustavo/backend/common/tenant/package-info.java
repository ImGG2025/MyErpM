/**
 * Preparacion multi-tenant pendiente de activar.
 *
 * Estrategia prevista:
 *
 * 1. Base central:
 *    - Business: id, name, databaseId, status.
 *    - DatabaseConnection: id, name, host, port, databaseName, username, password.
 *
 * 2. Base operativa:
 *    - Agregar business_id a tablas transaccionales.
 *    - Resolver databaseId en login.
 *    - Guardar businessId en el token JWT.
 *    - Aplicar filtros por businessId en servicios/repositorios.
 *
 * Boceto para implementar despues:
 *
 * class TenantContext {
 *     private static final ThreadLocal<Integer> BUSINESS_ID = new ThreadLocal<>();
 *     static void setBusinessId(Integer businessId) { BUSINESS_ID.set(businessId); }
 *     static Integer getBusinessId() { return BUSINESS_ID.get(); }
 *     static void clear() { BUSINESS_ID.remove(); }
 * }
 *
 * No se activa todavia para evitar cambiar todas las entidades antes de cerrar
 * el modelo funcional inicial.
 */
package com.gustavo.backend.common.tenant;
