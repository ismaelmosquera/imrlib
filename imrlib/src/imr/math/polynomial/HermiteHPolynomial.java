/*
 * Copyright (c) 2026 Ismael Mosquera Rivera
 *
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 *
 */

/*
* HermiteHPolynomial.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*/

package imr.math.polynomial;

/**
* This class implements some functionallity related to Hermite-H polynomials. <p>
* This kind of polynomials are used in physics and form an orthogonal polynomial sequence. <p>
* This class uses assertions; you can enable them using the '-ea' modifier when execute: <p>
* <code>java -ea MyApp</code>
* <p>
* @author Ismael Mosquera rivera
*
*/
public final class HermiteHPolynomial
{

/**
* Static method to compute the HermiteH n-th polynomial coefficients. <p>
* @param n
* An integer value equal or greater than 0.
* <p>
* @return Computed polynomial.
*
*/
public static double[] compute(int n)
{
return compute(n, 1.0);
}

/**
* Static method to compute polynomial coefficients of a n-th degree HermiteH polynomials for a given 'x'. <p>
* @param n
* An integer value equal or greater than 0 to set the polynomial degree.
* <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed polynomial.
*
*/
public static double[] compute(int n, double x)
{
	assert(n >= 0): "HermiteHPolynomial -> compute(...): Bad parameter, 'n' must be equal or greater than 0";
	if(n == 0) return new double[]{1.0};
	if(n == 1) return new double[]{0.0, 2.0*x};
double[][] h = new double[n+1][];
h[0] = new double[]{1.0};
h[1] = new double[]{0.0, 2.0*x};
for(int k = 2; k <= n; k++)
{
	double[] p1 = Polynomial.mul(h[1], h[k-1]);
	double[] p2 = new double[]{2.0*(double)(k-1)};
	double[] p3 = Polynomial.mul(p2, h[k-2]);
	h[k] = Polynomial.sub(p1, p3);
}
return h[h.length-1];
	 		}

/**
* Static method to evaluate the n-th  degree of a HermiteH polynomial for a given 'x' point. <p>
* @param n
* An integer value equal or greater than zero.
* <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed value.
*
*/
public static double evaluate(int n, double x)
{
assert(n >= 0): "HermiteHPolynomial -> evaluate(...): Bad parameter, 'n' must be equal or greater than zero.";
if(n == 0) return 1.0;
if(n == 1) return 2.0*x;
return 2.0 * x * evaluate(n-1, x) - 2.0 * (n-1) * evaluate(n-2, x);
}


// Private constructor so that this class cannot be instantiated
private HermiteHPolynomial() {}

}

// END
