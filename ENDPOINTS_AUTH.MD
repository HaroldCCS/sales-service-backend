# Documentación de endpoints (Auth)

---

## AuthController (`/api/v1/auth`)

### 1) Registrar usuario
- **Descripción**: Crea un usuario nuevo. Valida que el email no esté registrado. Asigna rol por defecto `USER`, lo deja como `activeRole`, y habilita la cuenta.
- **Path**: `POST /api/v1/auth/register`
- **Request (JSON)**: `RegisterRequest`
  ```json
  {
    "email": "user@mail.com",
    "password": "string",
    "phoneCountryCode": "57",
    "phoneNumber": "3001234567",
    "fullName": "Optional Name"
  }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```
- **Errores relevantes (inferidos del service)**:
  - **409 CONFLICT**: `Email already registered`

### 2) Login
- **Descripción**: Autentica por email y contraseña. Si credenciales son válidas y la cuenta está habilitada, genera `accessToken` y `refreshToken`.
- **Path**: `POST /api/v1/auth/login`
- **Request (JSON)**: `LoginRequest`
  ```json
  {
    "email": "user@mail.com",
    "password": "string"
  }
  ```
- **Response 200 (JSON)**: `AuthResponse`
  ```json
  {
    "accessToken": "jwt",
    "refreshToken": "jwt",
    "activeRole": "USER"
  }
  ```
- **Errores relevantes (inferidos del service)**:
  - **401 UNAUTHORIZED**: `Invalid credentials`
  - **403 FORBIDDEN**: `Account disabled`

### 3) Refresh token
- **Descripción**: Valida el `refreshToken` y retorna un nuevo `accessToken`. Mantiene el mismo `refreshToken` recibido.
- **Path**: `POST /api/v1/auth/refresh-token`
- **Request (JSON)**: `RefreshTokenRequest`
  ```json
  { "refreshToken": "jwt" }
  ```
- **Response 200 (JSON)**: `AuthResponse`
  ```json
  {
    "accessToken": "new-jwt",
    "refreshToken": "same-refresh-jwt",
    "activeRole": "USER"
  }
  ```
- **Errores relevantes (inferidos del service)**:
  - **401 UNAUTHORIZED**: `Invalid refresh token` (token inválido o no es de tipo `refresh`)
  - **403 FORBIDDEN**: `Account disabled`

### 4) Forgot password
- **Descripción**: Endpoint “dummy” para solicitar recuperación de contraseña; registra el intento y retorna un mensaje genérico para no filtrar si el email existe.
- **Path**: `POST /api/v1/auth/forgot-password`
- **Request (JSON)**: `ForgotPasswordRequest`
  ```json
  { "email": "user@mail.com" }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "If the account exists, password reset instructions were sent." }
  ```

---

## SessionController (`/api/v1/session`)

Requiere autenticación (`@PreAuthorize("isAuthenticated()")`).

### 5) Obtener sesión actual (me)
- **Descripción**: Retorna información del usuario autenticado (claims + algunos campos del usuario en BD si existe).
- **Path**: `GET /api/v1/session/me`
- **Request**: Sin body. Requiere header `Authorization: Bearer <accessToken>`.
- **Response 200 (JSON)**: `UserMeResponse`
  ```json
  {
    "id": "string",
    "email": "user@mail.com",
    "fullName": "string|null",
    "avatarUrl": "string|null",
    "phoneCountryCode": "string|null",
    "phoneNumber": "string|null",
    "createdAt": "2026-01-18T00:00:00-05:00|null",
    "updatedAt": "2026-01-18T00:00:00-05:00|null",
    "activeRole": "USER",
    "roles": ["USER", "ADMIN"]
  }
  ```

### 6) Cambiar rol activo
- **Descripción**: Cambia el `activeRole` del usuario (si el rol está asignado) y devuelve un nuevo `accessToken` con el rol activo actualizado.
- **Path**: `POST /api/v1/session/switch-role`
- **Request (JSON)**: `SwitchRoleRequest`
  ```json
  { "roleName": "ADMIN" }
  ```
- **Response 200 (JSON)**: `AuthResponse`
  ```json
  {
    "accessToken": "new-jwt",
    "refreshToken": null,
    "activeRole": "ADMIN"
  }
  ```
- **Errores relevantes (mapeados en controller/service)**:
  - **404 NOT_FOUND**: `User not found`
  - **403 FORBIDDEN**: `Role not assigned to user`

