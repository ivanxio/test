# test

## Autenticación JWT

> **Nota:** todos los servicios requieren token, excepto `POST /auth/login`.
> La aplicación no arranca sin las variables `JWT_SECRET`, `APP_USER` y `APP_PASSWORD`.

### 1. Ejecutar

```bash
export JWT_SECRET=$(openssl rand -base64 32)
export APP_USER=admin
export APP_PASSWORD='elige-una-contraseña'
./mvnw spring-boot:run
```

En IntelliJ, agrega las variables en *Run Configuration → Environment variables*.

### 2. Obtener el token (válido por 1 hora)

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"usuario":"admin","password":"elige-una-contraseña"}'
```

### 3. Usar los servicios

```bash
TOKEN=pega-aqui-el-token

# Crear orden de compra
curl -X POST "http://localhost:8080/orden?sucursal=CDMX" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '[
    {"codigo": "18156", "nombre": "Esmeriladora angular", "total": 625},
    {"codigo": "17193", "nombre": "Pala redonda", "total": 100.50}
  ]'

# Consultar la orden
curl "http://localhost:8080/orden?ordenId=1" \
  -H "Authorization: Bearer $TOKEN"

# Actualizar el precio de un producto
curl -X PUT http://localhost:8080/producto \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"codigo": "17193", "precio": 99.99}'
```

Sin token, los servicios responden `401`.
