package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[]{0.0};
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
		this.degree = coefficients.length - 1;
		while(this.degree > 0.0 && this.coefficients[this.degree] == 0.0) this.degree -= 1;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.degree)
			return 0.0;
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n < this.degree){
			this.coefficients[n] = c;
		}
		else if(n == this.degree){
			this.coefficients[n] = c;
			if (c == 0.0) while(this.degree > 0 && this.coefficients[this.degree] == 0.0) this.degree -= 1;
		}
		else if(c != 0.0) {
			double[] new_coefficients = new double[n + 1];
			int idx = 0;
			while(idx <= this.degree) {
				new_coefficients[idx] = this.coefficients[idx];
				idx += 1;
			}
			while(idx < n){
				new_coefficients[idx] = 0.0;
				idx += 1;
			}
			new_coefficients[n] = c;
			this.coefficients = new_coefficients;
			this.degree = n;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n1 = this.degree; int n2 = polynomial.getDegree();
		int n = Math.max(n1, n2);
		int min = Math.min(n1, n2);
		double[] new_coefficients = new double[n + 1];
		int idx = 0;
		while (idx <= min){
			new_coefficients[idx] = this.coefficients[idx] + polynomial.getCoefficient(idx);
			idx += 1;
		}
		while (idx <= n1){
			new_coefficients[idx] = this.coefficients[idx];
			idx += 1;
		}
		while (idx <= n2){
			new_coefficients[idx] = polynomial.getCoefficient(idx);
			idx += 1;
		}
		Polynomial new_p = new Polynomial(new_coefficients);
		return new_p;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] new_coefficients = new double[this.degree + 1];
		for(int n=0; n <= this.degree; n++){
			new_coefficients[n] = a * this.coefficients[n];
		}
		return new Polynomial(new_coefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for(int n=0; n <= this.degree; n++){
			sum += this.coefficients[n] * Math.pow(x, n);
		} 
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.degree < 1 ) return new Polynomial();

		double[] new_coefficients = new double[this.degree];
		for(int n=1; n <= this.degree; n++){
			new_coefficients[n-1] = n*this.coefficients[n];
		}
		return new Polynomial(new_coefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial d1 = this.getFirstDerivation();
		Polynomial d2 = d1.getFirstDerivation();

		return d1.computePolynomial(x) == 0.0 && d2.computePolynomial(x) != 0.0;
	}

	@Override
	public String toString(){
		String str = "";
		int n = 0;
		boolean first = true;
		while(n <= this.degree){
			if (this.coefficients[n] != 0){
				if (first) {
					str += this.coefficients[n];
					if (n != 0) str += "x^" + n;
					first = false; 
				}
				else{

					str += " + " + this.coefficients[n] + "x^" + n;
				}
			}
			n+=1;
		}
		if(str == "") return "0";
		return str;
	}

	public static void main(String[] args){
		Polynomial p = new Polynomial(new double[]{1.0,0});
		Polynomial p1 = new Polynomial();
		Polynomial p2 = new Polynomial(new double[]{6.0, -5.0, 1.0});
		System.out.println(p);
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p2.getFirstDerivation());
		System.out.println(p2.getFirstDerivation().getFirstDerivation());
		System.out.println(p2.isExtrema(2.5));

	}
}
