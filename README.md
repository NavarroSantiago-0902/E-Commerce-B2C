# B2C - Lista de Deseos

API REST para gestión de lista de deseos en el e-commerce de Carvajal.

---

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.1.0
- MySQL 8
- JWT (JJWT 0.12.5)
- Lombok
- Maven

---

## Requisitos previos

- Java 21 instalado
- MySQL 8 instalado y corriendo
- Maven instalado
- IntelliJ IDEA o cualquier IDE Java

---

## 🗄️ Configuración de la base de datos

### 1. Crear la base de datos y tablas

Ejecuta este script en MySQL Workbench:

```sql
CREATE DATABASE commerce;
USE commerce;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INTEGER NOT NULL,
    category VARCHAR(100),
    image_url VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE wishlist (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    desired_quantity INTEGER DEFAULT 1,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_wishlist_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_wishlist_product FOREIGN KEY (product_id) REFERENCES products(id),
    CONSTRAINT uq_wishlist_user_product UNIQUE (user_id, product_id)
);

CREATE TABLE wishlist_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    action VARCHAR(20) NOT NULL CHECK (action IN ('ADDED', 'REMOVED', 'UPDATED')),
    quantity INTEGER,
    action_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_history_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_history_product FOREIGN KEY (product_id) REFERENCES products(id)
);
```

### 2. Insertar datos de prueba

```sql
USE commerce;

INSERT INTO users (name, email) VALUES ('Santiago', 'santi@carvajal.com');

INSERT INTO products (name, description, price, stock_quantity, category, image_url) VALUES
('Resma Papel A4', 'Resma de 500 hojas carta', 25000, 100, 'Papelería', 'https://img.com/resma.jpg'),
('Esfero Azul BIC', 'Esfero punta fina color azul', 1500, 200, 'Papelería', 'https://img.com/esfero.jpg'),
('Carpeta Argollada', 'Carpeta con 3 argollas tamaño carta', 12000, 50, 'Organización', 'https://img.com/carpeta.jpg'),
('Resaltador Amarillo', 'Resaltador fluorescente punta biselada', 3500, 150, 'Papelería', 'https://img.com/resaltador.jpg'),
('Cuaderno Universitario', '100 hojas cuadriculado', 8000, 80, 'Papelería', 'https://img.com/cuaderno.jpg'),
('Tijeras Grandes', 'Tijeras metálicas 21cm', 7000, 30, 'Útiles', 'https://img.com/tijeras.jpg'),
('Corrector Líquido', 'Corrector de secado rápido', 4000, 0, 'Papelería', 'https://img.com/corrector.jpg'),
('Post-it Colores', 'Bloque de notas adhesivas x100', 9500, 60, 'Organización', 'https://img.com/postit.jpg');
```

---

## Configuración del proyecto

### application.yml

```yaml
server:
  port: 9090
  servlet:
    context-path: /api/v1/commerce

spring:
  application:
    name: B2C
  datasource:
    url: jdbc:mysql://localhost:3306/commerce?useSSL=false&serverTimezone=UTC
    username: root
    password: TU_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

security:
  jwt:
    secret: carvajal-secret-key-2024
    expiration: 86400000
```

---

## Despliegue

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/carvajal-b2c.git
cd carvajal-b2c
```

### 2. Configurar credenciales

Edita `src/main/resources/application.yml` y cambia:
- `password`: tu contraseña de MySQL

### 3. Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

O desde IntelliJ ejecuta la clase `B2CApplication.java`

---

## Endpoints disponibles

### Autenticación
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/v1/commerce/auth/login` | Obtener token JWT |

### Productos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/v1/commerce/products` | Listar catálogo completo |
| GET | `/api/v1/commerce/products/{id}` | Obtener producto por ID |

### Lista de Deseos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/v1/commerce/wishlist/{userId}` | Ver lista de deseos |
| POST | `/api/v1/commerce/wishlist/{userId}` | Agregar producto |
| PUT | `/api/v1/commerce/wishlist/{userId}/{productId}` | Actualizar cantidad |
| DELETE | `/api/v1/commerce/wishlist/{userId}/{productId}` | Eliminar producto |
| GET | `/api/v1/commerce/wishlist/{userId}/history` | Ver historial |

---

## Autenticación JWT

Todos los endpoints de wishlist requieren token JWT en el header:

Authorization: Bearer <token>

Para obtener el token hacer POST a `/auth/login` con el email del usuario.

---

## Credenciales de prueba

| Campo | Valor |
|-------|-------|
| Email | santi@carvajal.com |
| Base de datos | commerce |
| Usuario MySQL | root |
| Puerto API | 9090 |

---

## Estructura del proyecto

com.commerce.B2C

├── Config/

├── Controller/

├── DTO/

│   ├── RequestDTO/

│   └── ResponseDTO/

├── Entity/

├── Filter/

├── Repository/

├── Service/

└── B2CApplication.java