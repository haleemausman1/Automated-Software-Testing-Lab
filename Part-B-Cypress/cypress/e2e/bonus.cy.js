describe('Bonus - Additional UI Testing', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
        cy.login('standard_user', 'secret_sauce');
    });

    // Check product image and button visibility
    it('Check product image and button visibility', () => {
        cy.get('.inventory_item_img img')
            .first()
            .should('be.visible');

        cy.get('#add-to-cart-sauce-labs-backpack')
            .should('be.visible');
    });

    // Test sorting dropdown
    it('Sort products by price from low to high', () => {
        cy.get('.product_sort_container').select('lohi');

        cy.get('.inventory_item_price')
            .first()
            .should('have.text', '$7.99');
    });

    // Test logout functionality
    it('Logout from the application', () => {
        cy.get('#react-burger-menu-btn').click();
        cy.get('#logout_sidebar_link').click();

        cy.get('#login-button').should('be.visible');
    });

    // Use cy.contains and capture screenshot
    it('Check product name and capture screenshot', () => {
        cy.contains('Sauce Labs Backpack')
            .should('be.visible');

        cy.screenshot('Products-Page');
    });

});