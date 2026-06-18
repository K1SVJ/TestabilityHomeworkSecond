public class BmiService {
    public int calculate(double weightKg, double heightMeters){
        return (int) ( weightKg / (heightMeters*heightMeters));
    }
}
