package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AzlinkSystemData {

    private final double ram;
    private final double cpu;

    public AzlinkSystemData(double ram, double cpu) {
        this.ram = ram;
        this.cpu = cpu;
    }

    public double getRam() {
        return this.ram;
    }

    public double getCpu() {
        return this.cpu;
    }
}
