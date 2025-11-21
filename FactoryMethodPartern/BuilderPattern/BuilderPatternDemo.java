package BuilderPattern;

public class BuilderPatternDemo {
    public static void main(String[] args) {
        PCBuilder builder = new GamingPCBuilder();
        PCDirector director = new PCDirector();
        director.setBuilder(builder);

        PC gamingPC = director.buildPC();

        System.out.println("Gaming PC Config:");
        System.out.println(gamingPC);
    }
}

