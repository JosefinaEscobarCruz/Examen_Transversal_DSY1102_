# MER Doryn
```mermaid
erDiagram
 PROPIETARIO ||--o{ GIMNASIO : posee
 PROPIETARIO {
 int id_propietario PK
 varchar rut UK
 varchar nombre
 varchar correo
 char telefono
 }
 GIMNASIO {
 varchar codigo PK
 int id_propietario FK
 varchar nombre_comercial
 varchar direccion
 varchar correo_contacto
 char telefono_contacto
 date fecha_incorporacion
 varchar estado
 varchar tipo
 int superficie
 int capacidad
 int sucursales
 boolean administracion_centralizada
 int cantidad_planes
 }
```
Los atributos específicos del subtipo son excluyentes. La mensualidad y el descuento son derivados, no almacenados.
