package AFTER;
/**
 * Kelas {@code StepCounter} digunakan untuk menghitung jumlah langkah,
 * jarak tempuh, dan waktu aktivitas berdasarkan data dari objek {@code Activity}.
 * Kelas ini juga menampilkan progres terhadap target langkah harian.
 */
class StepCounter implements ProgressDisplay {
    /** Panjang langkah dalam meter. */
    public static final double STEP_LENGTH_METER = 0.8;
    /** Total langkah yang sudah dicapai. */
    private int steps = 0;
    /** Total jarak yang sudah ditempuh dalam kilometer. */
    private double distance = 0;
    /** Target jumlah langkah harian. */
    public int goal = 10000;
    /** Total waktu aktivitas dalam menit. */
    private int totalMinutes = 0;

    /**
     * Menambahkan data langkah dan waktu dari suatu aktivitas.
     *
     * @param activity objek {@code Activity} yang berisi jumlah langkah dan durasi aktivitas.
     */
    public void addSteps(Activity activity) {
        this.setSteps(this.getSteps() + activity.steps());
        setTotalMinutes(getTotalMinutes() + activity.minutes());
        setDistance(this.getSteps() * STEP_LENGTH_METER / 1000);
    }

    /**
     * Menampilkan progres langkah, jarak, target, dan waktu di layar.
     */
    public void showProgress() {
        double percent = getProgress();
        System.out.println("Steps: " + getSteps());
        System.out.println("Distance: " + getDistance() + " km");
        System.out.println("Goal: " + percent + "%");
        System.out.println("Time: " + getTotalMinutes() + " minutes");
        System.out.printf("=== Tetap Semangat ===");
        if (getSteps() >= goal) System.out.println("Goal reached!");
    }

    /**
     * Menghitung persentase progres terhadap target langkah.
     *
     * @return persentase progres dalam bentuk double.
     */
    private double getProgress() {
        double percent = (double) getSteps() / goal * 100;
        return percent;
    }


    /**
     * Mereset seluruh data langkah, jarak, dan waktu ke nilai awal.
     */
    public void resetAll() {
        setSteps(0);
        setDistance(0);
        setTotalMinutes(0);
    }

    /**
     * Metode utama untuk menjalankan contoh program StepCounter.
     */
    public static void main(String[] args) {
        StepCounter c = new StepCounter();
        c.addSteps(new Activity(3000, 45));
        c.showProgress();
    }

    /** @return jumlah langkah yang sudah dicapai. */
    public int getSteps() {
        return steps;
    }

    /** @param steps jumlah langkah baru yang akan diset. */
    public void setSteps(int steps) {
        this.steps = steps;
    }

    /** @return jarak yang sudah ditempuh (km). */
    public double getDistance() {
        return distance;
    }

    /** @param distance jarak baru yang akan diset (km). */
    public void setDistance(double distance) {
        this.distance = distance;
    }


    /** @return total waktu aktivitas (menit). */
    public int getTotalMinutes() {
        return totalMinutes;
    }

    /** @param totalMinutes total waktu aktivitas baru (menit). */
    public void setTotalMinutes(int totalMinutes) {
        this.totalMinutes = totalMinutes;
    }
}

/**
 * public double hitungKalori() {
 *     return getSteps() * 0.04;
 *
 *     System.out.println("Calories burned: " + hitungKalori() + " kcal");
 * }
 */