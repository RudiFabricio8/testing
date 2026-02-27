# Cypress - SauceDemo Test

## Descripción
Ejemplo de prueba end-to-end con **Cypress 13** que:
1. Hace login en https://www.saucedemo.com
2. Agrega 4 productos al carrito usando `cy.contains().closest().within()`
3. Imprime en consola el nombre, precio, badge y estado mediante `cy.log()`
4. Valida que el badge del carrito termine en 4 artículos con `expect()`

## Requisitos
- Node.js 14+ (o versión compatible con Cypress 13)
- npm o yarn
- Google Chrome instalado (u otro navegador compatible)
- Conexión a internet

## Instalación y ejecución
```bash
# 1. Entrar al directorio del proyecto
cd cypress-saucedemo

# 2. Instalar dependencias
npm install

# 3. Ejecutar las pruebas en modo HEADLESS
npm run test:headless
```

También puedes abrir el runner interactivo con `npm run test:open`.

## Estructura del proyecto
```
cypress-saucedemo/
├── package.json
├── cypress.config.js
└── cypress/
    └── e2e/
        └── saucedemo.cy.js
```
