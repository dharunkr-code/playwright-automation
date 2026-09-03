// bringing something IN
const { expect } = require('@playwright/test');

class Menus {

    constructor(page) {
        this.page = page;

        this.Menucount = page.locator("//div[contains(@class, 'family')]");
        this.MenuContainer = page.locator("//div[contains(@class, 'menu-cont')]");
        
        // Dashboard
        this.dashboardIcon = page.locator("//span[text()='dashboard']");
        this.dashboard = page.locator("//span[text()='Dashboard']");

        //Notification manager
        // Customer Management
        this.customerManagementIcon = page.locator("//span[normalize-space()='switch_account']");
        this.customerManagement = page.locator("//span[normalize-space()='Customer Management']");

        // Customer Profile
        this.customerProfileIcon = page.locator("//span[@class='child-icon material-symbols-outlined icon-filled']");
        this.customerProfile = page.locator("//div[@class='child-name']");

        // Customer Notifications
        this.customerNotificationIcon = page.locator("//span[normalize-space()='record_voice_over']");
        this.customerNotification = page.locator("//div[normalize-space()='Customer Notifications']");

        // Notification Configuration
        this.notificationConfigIcon = page.locator("//span[normalize-space()='notification_settings']");
        this.notificationConfig = page.locator("//span[text()='Notification Configuration']");

        // Email Theme
        this.emailThemeIcon = page.locator("//span[normalize-space()='mail_asterisk']");
        this.emailTheme = page.locator("//div[normalize-space()='Email Theme']");

        // Notification Control
        this.notificationControlIcon = page.locator(
        "//span[@class='child-icon material-symbols-outlined icon-filled'][normalize-space()='notification_settings']"
        );
        this.notificationControl = page.locator("//div[normalize-space()='Notification Control']");

        // Notification Template
        this.notificationTemplateIcon = page.locator("//span[normalize-space()='notification_add']");
        this.notificationTemplate = page.locator("//div[normalize-space()='Notification Template']");

        // Special Day
        this.specialDayIcon = page.locator("//span[text()='celebration']");
        this.specialDay = page.locator("//div[text()='Special Day']");


        //ADMIN
        this.Usermanagement_menu = page.getByText('User Management');

        this.userManagementIcon = page.locator("//span[@data-testid='user-management-icon']");

        this.User_Management =
            page.locator("//span[normalize-space()='User Management']");

        this.User_icon =
            page.locator("//span[normalize-space()='account_circle']");

        this.User =
            page.locator("//span[text()=' account_circle ']/following-sibling::div[@data-testid='users-child']");

        this.Role_icon =
            page.locator("//span[normalize-space()='user_attributes']");

        this.Role =
            page.locator("//div[normalize-space()='Roles']");

        this.AppConfiguration_icon =
            page.locator("//span[normalize-space()='notification_settings']");

        this.AppConfiguration =
            page.locator("//span[normalize-space()='App Configuration']");

        this.AppProperties_icon =
            page.locator("//span[normalize-space()='group']");

        this.AppProperties =
            page.locator("//div[normalize-space()='App Properties']");

        this.EmailConfiguration_icon =
            page.locator("//span[normalize-space()='stacked_email']");

        this.EmailConfiguration =
            page.locator("//div[normalize-space()='Email Configuration']");

        this.SMSConfiguration_icon =
            page.locator("//div[@class='family ng-star-inserted']//div[3]//span[1]");

        this.SMSConfiguration =
            page.locator("//div[normalize-space()='Sms Configuration']");

        this.WhatsappConfiguration_icon =
            page.locator("//div[@class='child ng-star-inserted']//span[@class='child-icon material-symbols-outlined icon-filled'][normalize-space()='chat']");

        this.WhatsappConfiguration =
            page.locator("//div[normalize-space()='WhatsApp Configuration']");

        this.SecurityParameter_icon =
            page.locator("//span[normalize-space()='security']");

        this.SecurityParameter =
            page.locator("//div[normalize-space()='Security Parameter']");

        this.JobControl_icon =
            page.locator("//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='assignment_ind']");

        this.JobControl =
            page.locator("//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[5]//a[1]");
    

        //Campaign management


        
        // Profile
        this.profilePhoto = page.locator("//img[@alt='Profile']");
        this.profileName1 = page.locator("//span[normalize-space()='BUZZUSER1']");
        this.profileEmail1 = page.locator("//span[normalize-space()='buzzuser1@wecodee.com']");
        this.profileName2 = page.locator("//span[text()='BUZZUSER2']");
        this.profileEmail2 = page.locator("//span[normalize-space()='buzzuser2@wecodee.com']");
        this.profileEditIcon = page.locator("//i[normalize-space()='mode_edit']");
        this.signOutIcon = page.locator("//i[normalize-space()='logout']");
        this.signOut = page.locator("//span[normalize-space()='Sign Out']");
        }


    // MENU COUNT 
    async menuCount(expectedCount) {
    await expect(this.menus).toHaveCount(expectedCount);
    }

