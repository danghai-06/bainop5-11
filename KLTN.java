public class KLTN <T,V>{
    T Student;
    V Advisor;
    private String name ;
    public KLTN(T Student, V Advisor, String name){
        this.Student=Student;
        this.Advisor=Advisor;
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "KLTN{" +
                "Student=" + Student +
                ", Advisor=" + Advisor +
                ", name='" + name + '\'' +
                '}';
    }
}
