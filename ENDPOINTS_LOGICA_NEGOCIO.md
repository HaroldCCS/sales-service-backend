# Documentación de endpoints (Lógica de negocio)

---

## Companies (Empresas)

### AdminCompanyController (`/api/v1/admin/companies`)

#### 1) Listar empresas
- **Descripción**: Lista empresas con paginación.
- **Path**: `GET /api/v1/admin/companies`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<CompanyResponse>`

#### 2) Obtener empresa por id
- **Descripción**: Retorna una empresa por `id`.
- **Path**: `GET /api/v1/admin/companies/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `CompanyResponse`

#### 3) Obtener detalle de empresa
- **Descripción**: Retorna el detalle de empresa incluyendo usuarios asignados por rol.
- **Path**: `GET /api/v1/admin/companies/{id}/detail`
- **Request**: Sin body.
- **Response 200 (JSON)**: `CompanyDetailResponse`

#### 4) Crear empresa
- **Descripción**: Crea una empresa.
- **Path**: `POST /api/v1/admin/companies`
- **Request (JSON)**: `CompanyCreateRequest`
  ```json
  { "name": "Mi Empresa" }
  ```
- **Response 200 (JSON)**: `CompanyResponse`

#### 5) Actualizar empresa
- **Descripción**: Actualiza el nombre de una empresa.
- **Path**: `PUT /api/v1/admin/companies/{id}`
- **Request (JSON)**: `CompanyUpdateRequest`
  ```json
  { "name": "Nuevo Nombre" }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

#### 6) Eliminar empresa
- **Descripción**: Elimina una empresa por `id`.
- **Path**: `DELETE /api/v1/admin/companies/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

### CompanySelfController (`/api/v1/companies`)

#### 7) Asignarme a una empresa
- **Descripción**: Asigna el usuario autenticado a una empresa. Regla: un usuario solo puede estar asignado a una empresa.
- **Path**: `POST /api/v1/companies/assign-me`
- **Request (JSON)**: `AssignMeToCompanyRequest`
  ```json
  { "companyId": "string" }
  ```
- **Response 200 (JSON)**: `UserCompanyAssignmentResponse`

#### 8) Obtener mi empresa
- **Descripción**: Retorna el detalle de la empresa asociada al usuario autenticado.
- **Path**: `GET /api/v1/companies/my-company`
- **Request**: Sin body.
- **Response 200 (JSON)**: `CompanyDetailResponse`

---

## Service Catalog (Servicios)

### AdminServiceItemController (`/api/v1/admin/services`)

#### 9) Listar servicios (admin)
- **Descripción**: Lista servicios con paginación.
- **Path**: `GET /api/v1/admin/services`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<ServiceItemResponse>`

#### 10) Obtener servicio por id (admin)
- **Descripción**: Retorna un servicio por `id`.
- **Path**: `GET /api/v1/admin/services/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `ServiceItemResponse`

#### 11) Crear servicio (admin)
- **Descripción**: Crea un servicio para una empresa específica.
- **Path**: `POST /api/v1/admin/services`
- **Request (JSON)**: `ServiceItemCreateRequest`
- **Response 200 (JSON)**: `ServiceItemResponse`

#### 12) Actualizar servicio (admin)
- **Descripción**: Actualiza un servicio.
- **Path**: `PUT /api/v1/admin/services/{id}`
- **Request (JSON)**: `ServiceItemUpdateRequest`
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

#### 13) Eliminar servicio (admin)
- **Descripción**: Elimina un servicio.
- **Path**: `DELETE /api/v1/admin/services/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

### CompanyServiceItemController (`/api/v1/company/services`)

#### 14) Listar servicios (mi empresa)
- **Descripción**: Lista servicios pertenecientes a la empresa del usuario autenticado.
- **Path**: `GET /api/v1/company/services`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<ServiceItemResponse>`

#### 15) Crear servicio (mi empresa)
- **Descripción**: Crea un servicio para la empresa del usuario autenticado.
- **Path**: `POST /api/v1/company/services`
- **Request (JSON)**: `ServiceItemCreateForMyCompanyRequest`
- **Response 200 (JSON)**: `ServiceItemResponse`

#### 16) Actualizar servicio (mi empresa)
- **Descripción**: Actualiza un servicio si pertenece a mi empresa.
- **Path**: `PUT /api/v1/company/services/{id}`
- **Request (JSON)**: `ServiceItemUpdateRequest`
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

