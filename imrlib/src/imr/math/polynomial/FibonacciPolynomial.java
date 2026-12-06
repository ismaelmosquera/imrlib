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
* FibonacciPolynomial.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*/

package imr.math.polynomial;

import java.util.Arrays;

/**
* This class implements some functionallity related to Fibonacci polynomials. <p>
* Such a polynomials can be defined in terms of Fibonacci numbers, and they form a sequence of orthogonal polynomials. <p>
* That is, there are 0s in even/odd positions depending on the polynomial order.
* <p>
* @author Ismael Mosquera rivera
*
*/
public final class FibonacciPolynomial
{

/**
* Static method to compute the coefficients for a Fibonacci polynomial. <p>
* Take in account that the parameter 'n' is, actually, the size of the returned array so, the computed polynomial will be order n-1. <p>
* For n=0 and n=1 size=1 <p>
* @param n
* An integer value equal or greater than zero.
* <p>
* @return Computed polynomial as a double floating-point array.
*
*/
public static double[] compute(int n)
{
	if (n <= 0) return new double[]{0.0};
	if (n == 1) return new double[]{1.0};
	// Previous
	double[] p2 = new double[n];
	double[] p1 = new double[n];
	p1[0] = 1.0;
	// output polynomial
	double[] p = new double[n];
	double shiftedTerm = 0.0;
	for(int i = 2; i <= n; i++)
	{
		// fill with zeros; we alternate 0s in even/odd positions depending on the polynomial order
		Arrays.fill(p, 0.0);
		for(int j = 0; j < i; j++)
		{
			shiftedTerm = (j > 0) ? p1[j-1] : 0.0;
			p[j] = shiftedTerm + p2[j];
			}
			System.arraycopy(p1, 0, p2, 0, n);  // p1 = p2
			System.arraycopy(p, 0, p1, 0, n);  // p = p1
			}
			return p;  // computed polynomial
			}

/**
* Static method to compute a Fibonacci polynomial for a given 'x' value. <p>
* Take in account that the parameter 'n' is, actually, the size of the returned array so, the computed polynomial will be order n-1. <p>
* For n=0 and n=1 size=1 <p>
* @param n
* An integer value equal or greater than zero.
* <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed polynomial as a double floating-point array.
*
*/
public static double[] compute(int n, double x)
{
double[] coeffs = compute(n);
double[] powers = new double[coeffs.length];
powers[0] = 1.0;
for(int k = 1; k < powers.length; k++)
{
powers[k] = Math.pow(x, k);
}
double[] output = new double[coeffs.length];
for(int i = 0; i < output.length; i++)
{
output[i] = coeffs[i] * powers[i];
}
return output;
}

/**
* Static method to evaluate a Fibonacci polynomial for a given order and 'x' value. <p>
* Take in account that the parameter 'n' is, actually, the size of the polynomial so, the evaluated polynomial will be order n-1. <p>
* For n=0 and n=1 size=1 <p>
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
	if(n <= 0) return 0.0;
	if(n == 1) return 1.0;
	return x*evaluate(n-1, x) + evaluate(n-2, x);
}


// Private constructor so that this class cannot be instantiated
private FibonacciPolynomial() {}

}

// END