### 7) Permisos del rol activo
- **Descripción**: Retorna lista de permisos basada en el `activeRole` del token. Si `activeRole` es `null`, retorna lista vacía.
- **Path**: `GET /api/v1/session/permissions`
- **Request**: Sin body. Requiere autenticación.
- **Response 200 (JSON)**: `PermissionsResponse`
  ```json
  { "permissions": ["PROFILE_READ", "PROFILE_WRITE"] }
  ```

---

## UserProfileController (`/api/v1/profile`)

Requiere autenticación (`@PreAuthorize("isAuthenticated()")`).

### 8) Actualizar perfil
- **Descripción**: Actualiza `fullName` y/o `avatarUrl` del usuario autenticado (solo si vienen no nulos).
- **Path**: `PATCH /api/v1/profile/update`
- **Request (JSON)**: `UpdateProfileRequest`
  ```json
  {
    "fullName": "Nuevo Nombre",
    "avatarUrl": "https://..."
  }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```
- **Errores relevantes (mapeados)**:
  - **404 NOT_FOUND**: `User not found`

### 9) Cambiar contraseña
- **Descripción**: Cambia la contraseña del usuario autenticado validando primero la contraseña actual.
- **Path**: `PATCH /api/v1/profile/change-password`
- **Request (JSON)**: `ChangePasswordRequest`
  ```json
  {
    "currentPassword": "old",
    "newPassword": "new"
  }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```
- **Errores relevantes (mapeados)**:
  - **404 NOT_FOUND**: `User not found`
  - **400 BAD_REQUEST**: `Invalid current password`

---

## UserAdminController (`/api/v1/admin/users`)

Requiere rol `ADMIN` (`@PreAuthorize("hasRole('ADMIN')")`).

### 10) Listar usuarios (paginado)
- **Descripción**: Lista usuarios con paginación Spring (`Pageable`).
- **Path**: `GET /api/v1/admin/users`
- **Request (query params)**: `Pageable` (típicos)
  - `page` (int, opcional)
  - `size` (int, opcional)
  - `sort` (string, opcional)
- **Response 200 (JSON)**: `Page<UserSummaryResponse>` (estructura típica Spring Data)
  - **Content item**: `UserSummaryResponse`
    ```json
    {
      "id": "string",
      "email": "string",
      "fullName": "string",
      "phoneCountryCode": "string",
      "phoneNumber": "string",
      "createdAt": "2026-01-18T00:00:00-05:00",
      "enabled": true
    }
    ```

### 11) Obtener detalle de usuario
- **Descripción**: Retorna el detalle del usuario por `id`.
- **Path**: `GET /api/v1/admin/users/{id}`
- **Request (path param)**:
  - `id`: `String`
- **Response 200 (JSON)**: `UserDetailResponse`
  ```json
  {
    "id": "string",
    "email": "string",
    "fullName": "string",
    "avatarUrl": "string",
    "phoneCountryCode": "string",
    "phoneNumber": "string",
    "createdAt": "2026-01-18T00:00:00-05:00",
    "updatedAt": "2026-01-18T00:00:00-05:00",
    "enabled": true,
    "roles": ["USER", "ADMIN"]
  }
  ```
- **Errores relevantes**:
  - **404 NOT_FOUND**: `User not found`

### 12) Actualizar estado (enabled/disabled)
- **Descripción**: Habilita o deshabilita una cuenta por `id`.
- **Path**: `PATCH /api/v1/admin/users/{id}/status`
- **Request (JSON)**: `UpdateUserStatusRequest`
  ```json
  { "enabled": true }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```
- **Errores relevantes (mapeados)**:
  - **404 NOT_FOUND**: `User not found`

### 13) Actualizar roles de usuario
- **Descripción**: Reemplaza la lista de roles del usuario. Si el `activeRole` actual queda fuera de la nueva lista, lo ajusta al primer rol (o `null` si la lista queda vacía).
- **Path**: `PUT /api/v1/admin/users/{id}/roles`
- **Request (JSON)**: `UpdateUserRolesRequest`
  ```json
  { "roles": ["ADMIN", "USER"] }
  ```
- **Response 200 (JSON)**: `MessageResponse`
  ```json
  { "message": "OK" }
  ```
- **Errores relevantes (mapeados)**:
  - **404 NOT_FOUND**: `User not found`
