public class Calculator extends ScientificCalc{
    
    public int addition(int x, int y) {
        return x+y;
    }

    public float addition(float x, float y) {
        return x+y;
    }

    public double addition(double x, double y) {
        return x+y;
    }

    public Long addition(Long x, Long y) {
        return x+y;
    }

    @Override
    double percent(double a) {
        return a/100;
    }

    
}
