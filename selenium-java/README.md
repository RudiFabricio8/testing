# Selenium Java - SauceDemo Test

## Descripción
Prueba automatizada con **Selenium 4 + Java** que:
1. Hace login en https://www.saucedemo.com
2. Agrega **4 artículos** al carrito
3. Imprime en consola el nombre, precio y estado de cada producto
4. Valida que el carrito tenga exactamente 4 artículos

## Requisitos
- Java JDK 11 o superior
- Maven 3.6+
- Google Chrome instalado
- Conexión a internet

## Instalación y Ejecución

```bash
# 1. Entrar al directorio del proyecto
cd selenium-java

# 2. Compilar el proyecto
mvn compile

# 3. Ejecutar la prueba
mvn exec:java
```

> **Nota:** WebDriverManager descarga automáticamente el ChromeDriver compatible con tu versión de Chrome. No necesitas descargarlo manualmente.

## Salida esperada en consola

```
========================================
  PRUEBA AUTOMATIZADA - SAUCEDEMO.COM  
========================================

[1] Página cargada: https://www.saucedemo.com/
[2] Login exitoso - Título: Swag Labs

[3] Agregando productos al carrito:
------------------------------------
  Producto 1: Sauce Labs Backpack
  Precio  : $29.99
  Carrito : 1 artículo(s)
  Estado  : ✓ AGREGADO CORRECTAMENTE

  Producto 2: Sauce Labs Bolt T-Shirt
  Precio  : $15.99
  Carrito : 2 artículo(s)
  Estado  : ✓ AGREGADO CORRECTAMENTE

  ... (y así para los 4 productos)

------------------------------------
[4] Validación final:
  Total en carrito : 4 artículo(s)
  Verificación     : ✓ CORRECTO (se esperaban 4)

[5] Resumen del carrito:
------------------------------------
  Sauce Labs Backpack | Qty: 1 | $29.99
  ...

========================================
  PRUEBA COMPLETADA EXITOSAMENTE ✓     
========================================
```

## Estructura del proyecto
```
selenium-java/
├── pom.xml
└── src/
    └── test/
        └── java/
            └── com/
                └── saucedemo/
                    └── SauceDemoTest.java
```
