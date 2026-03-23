import { test, expect } from '@playwright/test';
import LoginPage from '../Pages/LoginPage.js';
import Ntf_Dashboard from '../Pages/Ntf_Dashboard.js';
import Common_Meth from '../Pages/Common_Meth.js';
import Menus from '../Pages/Menus.js';

test.describe('Login & Dashboard Flow', () => {

    // ✅ Runs before EACH test — every test gets a fresh login
    test.beforeEach(async ({ page }) => {
        const login = new LoginPage(page);
        const Com_Meth = new Common_Meth(page);
        

        await login.goto();
        await login.login('ADMIN1', 'Password@123');
        await Com_Meth.popup('Login', 'Login Successful');
    });

    // ✅ Test 1: Verify login
    test('login screen', async ({ page }) => {
        await Com_Meth.URLCheck('/notification-manager-dashboard');
    });

    // ✅ Test 2: Dashboard URL check
    test('Ntf_Dashboard', async ({ page }) => {
        const Ntf_Dash = new Ntf_Dashboard(page);
        //await Ntf_Dash.verifyDashboardLoaded(); // verify something on dashboard
        await Ntf_Dash.Dropdown();
    });

    // ✅ Test 3: Navigate to Email Theme
    test('Menu', async ({ page }) => {
        const Menu = new Menus(page);
        await Menu.clickNotificationManagement();
        await Menu.clickEmailTheme();
    });

    test('Email theme', async({page}) => {

    });

});