package segona_classe;

public class exercici_return_01 {

    static float getAverage(float[] temperatures){
        float sum = 0;
        for (float temperature : temperatures) {
            sum = sum + temperature;
        }
        return sum / temperatures.length;
    }

    static void main() {
        float average = getAverage(new float[]{4, 3, 6, 8, 10});
        System.out.println("La mitjana de las temperatures és: " + average);
    }
}
