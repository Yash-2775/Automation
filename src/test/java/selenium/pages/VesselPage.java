package selenium.pages;

import selenium.models.VesselData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import selenium.utils.WaitUtils;

public class VesselPage {
    private WebDriver driver;
    private WaitUtils waitUtils;

    // Navigation Locators
    private By operationsMenu = By
            .xpath("//a[@title='Operations'] | //*[contains(text(), 'Operations')] | //span[text()='Operations']");
    private By marineOperationDashboard = By
            .xpath("//a[@title='Marine Operation Dashboard'] | //*[contains(text(), 'Marine Operation Dashboard')]");

    private By arrivalTab = By.xpath("//*[contains(text(), 'Arrival')]");
    private By displayBtn = By.xpath("//button[@title='Display']");

    // Grid Locators
    private By vcnColumn = By.xpath(
            "//table[.//thead//th[contains(., 'VCN')]]//tbody//tr//td[3] | //div[contains(@class, 'table-responsive')]//table//tbody//tr//td[3] | //table[@id='vesselGrid']//tbody//tr//td[3]");
    private By editBtn = By.xpath(
            "//table//tbody//tr[1]//button[@title='Edit' or contains(@class,'edit') or contains(.,'Edit')] | //table//tbody//tr[1]//a[@title='Edit' or contains(@class,'edit') or contains(.,'Edit')] | //table//tbody//tr[1]//i[contains(@class, 'fa-edit') or contains(@class, 'edit')]/..");
    private By vcnSearchField = By.xpath(
            "//*[contains(text(), 'VCN:')]/following::input[1] | //label[contains(text(), 'VCN')]/following::input[1] | //input[contains(@ng-model, 'vcn') or contains(@ng-model, 'Vcn') or contains(@name, 'vcn')]");
    private By addVesselBtn = By.xpath("//button[@title='Add Vessel Shift']");
    private By vcnField = By.name("vcn");

    // Inline Edit Dropdowns and Fields
    private By berthStatusDropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[10]//select");
    private By pilot1Dropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[11]//select");
    private By pilotBoatDropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[12]//select");
    private By tug1Dropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[13]//select");
    private By tug2Dropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[14]//select");
    private By tug3Dropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[15]//select");
    private By mooringSupervisorDropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[17]//select");
    private By gangSizeInput = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[18]//input");
    private By vhfChannelsDropdown = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[19]//select");

    private By saveBtn = By.xpath(
            "//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[22]//button[@title='Save']");

    // Search and Grid
    private By firstRowPilot = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[11]");
    private By firstRowPilotBoat = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[12]");
    private By firstRowTug = By
            .xpath("//div[@id='ArriavalTab']//table[contains(@class,'tableBay')]//tbody//tr[1]//td[13]");

    public VesselPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void navigateToMarineOperationDashboard() {
        // Adding initial wait to ensure post-login loading is complete
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
        }

