// Pages/BasePage.js
// =====================================================
// WHAT GOES HERE?
// ONLY shared/reusable methods used across multiple pages
//
// SELENIUM EQUIVALENT:
// Common_Methods.java or shared utilities in Base.java
//
// WHAT DOES NOT GO HERE?
// ❌ Browser launch → playwright.config.ts
// ❌ Login setup    → fixtures/baseFixture.js
// ❌ URL / creds    → testData.json
// =====================================================

const { expect } =  require('@playwright/test');

class BasePage {

  /**
   * SELENIUM  → public class Base { WebDriver driver; }
   * PLAYWRIGHT→ class BasePage { constructor(page) }
   *
   * All POM classes extend this BasePage
   * So every page gets these shared methods automatically
   */
  constructor(page) {
    this.page = page;
  }

  // ── Shared Utility Methods ─────────────────────────

  /**
   * Wait for element to be visible
   * SELENIUM  → wait.until(ExpectedConditions.visibilityOf(element))
   * PLAYWRIGHT→ await element.waitFor({ state: 'visible' })
   */
  async waitForVisible(locator, timeout = 10000) {
    await locator.waitFor({ state: 'visible', timeout });
  }

  /**
   * Click an element
   * SELENIUM  → element.click()
   * PLAYWRIGHT→ await locator.click()
   */
  async click(locator) {
    await this.waitForVisible(locator);
    await locator.click();
  }

  /**
   * Fill a text field
   * SELENIUM  → element.clear(); element.sendKeys(text)
   * PLAYWRIGHT→ await locator.clear(); await locator.fill(text)
   */
  async fill(locator, text) {
    await locator.clear();
    await locator.fill(text);
  }

  /**
   * Assert element is visible
   * SELENIUM  → Assert.assertTrue(element.isDisplayed(), "msg")
   * PLAYWRIGHT→ await expect(locator).toBeVisible()
   */
  async assertVisible(locator, message) {
    await expect(locator).toBeVisible({ message });
  }

  /**
   * Navigate to URL
   * SELENIUM  → driver.get(url)
   * PLAYWRIGHT→ await page.goto(url)
   */
  async navigateTo(url) {
    await this.page.goto(url);
  }

  /**
   * Get page title
   * SELENIUM  → driver.getTitle()
   * PLAYWRIGHT→ await page.title()
   */
  async getTitle() {
    return await this.page.title();
  }
}

module.exports = { BasePage };