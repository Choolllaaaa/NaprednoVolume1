package BigComplex;
import java.util.Scanner;
import java.math.BigDecimal;

public class BigComplex {
    private BigDecimal real;
    private BigDecimal imaginary;

    public BigComplex(BigDecimal r, BigDecimal i){
        this.real = r;
        this.imaginary = i;
    }

    public BigComplex add(BigComplex complex){
        BigDecimal real = this.real.add(complex.real);
        BigDecimal imag = this.imaginary.add(complex.imaginary);
        return new BigComplex(real, imag);
    }
}
