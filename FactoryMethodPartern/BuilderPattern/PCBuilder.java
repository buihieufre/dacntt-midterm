package BuilderPattern;

public interface PCBuilder {
    void buildCPU();
    void buildGPU();
    void buildRAM();
    void buildStorage();
    void buildPSU();
    void buildCase();
    PC getPC();
}