    // DASHBOARD 
    async clickDashboard() {
    await expect.soft(this.dashboardIcon, "Dashboard icon is not visible").toBeVisible();
    await expect(this.dashboard, "Dashboard menu is not visible").toBeVisible();
    await this.dashboard.click();
    await expect(this.page).toHaveURL(/dashboard-notification/);
    }

    // NOTIFICATION MANAGEMENT 
    async clickNotificationManagement() {
    await expect.soft(this.customerManagementIcon, "Customer Management icon is not visible").toBeVisible();
    await expect(this.customerManagement, "Customer Management menu is not visible").toBeVisible();
    await this.customerManagement.click();
    }

    // CUSTOMER PROFILE 
    async clickCustomerProfile() {
    await expect.soft(this.customerProfileIcon, "Customer Profile icon is not visible").toBeVisible();
    await expect(this.customerProfile, "Customer Profile menu is not visible").toBeVisible();
    await this.customerProfile.click();
    await expect(this.page).toHaveURL(/customer-profiles\/list/);
    }

    // NOTIFICATION CONFIGURATION 
    async clickNotificationConfiguration() {
    await expect.soft(this.notificationConfigIcon, "Notification Configuration icon is not visible").toBeVisible();
    await expect(this.notificationConfig, "Notification Configuration menu is not visible").toBeVisible();
    await this.notificationConfig.click();
    }

    // EMAIL THEME 
    async clickEmailTheme() {
    await expect.soft(this.emailThemeIcon, "Email Theme icon is not visible").toBeVisible();
    await expect(this.emailTheme, "Email Theme menu is not visible").toBeVisible();
    await this.emailTheme.click();
    await expect(this.page).toHaveURL('/email-theme/list');
    }

    // NOTIFICATION CONTROL 
    async clickNotificationControl() {
    await expect.soft(this.notificationControlIcon, "Notification Control icon is not visible").toBeVisible(); 
    await expect(this.notificationControl, "Notification Control menu is not visible").toBeVisible();
    await this.notificationControl.click();
    await expect(this.page).toHaveURL(/notification-control\/list/);
    }

    // NOTIFICATION TEMPLATE 
    async clickNotificationTemplate() {
    await expect.soft(this.notificationTemplateIcon, "Notification Template icon is not visible").toBeVisible();
    await expect(this.notificationTemplate, "Notification Template menu is not visible").toBeVisible();
    await this.notificationTemplate.click();
    await expect(this.page).toHaveURL(/notification-template\/list/);
    }

    // CUSTOMER NOTIFICATIONS 
    async clickCustomerNotifications() {
    await this.customerNotificationIcon.scrollIntoViewIfNeeded();
    await expect.soft(this.customerNotificationIcon, "Customer Notifications icon is not visible").toBeVisible();
    await expect(this.customerNotification, "Customer Notifications menu is not visible").toBeVisible();
    await this.customerNotification.click();
    await expect(this.page).toHaveURL(/customer-notifications\/list/);
    }

    // SPECIAL DAYS 
    async clickSpecialDays() {
    await this.specialDayIcon.scrollIntoViewIfNeeded();
    await expect.soft(this.specialDayIcon, "Special Day icon is not visible").toBeVisible();
    await expect(this.specialDay, "Special Day menu is not visible").toBeVisible();
    await this.specialDay.click();
    await expect(this.page).toHaveURL(/special-day/);
    }

    // CUSTOMER ACQUISITION 
    async clickCustomerAcquisition() {
    await expect.soft(this.customerAcquisitionIcon, "Customer Acquisition icon is not visible").toBeVisible();
    await expect(this.customerAcquisition, "Customer Acquisition menu is not visible").toBeVisible();
    await this.customerAcquisition.click();
    }

    // BULK UPLOAD 
    async clickBulkUpload() {
    await expect.soft(this.customerAcquisitionIcon, "Bulk Upload icon is not visible").toBeVisible();
    await expect(this.customerAcquisition, "Bulk Upload menu is not visible").toBeVisible();
    await this.customerAcquisition.click();
    await expect(this.page).toHaveURL(/bulk-upload\/list/);
    }

    //  CUSTOMER SOURCING 
    async clickCustomerSourcing() {
    await expect.soft(this.customerSourcingIcon, "Customer Sourcing icon is not visible").toBeVisible();
    await expect(this.customerSourcing, "Customer Sourcing menu is not visible").toBeVisible();
    await this.customerSourcing.click();
    await expect(this.page).toHaveURL(/customer-sourcing\/list/);
    }

    //  CUSTOMER JOURNEY 
    async clickCustomerJourney() {
    await expect.soft(this.customerJourneyIcon, "Customer Journey icon is not visible").toBeVisible();
    await expect(this.customerJourney, "Customer Journey menu is not visible").toBeVisible();
    await this.customerJourney.click();
    await expect(this.page).toHaveURL(/customer-journey\/list/);
    }

    //  REPORTS 
    async clickReports() {
    await expect.soft(this.reportsIcon, "Reports icon is not visible").toBeVisible();
    await expect(this.reports, "Reports menu is not visible").toBeVisible();
    await this.reports.click();
    }