        // Click on the 'Operations' menu in the left panel using JS to bypass overlays
        WebElement opsElement = waitUtils.waitForElementPresence(operationsMenu);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                opsElement);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", opsElement);

        // Wait for the submenu animation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        // Wait and click on the 'Marine Operation Dashboard' link using JS
        WebElement dashElement = waitUtils.waitForElementPresence(marineOperationDashboard);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                dashElement);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", dashElement);

        // Wait for dashboard to render
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
        }
    }

    public void clickArrivalTab() {
        waitUtils.waitForElementClickable(arrivalTab).click();
    }

    public void clickDisplay() {
        WebElement displayElement = waitUtils.waitForElementClickable(displayBtn);
        try {
            displayElement.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            System.out.println("Display button click intercepted by overlay, using JavascriptExecutor.");
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", displayElement);
        }
    }

    public String getRandomVcnFromGrid() {
        int attempts = 0;
        while (attempts < 3) {
            try {
                // Wait for the grid to populate or stabilize after clicking 'Display'
                Thread.sleep(3000);

                java.util.List<WebElement> elements = driver.findElements(vcnColumn);

                // Filter out any empty cells (in case the table renders blank rows)
                java.util.List<String> validVcns = new java.util.ArrayList<>();
                for (WebElement el : elements) {
                    try {
                        String text = el.getText().trim();
                        if (!text.isEmpty()) {
                            validVcns.add(text);
                        }
                    } catch (org.openqa.selenium.StaleElementReferenceException innerE) {
                        // Element became stale right during getText, throw to outer catch to retry
                        // whole block
                        throw innerE;
                    }
                }

                if (validVcns.isEmpty()) {
                    // Try waiting a bit more on the first missing attempt
                    if (attempts < 2) {
                        attempts++;
                        continue;
                    }
                    throw new RuntimeException(
                            "No VCNs found in the grid! Check if data loaded properly or locator (//table//tr/td[3]) is correct.");
                }
                int randomIndex = new java.util.Random().nextInt(validVcns.size());
                return validVcns.get(randomIndex);

            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("Caught StaleElementReferenceException... Retrying extraction...");
                attempts++;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        throw new RuntimeException(
                "Failed to get VCN from Grid after 3 retries due to StaleElementReferenceException.");
    }

    public void searchByVcn(String vcn) {
        WebElement search = waitUtils.waitForElementVisible(vcnSearchField);
        search.clear();
        search.sendKeys(vcn);

        // Wait for the dropdown suggestion overlay to appear and click the specific VCN
        By suggestionLocator = By
                .xpath("//div[contains(@class, 'autocomplete') or contains(@class, 'dropdown')]//*[contains(text(), '"
                        + vcn + "')] | //*[contains(@class, 'typeahead')]//*[contains(text(), '" + vcn
                        + "')] | //li//*[contains(text(), '" + vcn + "')] | //li[contains(text(), '" + vcn + "')]");

        try {
            WebElement suggestion = waitUtils.waitForElementClickable(suggestionLocator);
            suggestion.click();
            // Wait a moment for the input field to register the selection and dropdown to
            // disappear
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Suggestion dropdown not found or not clickable for VCN: " + vcn
                    + ". Proceeding to click Display directly.");
        }

        clickDisplay();
    }

    public void clickAddVessel() {
        waitUtils.waitForElementClickable(addVesselBtn).click();
    }

    public void enterVcn(String vcn) {
        waitUtils.waitForElementVisible(vcnField).sendKeys(vcn);
    }

    public void selectFromDropdown(By locator, String visibleText) {
        WebElement element = waitUtils.waitForElementVisible(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'});", element);
        Select select = new Select(element);
        try {
            select.selectByVisibleText(visibleText);
        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.out.println("Could not perfectly match '" + visibleText + "'. Trying partial match or index 1.");
            // Fallback to picking the first valid option if exact text isn't found
            if (select.getOptions().size() > 1) {
                select.selectByIndex(1);
            }
        }
    }

    public void selectRandomFromDropdown(By locator) {
        WebElement element = waitUtils.waitForElementVisible(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'});", element);
        Select select = new Select(element);
        java.util.List<WebElement> options = select.getOptions();

        java.util.List<Integer> validIndices = new java.util.ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            String text = options.get(i).getText().trim();
            if (!text.isEmpty() && !text.equalsIgnoreCase("Select") && !text.equals("0")) {
                validIndices.add(i);
            }
        }

        while (!validIndices.isEmpty()) {
            int randomPos = new java.util.Random().nextInt(validIndices.size());
            int randomIndex = validIndices.get(randomPos);
            select.selectByIndex(randomIndex);

            try {
                Thread.sleep(700);
            } catch (Exception ignored) {
            } // wait to let popup render if any

            java.util.List<WebElement> popups = driver
                    .findElements(By.xpath("//div[contains(@class, 'alertShowMsg')]"));
            boolean popupFound = false;
            for (WebElement popup : popups) {
                if (popup.isDisplayed()) {
                    popupFound = true;
                    // clear the popup
                    java.util.List<WebElement> btns = popup.findElements(By.xpath(".//button"));
                    for (WebElement btn : btns) {
                        try {
                            if (btn.isDisplayed()) {
                                btn.click();
                                break;
                            }
                        } catch (Exception ignored) {
                        }
                    }
                    try {
                        Thread.sleep(500);
                    } catch (Exception ignored) {
                    } // wait for close
                }
            }

            if (popupFound) {
                System.out.println("Resource alert popup appeared for index " + randomIndex + ". Trying another.");
                validIndices.remove((Integer) randomIndex);
            } else {
                return; // Selection successful
            }
        }

        // Fallback
        if (options.size() > 1 && validIndices.isEmpty()) {
            select.selectByIndex(1);
            try {
                Thread.sleep(700);
            } catch (Exception ignored) {
            }
            // ensure popup is cleared here too just in case
            java.util.List<WebElement> popups = driver
                    .findElements(By.xpath("//div[contains(@class, 'alertShowMsg')]"));
            for (WebElement popup : popups) {
                if (popup.isDisplayed()) {
                    java.util.List<WebElement> btns = popup.findElements(By.xpath(".//button"));
                    for (WebElement btn : btns) {
                        try {
                            if (btn.isDisplayed()) {
                                btn.click();
                                break;
                            }
                        } catch (Exception ignored) {
                        }
                    }
                }
            }
        }
    }

    public void fillRandomInlineEditDetails() {
        // Randomly Select from Dropdowns
        selectRandomFromDropdown(berthStatusDropdown);
        selectRandomFromDropdown(pilot1Dropdown);
        selectRandomFromDropdown(pilotBoatDropdown);
        selectRandomFromDropdown(tug1Dropdown);
        selectRandomFromDropdown(tug2Dropdown);
        selectRandomFromDropdown(tug3Dropdown);

        // Mooring Supervisor (Forman 01 or 02)
        String[] mooringOptions = { "Mooring Forman 01", "Mooring Forman 02" };
        String mooring = mooringOptions[new java.util.Random().nextInt(mooringOptions.length)];
        selectFromDropdown(mooringSupervisorDropdown, mooring);
        try {
            Thread.sleep(600);
        } catch (Exception ignored) {
        }
        java.util.List<WebElement> popups = driver.findElements(By.xpath("//div[contains(@class, 'alertShowMsg')]"));
        boolean popupFound = false;
        for (WebElement popup : popups) {
            if (popup.isDisplayed()) {
                popupFound = true;
                java.util.List<WebElement> btns = popup.findElements(By.xpath(".//button"));
                for (WebElement btn : btns) {
                    try {
                        if (btn.isDisplayed()) {
                            btn.click();
                            break;
                        }
                    } catch (Exception ignored) {
                    }
                }
                try {
                    Thread.sleep(500);
                } catch (Exception ignored) {
                }
            }
        }
        if (popupFound) {
            String alternateMooring = mooring.equals("Mooring Forman 01") ? "Mooring Forman 02" : "Mooring Forman 01";
            selectFromDropdown(mooringSupervisorDropdown, alternateMooring);
            try {
                Thread.sleep(600);
            } catch (Exception ignored) {
            }
            popups = driver.findElements(By.xpath("//div[contains(@class, 'alertShowMsg')]"));
            for (WebElement popup : popups) {
                if (popup.isDisplayed()) {
                    java.util.List<WebElement> btns = popup.findElements(By.xpath(".//button"));
                    for (WebElement btn : btns) {
                        try {
                            if (btn.isDisplayed()) {
                                btn.click();
                                break;
                            }
                        } catch (Exception ignored) {
                        }
                    }
                    try {
                        Thread.sleep(500);
                    } catch (Exception ignored) {
                    }
                }
            }
        }

        // Gang Size
        String[] gangOptions = { "1+10", "1+8", "2+10" };
        String gang = gangOptions[new java.util.Random().nextInt(gangOptions.length)];
        WebElement gangInput = waitUtils.waitForElementVisible(gangSizeInput);
        gangInput.clear();
        gangInput.sendKeys(gang);

        // VHF Channels
        selectRandomFromDropdown(vhfChannelsDropdown);
    }

    public void clickSave() {
        waitUtils.waitForElementClickable(saveBtn).click();
    }

    public void editVessel() {
        // Wait for the grid to finish filtering to a single row
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }

        // Locate the Edit button strictly on the first visible row of the data grid
        WebElement editButton = waitUtils.waitForElementPresence(editBtn);

        // Scroll the specific button into view perfectly
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'});", editButton);

        try {
            Thread.sleep(1500); // Wait for the scroll animation to finish
        } catch (InterruptedException e) {
        }

        // Click the Edit button using JS to bypass overlays
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", editButton);

        // Wait for the Edit modal or page to fully render before moving on
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }

        // Dump the page source so we can inspect the exact HTML of the edit mode form
        try {
            java.nio.file.Files.writeString(java.nio.file.Paths.get("target/edit_mode_source.html"),
                    driver.getPageSource());
        } catch (java.io.IOException e) {
            System.out.println("Could not save page source: " + e.getMessage());
        }
    }

    public VesselData getVesselDataFromGrid() {
        VesselData data = new VesselData();
        data.setTug(waitUtils.waitForElementVisible(firstRowTug).getText().trim());
        data.setPilot(waitUtils.waitForElementVisible(firstRowPilot).getText().trim());
        data.setPilotBoat(waitUtils.waitForElementVisible(firstRowPilotBoat).getText().trim());
        return data;
    }
}
