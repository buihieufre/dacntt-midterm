package BuilderPattern;

public class GamingPCBuilder implements PCBuilder {
    private final PC pc;

    public GamingPCBuilder() {
        pc = new PC();
    }

    @Override
    public void buildCPU() {
        pc.setCpu("Intel Core i9-14900K");
    }

    @Override
    public void buildGPU() {
        pc.setGpu("NVIDIA GeForce RTX 4090");
    }

    @Override
    public void buildRAM() {
        pc.setRam("64GB DDR5");
    }

    @Override
    public void buildStorage() {
        pc.setStorage("2TB NVMe SSD");
    }

    @Override
    public void buildPSU() {
        pc.setPsu("1000W Platinum PSU");
    }

    @Override
    public void buildCase() {
        pc.setCaseType("Full Tower RGB Case");
    }

    @Override
    public PC getPC() {
        return pc;
    }
}

