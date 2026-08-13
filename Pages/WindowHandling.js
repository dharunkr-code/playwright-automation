class WindowHandling {
  constructor(context) {
    this.context = context;
    this.tabs = [];
    this.originalPage = null;
  }

  /**
   * Opens a new tab and navigates to the given URL.
   */
  async openNewTab(currentPage, url) {
    this.originalPage = currentPage;
    const newTab = await this.context.newPage();
    this.tabs.push(newTab);
    await newTab.goto(url);
    return newTab;
  }

  /**
   * Brings any given tab to focus.
   */
  async switchToTab(tabPage) {
    await tabPage.bringToFront();
    return tabPage;
  }

  /**
   * Switches back to the tab that was active before openNewTab() was first called.
   */
  async switchBack() {
    if (!this.originalPage) {
      throw new Error('No original page stored — did you call openNewTab() first?');
    }
    await this.originalPage.bringToFront();
    return this.originalPage;
  }

  /**
   * Get a previously opened tab by its index (0 = first tab opened, 1 = second, etc.)
   * and bring it to focus.
   */
  async switchToOpenedTab(index) {
    const tab = this.tabs[index];
    if (!tab) {
      throw new Error(`No tab found at index ${index}`);
    }
    await tab.bringToFront();
    return tab;
  }

  async closeTab(tabPage) {
    await tabPage.close();
    this.tabs = this.tabs.filter((t) => t !== tabPage);
  }
}

module.exports = { WindowHandling };