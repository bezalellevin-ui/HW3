package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays
	// only.
	private double[] poly;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.poly = new double[] { 0.0 };
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.poly = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int n = this.poly.length;
		int degree = 0;
		for (int i = 0; i < n; i++) {
			if (this.poly[i] != 0.0) {
				degree = i;
			}
		}
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		int degree = this.getDegree();
		if (n > degree) {
			return 0.0;
		}
		return this.poly[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		int degree = this.getDegree();
		if (n > degree) {
			double[] newPoly = new double[n + 1];
			for (int i = 0; i <= degree; i++) {
				newPoly[i] = this.poly[i];
			}
			newPoly[n] = c;
			this.poly = newPoly;
		} else {
			this.poly[n] = c;
		}

	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n = polynomial.getDegree() + 1;
		int m = this.getDegree() + 1;
		if (n < m) {
			double[] newPoly = new double[m];
			for (int i = 0; i < m; i++) {
				newPoly[i] = this.poly[i];
			}
			for (int i = 0; i < n; i++) {
				newPoly[i] += polynomial.getCoefficient(i);
			}
			return new Polynomial(newPoly);
		} else {
			double[] newPoly = new double[n];
			for (int i = 0; i < n; i++) {
				newPoly[i] = polynomial.getCoefficient(i);
			}
			for (int i = 0; i < m; i++) {
				newPoly[i] += this.poly[i];
			}
			return new Polynomial(newPoly);
		}

	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newPoly = new double[this.poly.length];
		for (int i = 0; i < this.poly.length; i++) {
			newPoly[i] = this.poly[i] * a;
		}
		return new Polynomial(newPoly);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double compute = 0.0;
		for (int i = 0; i < this.poly.length; i++) {
			compute += this.poly[i] * Math.pow(x, i);
		}
		return compute;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] newPoly = this.poly.clone();
		for (int i = 0; i < this.poly.length; i++) {
			newPoly[i] *= i;
		}
		for (int i = 1; i < this.poly.length; i++) {
			newPoly[i - 1] = newPoly[i];
		}
		newPoly[newPoly.length - 1] = 0.0;
		return new Polynomial(newPoly);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivation = this.getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		if (firstDerivation.computePolynomial(x) == 0.0 && secondDerivation.computePolynomial(x) != 0.0) {
			return true;
		}
		return false;
	}
}
