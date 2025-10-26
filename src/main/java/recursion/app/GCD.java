package recursion.app;

public final class GCD {
    private GCD() {}

    public static int gcd(int a, int b) {
        if (a <= 0 || b < 0) { 
            throw new IllegalArgumentException("a y b deben ser positivos y distintos de cero");
        }
        // opcional: normalizar (soporta si alguien pasa negativos por error)
        a = Math.abs(a);
        b = Math.abs(b);

        if (b == 0) return a; 
        return gcd(b, a % b);            
    }
}
