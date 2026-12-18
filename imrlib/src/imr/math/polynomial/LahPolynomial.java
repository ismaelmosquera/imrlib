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
* LahPolynomial.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*/

package imr.math.polynomial;

import imr.math.LahNumber;

/**
* This class implements some functionallity related to Lah Polynomials. <p>
* This class uses assertions; to enable them you can use the '-ea' modifier when execute: <p>
* <code>java -ea MyApp</code>
* <p>
* @author Ismael Mosquera rivera.
*
*/
public final class LahPolynomial
{

/**
* Static method to compute the coefficients of a Lah polynomial for a given degree. <p>
* @param n
* An integer value equal or greater than 0.
* <p>
* @return Computed polynomial coeffs.
*
*/
public static double[] compute(int n)
{
assert(n >= 0): "LahPolynomial -> compute(...); Bad parameter; 'n' must be equal or greater than 0";
double[] p = new double[n+1];
p[0] = (n == 0) ? 1.0 : 0.0;
for(int k = 1; k <= n; k++)
{
p[k] = LahNumber.compute(n, k).doubleValue();
}
return p;
}

/**
* Static method to compute a Lah polynomial for a given degree and 'x' value. <p>
* @param n
* An integer value equal or greater than 0.
* <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed polynomial.
*
*/
public static double[] compute(int n, double x)
{
assert(n >= 0): "LahPolynomial -> compute(...): Bad parameter; 'n' must be equal or greater than 0";
double[] p = new double[n+1];
p[0] = (n == 0) ? 1.0 : 0.0;
for(int k = 1; k <= n; k++)
{
p[k] = LahNumber.compute(n, k).doubleValue() * Math.pow(x, k);
}
return p;
}

/**
* Static method to evaluate a Lah polynomial for a given degree an a concrete 'x' value. <p>
* @param n
* An integer value equal or greater than 0.
* <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed value.
*
*/
public static double evaluate(int n, double x)
{
return Stirling1stPolynomial.sum(compute(n, x));
}


// Private constructor so that this class cannot be instantiate
private LahPolynomial() {}

}

// END
