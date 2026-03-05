package selenium.utils;

import selenium.models.VesselData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;

public class DataHandler {
    public static void saveVesselData(VesselData data) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter("vessel_output.json")) {
            gson.toJson(data, writer);
            System.out.println("Vessel Data saved for Appium: " + data.getVcn());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
