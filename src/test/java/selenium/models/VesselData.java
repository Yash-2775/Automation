package selenium.models;

public class VesselData {
    private String vcn;
    private String tug;
    private String pilot;
    private String pilotBoat;

    // Constructors
    public VesselData() {}

    public VesselData(String vcn, String tug, String pilot, String pilotBoat) {
        this.vcn = vcn;
        this.tug = tug;
        this.pilot = pilot;
        this.pilotBoat = pilotBoat;
    }

    // Getters and Setters
    public String getVcn() {
        return vcn;
    }

    public void setVcn(String vcn) {
        this.vcn = vcn;
    }

    public String getTug() {
        return tug;
    }

    public void setTug(String tug) {
        this.tug = tug;
    }

    public String getPilot() {
        return pilot;
    }

    public void setPilot(String pilot) {
        this.pilot = pilot;
    }

    public String getPilotBoat() {
        return pilotBoat;
    }

    public void setPilotBoat(String pilotBoat) {
        this.pilotBoat = pilotBoat;
    }

    @Override
    public String toString() {
        return "VesselData{" +
                "vcn='" + vcn + '\'' +
                ", tug='" + tug + '\'' +
                ", pilot='" + pilot + '\'' +
                ", pilotBoat='" + pilotBoat + '\'' +
                '}';
    }
}
