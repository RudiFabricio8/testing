describe('Automatización basada en Python - SauceDemo', () => {
    it('Debe iniciar sesión, leer precios y agregar 4 productos', () => {
        // Entrar y maximizar ventana (Cypress usa viewports)
        cy.viewport(1280, 720)
        cy.visit('https://www.saucedemo.com/')

        // Login exitoso
        cy.get('#user-name').type('standard_user')
        cy.get('#password').type('secret_sauce')
        cy.get('#login-button').click()

        // Esperar contenedor de inventario y validar el título (equivalente al "assert" de tu Python)
        cy.get('#inventory_container').should('be.visible')
        cy.title().should('include', 'Swag Labs')

        // Obtener contenedores de productos e iterar (agregar los primeros 4)
        cy.get('.inventory_item').each(($container, index) => {
            if (index < 4) {
                // Extraer nombre y precio desde el contenedor actual
                const name = $container.find('.inventory_item_name').text()
                const price = $container.find('.inventory_item_price').text()

                // Imprimir dinámicamente el precio como en tu Python
                cy.log(`Agregando: ${name} | Precio: ${price}`)

                // Agregar al carrito buscando el botón dentro de este contenedor
                cy.wrap($container).find('button').click()
            }
        })

        // Validar carrito (equivalente a tu validación cart_badge)
        cy.get('.shopping_cart_badge').should('have.text', '4')

        // Impresión en la interfaz de comandos de Cypress
        cy.log('==========================================')
        cy.log('RESULTADO FINAL: 4 Productos agregados correctamente')
        cy.log('==========================================')

        // (Opcional) Si quieres que salga en la consola real de Chrome apretando F12:
        cy.window().then((win) => {
            win.console.log("RESULTADO FINAL: 4 Productos agregados correctamente");
        });
    })
})
