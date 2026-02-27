// cypress/e2e/saucedemo.cy.js
// Prueba automatizada con Cypress para SauceDemo
// Agrega 4 artículos al carrito y valida en consola

describe('SauceDemo - Agregar 4 artículos al carrito', () => {
  
  const URL       = 'https://www.saucedemo.com'
  const USUARIO   = 'standard_user'
  const CONTRASENA = 'secret_sauce'

  // Los 4 productos que agregaremos
  const productos = [
    'Sauce Labs Backpack',
    'Sauce Labs Bolt T-Shirt',
    'Sauce Labs Bike Light',
    'Sauce Labs Fleece Jacket'
  ]

  beforeEach(() => {
    cy.log('========================================')
    cy.log('  PRUEBA AUTOMATIZADA - SAUCEDEMO.COM  ')
    cy.log('========================================')
    cy.visit(URL)
  })

  it('Debe hacer login y agregar 4 artículos al carrito', () => {

    // ─── 1. LOGIN ───────────────────────────────────────────────────────────
    cy.log('[1] Realizando login...')
    cy.get('#user-name').type(USUARIO)
    cy.get('#password').type(CONTRASENA)
    cy.get('#login-button').click()

    // Verificar que entramos al inventario
    cy.get('#inventory_container').should('be.visible')
    cy.title().should('include', 'Swag Labs')
    cy.log('[2] Login exitoso ✓')

    // ─── 2. AGREGAR LOS 4 PRODUCTOS ─────────────────────────────────────────
    cy.log('[3] Iniciando carga de productos al carrito...')
    cy.log('--------------------------------------------')

    productos.forEach((nombreProducto, index) => {
      // Encontrar el contenedor del producto
      cy.contains('.inventory_item_name', nombreProducto)
        .closest('.inventory_item')
        .within(($item) => {
          // Obtener el precio y loguearlo
          cy.get('.inventory_item_price').invoke('text').then((precio) => {
            cy.log(`  Producto ${index + 1}: ${nombreProducto}`)
            cy.log(`  Precio   : ${precio}`)
          })

          // Hacer clic en "Add to cart"
          cy.get('button').contains(/add to cart/i).click()
        })

      // Verificar que el badge del carrito se actualiza
      cy.get('.shopping_cart_badge')
        .should('be.visible')
        .invoke('text')
        .then((badge) => {
          expect(parseInt(badge)).to.equal(index + 1)
          cy.log(`  Carrito  : ${badge} artículo(s)`)
          cy.log(`  Estado   : ✓ AGREGADO CORRECTAMENTE`)
          cy.log('')
        })
    })

    // ─── 3. VALIDAR BADGE FINAL ──────────────────────────────────────────────
    cy.log('--------------------------------------------')
    cy.log('[4] Validación final del carrito:')

    cy.get('.shopping_cart_badge').invoke('text').then((badge) => {
      expect(badge).to.equal('4')
      cy.log(`  Total en carrito : ${badge} artículo(s)`)
      cy.log(`  Verificación     : ✓ CORRECTO (se esperaban 4)`)
    })

    // ─── 4. ABRIR CARRITO Y MOSTRAR RESUMEN ──────────────────────────────────
    cy.get('.shopping_cart_link').click()
    cy.get('.cart_list').should('be.visible')

    cy.log('\n[5] Resumen del carrito:')
    cy.log('--------------------------------------------')

    cy.get('.cart_item').each(($item, i) => {
      const nombre = $item.find('.inventory_item_name').text()
      const precio = $item.find('.inventory_item_price').text()
      const qty    = $item.find('.cart_quantity').text()
      cy.log(`  ${nombre} | Qty: ${qty} | ${precio}`)
    })

    // Verificar que hay exactamente 4 items en el carrito
    cy.get('.cart_item').should('have.length', 4)

    cy.log('========================================')
    cy.log('  PRUEBA COMPLETADA EXITOSAMENTE ✓     ')
    cy.log('========================================')
  })

  // ─── TEST ADICIONAL: Verificar cada producto individualmente ────────────────
  it('Debe mostrar los precios correctos de los 4 artículos seleccionados', () => {
    // Login
    cy.get('#user-name').type(USUARIO)
    cy.get('#password').type(CONTRASENA)
    cy.get('#login-button').click()
    cy.get('#inventory_container').should('be.visible')

    const preciosEsperados = {
      'Sauce Labs Backpack'     : '$29.99',
      'Sauce Labs Bolt T-Shirt' : '$15.99',
      'Sauce Labs Bike Light'   : '$9.99',
      'Sauce Labs Fleece Jacket': '$49.99'
    }

    productos.forEach((nombreProducto) => {
      cy.contains('.inventory_item_name', nombreProducto)
        .closest('.inventory_item')
        .find('.inventory_item_price')
        .invoke('text')
        .then((precioActual) => {
          const precioEsperado = preciosEsperados[nombreProducto]
          cy.log(`  ${nombreProducto}: ${precioActual}`)
          // Verificar precio solo si tenemos el valor esperado
          if (precioEsperado) {
            expect(precioActual).to.equal(precioEsperado)
          }
        })
    })
  })
})