    //  USER AUDIT 
    async clickUserAudit() {
    await expect.soft(this.userAuditIcon, "User Audit icon is not visible").toBeVisible();
    await expect(this.userAudit, "User Audit menu is not visible").toBeVisible();
    await this.userAudit.click();
    await expect(this.page).toHaveURL(/user-logs\/list/);
    }

    //  NOTIFICATION LOG 
    async clickNotificationLog() {
    await expect.soft(this.notificationLogIcon, "Notification Log icon is not visible").toBeVisible();
    await expect(this.notificationLog, "Notification Log menu is not visible").toBeVisible();
    await this.notificationLog.click();
    await expect(this.page).toHaveURL(/notification-logs\/list/);
    }

    //ADMIN
    //  USER MANAGEMENT 
   async clickUserManagement() {
    await expect(this.User_Management, "User Management menu is not visible").toBeVisible();
    await this.User_Management.click();
    //await expect(this.page).toHaveURL(/user-management\/list/);
}

    async Click_User() {
    await expect(this.User_icon).toBeVisible();
    await expect(this.User).toBeVisible();

    await this.User.click();

    //await expect(this.page).toHaveURL(/\/user-management\/users\/list/);
}

    async Click_Role() {
    await expect(this.Role_icon).toBeVisible();
    await expect(this.Role).toBeVisible();

    await this.Role.click();

    //await expect(this.page).toHaveURL(/\/user-management\/role\/list/);
}

    async Click_AppConfiguration() {
    await expect(this.AppConfiguration_icon).toBeVisible();
    await expect(this.AppConfiguration).toBeVisible();

    await this.AppConfiguration.click();
}

async Click_AppProperties() {
    await expect(this.AppProperties_icon).toBeVisible();
    await expect(this.AppProperties).toBeVisible();

    await this.AppProperties.click();

    //await expect(this.page).toHaveURL( /\/app-configuration\/app-properties\/list/);
}

    async Click_EmailConfiguration() {
    await expect(this.EmailConfiguration_icon).toBeVisible();
    await expect(this.EmailConfiguration).toBeVisible();

    await this.EmailConfiguration.click();

    // await expect(this.page).toHaveURL(
    //     /\/app-configuration\/email-configuration\/list/
    // );
}

    async Click_SMSConfiguration() {
    await expect(this.SMSConfiguration_icon).toBeVisible();
    await expect(this.SMSConfiguration).toBeVisible();

    await this.SMSConfiguration.click();

    // await expect(this.page).toHaveURL(
    //     /\/app-configuration\/sms-configuration\/list/
    // );
}

    async Click_WhatsappConfiguration() {
    await expect(this.WhatsappConfiguration_icon).toBeVisible();
    await expect(this.WhatsappConfiguration).toBeVisible();

    await this.WhatsappConfiguration.click();

    // await expect(this.page).toHaveURL(
    //     /\/whatsapp-configuration\/list/
    // );
}

    async Click_SecurityParameter() {
    await expect(this.SecurityParameter_icon).toBeVisible();
    await expect(this.SecurityParameter).toBeVisible();

    await this.SecurityParameter.click();

    // await expect(this.page).toHaveURL(
    //     /\/app-configuration\/security-parameter\/list/
    // );
}

    async Click_JobControl() {
    await expect(this.JobControl_icon).toBeVisible();
    await expect(this.JobControl).toBeVisible();

    await this.JobControl.click();

    // await expect(this.page).toHaveURL(
    //     /\/app-configuration\/job-control\/list/
    // );
}

    //  ABOUT US 
    async clickAboutUs() {
    await this.aboutUs.scrollIntoViewIfNeeded();
    await expect(this.aboutUs, "About Us menu is not visible").toBeVisible();
    await this.aboutUs.click();
    await expect(this.page).toHaveURL(/about-us/);
    }

    //  PROFILE MENU (USER 1) 
    async verifyProfileMenuUser1() {
    await expect.soft(this.profilePhoto, "Profile photo is not visible").toBeVisible();
    await expect.soft(this.profileName1, "Profile name (User1) is not visible").toBeVisible();
    await expect.soft(this.profileEmail1, "Profile email (User1) is not visible").toBeVisible();
    await expect.soft(this.profileEditIcon, "Profile edit icon is not visible").toBeVisible();
    }

    //  PROFILE MENU (USER 2) 
    async verifyProfileMenuUser2() {
    await expect.soft(this.profilePhoto, "Profile photo is not visible").toBeVisible();
    await expect.soft(this.profileName2, "Profile name (User2) is not visible").toBeVisible();
    await expect.soft(this.profileEmail2, "Profile email (User2) is not visible").toBeVisible();
    await expect.soft(this.profileEditIcon, "Profile edit icon is not visible").toBeVisible();
    }

    //  PROFILE EDIT 
    async clickProfileEditIcon() {
    await expect(this.profileEditIcon, "Profile Edit icon is not visible").toBeVisible();
    await this.profileEditIcon.click();
    }

    //  SIGN OUT 
    async clickSignOut() {
    await expect.soft(this.signOutIcon, "Sign out icon is not visible").toBeVisible();
    await expect(this.signOut, "Sign out button is not visible").toBeVisible();
    await this.signOut.click();
    }

}
// sending something OUT
module.exports = { Menus };