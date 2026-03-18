import { expect } from '@playwright/test';

export default class LoginPage {

    constructor(page) {
        this.page = page;

        this.username = page.getByPlaceholder('Username');
        this.password = page.getByPlaceholder('Password');
        this.loginBtn = page.locator('button', { hasText: 'Login' });
        this.forgotPasswordButton = page.getByText('Forgot Password ?');
    }

    async goto() {
        await this.page.goto(
            'http://192.168.0.70:9090/buzz-3.0/#/',
            { waitUntil: 'networkidle' }
        );
    }

    async login(user, pass) {
        await expect(this.username).toBeVisible();
        await this.username.fill(user);
        await expect(this.password).toBeVisible();
        await this.password.fill(pass);
        await expect(this.loginBtn).toBeVisible();
        await this.loginBtn.click();
    }
   
}
