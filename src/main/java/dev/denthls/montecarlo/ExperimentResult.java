package dev.denthls.montecarlo;

public class ExperimentResult {
    private final int n;
    private final double approxArea;
    private final double errorPercent;
    private final long durationMs;

    public ExperimentResult(int n, double approxArea, double errorPercent, long durationMs) {
        this.n = n;
        this.approxArea = approxArea;
        this.errorPercent = errorPercent;
        this.durationMs = durationMs;
    }

    public int getN() { return n; }
    public double getApproxArea() { return approxArea; }
    public double getErrorPercent() { return errorPercent; }
    public long getDurationMs() { return durationMs; }
}