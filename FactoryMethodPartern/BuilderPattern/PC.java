package BuilderPattern;

public class PC {
    private String cpu;
    private String gpu;
    private String ram;
    private String storage;
    private String psu;
    private String caseType;

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public void setPsu(String psu) {
        this.psu = psu;
    }

    public void setCaseType(String caseType) {
        this.caseType = caseType;
    }

    @Override
    public String toString() {
        return "PC{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", psu='" + psu + '\'' +
                ", caseType='" + caseType + '\'' +
                '}';
    }
}