#### 17) Eliminar servicio (mi empresa)
- **Descripción**: Elimina un servicio si pertenece a mi empresa.
- **Path**: `DELETE /api/v1/company/services/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

### VendorServiceItemController (`/api/v1/vendor/services`)

#### 18) Listar servicios (vendedor)
- **Descripción**: Lista servicios pertenecientes a la empresa del vendedor autenticado.
- **Path**: `GET /api/v1/vendor/services`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<ServiceItemResponse>`

#### 19) Obtener servicio por id (vendedor)
- **Descripción**: Retorna un servicio por `id` si pertenece a la empresa del vendedor.
- **Path**: `GET /api/v1/vendor/services/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `ServiceItemResponse`

---

## Sales (Ventas)

### AdminSaleController (`/api/v1/admin/sales`)

#### 20) Listar ventas (admin)
- **Descripción**: Lista ventas con paginación.
- **Path**: `GET /api/v1/admin/sales`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<SaleResponse>`

#### 21) Obtener venta por id (admin)
- **Descripción**: Retorna una venta por `id`.
- **Path**: `GET /api/v1/admin/sales/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `SaleResponse`

### VendorSaleController (`/api/v1/vendor/sales`)

#### 22) Listar mis ventas (vendedor)
- **Descripción**: Lista ventas creadas por el vendedor autenticado.
- **Path**: `GET /api/v1/vendor/sales`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<SaleResponse>`

#### 23) Obtener mi venta por id (vendedor)
- **Descripción**: Retorna una venta por `id` si pertenece al vendedor.
- **Path**: `GET /api/v1/vendor/sales/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `SaleResponse`

#### 24) Crear venta (vendedor)
- **Descripción**: Crea una venta con estado `PENDIENTE` y duplica (snapshot) precio/comisiones desde el servicio.
- **Path**: `POST /api/v1/vendor/sales`
- **Request (JSON)**: `SaleCreateRequest`
  ```json
  {
    "nombreCliente": "Cliente",
    "servicioId": "string"
  }
  ```
- **Response 200 (JSON)**: `SaleResponse`

### CompanySaleController (`/api/v1/company/sales`)

#### 25) Listar ventas de mi empresa
- **Descripción**: Lista ventas asociadas a la empresa del usuario autenticado.
- **Path**: `GET /api/v1/company/sales`
- **Request**: Sin body.
- **Response 200 (JSON)**: `Page<SaleResponse>`

#### 26) Obtener venta por id (mi empresa)
- **Descripción**: Retorna una venta por `id` si pertenece a mi empresa.
- **Path**: `GET /api/v1/company/sales/{id}`
- **Request**: Sin body.
- **Response 200 (JSON)**: `SaleResponse`

#### 27) Aprobar venta
- **Descripción**: Cambia estado `PENDIENTE -> APROBADA`.
- **Path**: `POST /api/v1/company/sales/{id}/approve`
- **Request**: Sin body.
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

#### 28) Negar venta
- **Descripción**: Cambia estado `PENDIENTE -> NEGADA`.
- **Path**: `POST /api/v1/company/sales/{id}/deny`
- **Request**: Sin body.
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```

---

## Dashboard

### AdminDashboardController (`/api/v1/admin/dashboard`)

#### 29) Resumen dashboard (admin)
- **Descripción**: Retorna resumen global de ventas (conteos por estado y totales aprobados).
- **Path**: `GET /api/v1/admin/dashboard`
- **Request**: Sin body.
- **Response 200 (JSON)**: `DashboardSummaryResponse`

### CompanyDashboardController (`/api/v1/company/dashboard`)

#### 30) Resumen dashboard (empresa)
- **Descripción**: Retorna resumen de ventas de la empresa del usuario autenticado (conteos por estado y totales aprobados).
- **Path**: `GET /api/v1/company/dashboard`
- **Request**: Sin body.
- **Response 200 (JSON)**: `DashboardSummaryResponse`

### VendorDashboardController (`/api/v1/vendor/dashboard`)

#### 31) Resumen dashboard (vendedor)
- **Descripción**: Retorna resumen de ventas del vendedor autenticado (conteos por estado y totales aprobados).
- **Path**: `GET /api/v1/vendor/dashboard`
- **Request**: Sin body.
- **Response 200 (JSON)**: `DashboardSummaryResponse`
