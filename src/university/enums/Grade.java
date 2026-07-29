package university.enums;

public enum Grade {
    A(4.0),
    B(3.0),
    C(2.0),
    D(1.0),
    F(0.0),
    NA(-1.0);

    private final double points;

    Grade(double points) {
        this.points = points;
    }

    public double getPoints() {
        return points;
    }

    /**
     * NA означає, що оцінка ще не виставлена і не враховується у GPA.
     */
    public boolean isGraded() {
        return this != NA;
    }
}
