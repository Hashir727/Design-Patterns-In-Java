package Facade;

// Provides a simplified interface to a complex system;
public class ComputerFacade {
    private CPU cpu = new CPU();
    private HardDisk disk = new HardDisk();
    private Memory memory = new Memory();

    public void startComputer() {
        cpu.start();
        disk.read();
        memory.load();
    }


}
