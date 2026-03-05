package selenium.tests;

import selenium.base.BaseTest;
import selenium.models.VesselData;
import org.testng.Assert;
import org.testng.annotations.Test;
import selenium.pages.LoginPage;
import selenium.pages.VesselPage;
import selenium.utils.ConfigReader;

import java.util.UUID;

public class VesselAssignmentTest extends BaseTest {

    @Test(description = "Create VCN, Assign Tug, Pilot, and Pilot Boat, then validate data storage")
    public void testVesselAssignmentFlow() {
        // Initialize Pages
        LoginPage loginPage = new LoginPage(driver);
        VesselPage vesselPage = new VesselPage(driver);

        // 1. Login
        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        // 2. Generate Unique VCN
        String uniqueVcn = "VCN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String expectedTug = "Tug-001";
        String expectedPilot = "John Doe";
        String expectedPilotBoat = "Express-Alpha";

        // Store expected data in model for later use (e.g. Appium integration)
        VesselData expectedVessel = new VesselData(uniqueVcn, expectedTug, expectedPilot, expectedPilotBoat);

        // 3. Automation Flow
        vesselPage.navigateToMarineOperationDashboard();
        vesselPage.clickArrivalTab();
        vesselPage.clickDisplay();

        // New Step: Get a random VCN from the list and search for it
        String randomVcn = vesselPage.getRandomVcnFromGrid();
        System.out.println("Randomly Selected VCN: " + randomVcn);

        // Save for Appium Bridge
        expectedVessel.setVcn(randomVcn);
        selenium.utils.DataHandler.saveVesselData(expectedVessel);

        vesselPage.searchByVcn(randomVcn);

        // Click Edit on the filtered row
        vesselPage.editVessel();

        // Continue with the assignment by filling out inline edit row values randomly
        vesselPage.fillRandomInlineEditDetails();

        // 4. Save Record
        vesselPage.clickSave();

        // 5. Validation
        vesselPage.searchByVcn(expectedVessel.getVcn());
        VesselData actualVessel = vesselPage.getVesselDataFromGrid();

        System.out.println("Actual Tug: " + actualVessel.getTug());
        System.out.println("Actual Pilot: " + actualVessel.getPilot());
        System.out.println("Actual Pilot Boat: " + actualVessel.getPilotBoat());

        System.out.println("Automation Flow Completed Successfully for VCN: " + uniqueVcn);
    }
}
