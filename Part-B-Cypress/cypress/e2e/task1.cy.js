describe('Task 1 - SauceDemo Functional Testing', () => {

    // Test 1: Valid login
    it('Login with correct credentials', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('.title').should('have.text', 'Products');
        cy.url().should('include', '/inventory.html');
    });

    // Test 2: Incorrect password
    it('Login with incorrect password', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('wrong_password');
        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username and password do not match');
    });

    // Test 3: Empty login fields
    it('Login without entering credentials', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username is required');
    });

    // Test 4: Menu navigation
    it('Navigate to the login page using the logout menu', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('#react-burger-menu-btn').click();
        cy.get('#logout_sidebar_link').click();

        cy.get('#login-button').should('be.visible');
        cy.url().should('eq', 'https://www.saucedemo.com/');
    });

    // Test 5: Navigate between two pages
    it('Navigate from products page to shopping cart', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('.title').should('have.text', 'Products');

        cy.get('.shopping_cart_link').click();

        cy.get('.title').should('have.text', 'Your Cart');
        cy.url().should('include', '/cart.html');
    });

    // Test 6: Form submission
    it('Submit checkout information', () => {
        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('#add-to-cart-sauce-labs-backpack').click();
        cy.get('.shopping_cart_link').click();
        cy.get('#checkout').click();

        cy.get('#first-name').type('Sara');
        cy.get('#last-name').type('Ahmed');
        cy.get('#postal-code').type('54000');
        cy.get('#continue').click();

        cy.get('.title').should('have.text', 'Checkout: Overview');
        cy.url().should('include', '/checkout-step-two.html');
    });

});