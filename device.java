public class Device {
    String name;
    double powerWatts; // power consumption in watts
    boolean isOn;

    public Device(String name, double power) {
        this.name = name;
        this.powerWatts = power;
        this.isOn = false;
    }

    public void togglePower() {
        isOn = !isOn;
    }

    public double getCurrentConsumption() {
        return isOn ? powerWatts : 0;
    }
}

public class EnergyMonitor {
    ArrayList<Device> devices = new ArrayList<>();

    public void addDevice(Device device) {
        devices.add(device);
    }

    public double getTotalConsumption() {
        return devices.stream().mapToDouble(Device::getCurrentConsumption).sum();
    }

    public static void main(String[] args) {
        EnergyMonitor monitor = new EnergyMonitor();
        monitor.addDevice(new Device("Lamp", 60));
        monitor.addDevice(new Device("Heater", 1500));

        monitor.devices.get(0).togglePower(); // Turn on lamp
        System.out.println("Total Consumption (Watts): " + monitor.getTotalConsumption());
    }
}
