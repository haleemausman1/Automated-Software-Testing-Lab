describe('Task 2 - Assertions, Aliases and Commands', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
    });

    // Test 1: Visibility assertion
    it('Check that the username field is visible', () => {
        cy.get('#user-name').should('be.visible');
    });

    // Test 2: Text assertion
    it('Check the website heading', () => {
        cy.get('.login_logo')
            .should('have.text', 'Swag Labs');
    });

    // Test 3: Attribute assertion
    it('Check the password input type', () => {
        cy.get('#password')
            .should('have.attr', 'type', 'password');
    });

    // Test 4: Negative assertion
    it('Check that no error appears before login', () => {
        cy.get('[data-test="error"]')
            .should('not.exist');
    });

    // Test 5: Alias practice
    it('Store and reuse the username field', () => {
        cy.get('#user-name').as('usernameField');

        cy.get('@usernameField').type('standard_user');

        cy.get('@usernameField')
            .should('have.value', 'standard_user');
    });

    // Test 6: Custom login command
    it('Login using a custom command', () => {
        cy.login('standard_user', 'secret_sauce');

        cy.get('.title').should('have.text', 'Products');
        cy.url().should('include', '/inventory.html');
    });

});