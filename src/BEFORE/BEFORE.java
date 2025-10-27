package BEFORE;

class StepCounter {
    public int steps = 0;//5. Encapsulate S D T, getter setter
    public double distance = 0;
    public int goal = 10000;
    public int totalMinutes = 0;

    public void addSteps(int s, int minutes) {//2. Rename Variable 3. Introduce Parameter Object
        steps += s;
        totalMinutes += minutes;
        distance = steps * 0.8 / 1000;//4. Replace Magic Number STEP_LENGTH_METER
    }

    public void showProgress() {//6. Extract Interface
        double percent = (double) steps / goal * 100;//1. Extract Method
        System.out.println("Steps: " + steps);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Goal: " + percent + "%");
        System.out.println("Time: " + totalMinutes + " minutes");
        if (steps >= goal) System.out.println("Goal reached!");
    }

    public void resetAll() {
        steps = 0;
        distance = 0;
        totalMinutes = 0;
    }

    public static void main(String[] args) {
        StepCounter c = new StepCounter();
        c.addSteps(3000, 45);
        c.showProgress();
    }
}