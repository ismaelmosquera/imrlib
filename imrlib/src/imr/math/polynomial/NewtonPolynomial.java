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
* NewtonPolynomial.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*/

package imr.math.polynomial;

import java.math.BigInteger;

/**
* This class implements the polynomial expansion for the Newton's binomial <code>(x + y)^n</code>. <p>
* Such expansion has the form: <p>
* <code>(x + y)^n = (n/m)x^(n-m)y^m m = 0, 1, 2 ... n</code>
* <p>
* where (n/m) is the combinatorial number and the other terms are powers for x and y respectibely. <p>
* This class uses assertions; to enable them you can use the '-ea' modifier when execute. <p>
* <code>java -ea MyApp</code>
* <p>
* @author Ismael Mosquera rivera
*
*/
public final class NewtonPolynomial
{

/**
* Static method to compute the n-th degree Newton's polynomial just for x = y = 1 <p>
* Actually, you'll get what's named a Pascal Triangle. <p>
* Such a structure is a palindrome; that is, its reflexion doesn't change the order for the coefficients, you'll get the same polynomial. <p>
* @param n
* An integer value equal or greater than 0
* <p>
* @return Computed polynomial coefficients.
*
*/
public static double[] compute(int n)
{
assert(n >= 0): "NewtonPolynomial -> compute(...): Bad parameter; 'n' must be equal or greater than 0";
BigInteger[] bc = BinomialCoefficient.compute(n);
double[] p = new double[bc.length];
for(int i = 0; i < p.length; i++) p[i] = bc[i].doubleValue();
return p;
}

/**
* Static method to get the polynomial expansion for Newton's binomials. <p>
* @param n
* An Integer value equal or greater than 0
* <p>
* @param x
* A double floating-point value.
* <p>
* @param y
* A double floating-point value.
* <p>
* @return Computed polynokial expansion.
*
*/
public static double[] compute(int n, double x, double y)
{
assert(n >= 0): "NewtonPolynomial -> compute(...): Bad parameter; 'n' must be equal or greater than 0";
double[] p = new double[n+1];
for(int m = 0; m <= n; m++)
{
p[m] = BinomialCoefficient.compute(n, m).doubleValue() * Math.pow(x, n-m) * Math.pow(y, m);
}
return p;
}

/**
* Static method to evaluate a Newton's polynomial for a given 'n' degree and a given x and y values. <p>
* Note that if x = y = 1 you'll get the value for <code>2^n</code> since (1 + 1)^n = 2^n <p>
* @param n
* An integer value equal or greater than 0
* <p>
* @param x
* A double floating-point value.
* <p>
* @param y
* A double floating-point value.
* <p>
* @return Computed value.
*
*/
public static double evaluate(int n, double x, double y)
{
return Stirling1stPolynomial.sum(compute(n, x, y));
}


// Private constructor so that this class cannot be instantiated
private NewtonPolynomial() {}

}

// END
