package BuilderPattern;

public class PCDirector {
    private PCBuilder builder;

    public void setBuilder(PCBuilder builder) {
        this.builder = builder;
    }

    public PC buildPC() {
        if (builder == null) {
            throw new IllegalStateException("PCBuilder is not set");
        }
        builder.buildCPU();
        builder.buildGPU();
        builder.buildRAM();
        builder.buildStorage();
        builder.buildPSU();
        builder.buildCase();
        return builder.getPC();
    }
}

