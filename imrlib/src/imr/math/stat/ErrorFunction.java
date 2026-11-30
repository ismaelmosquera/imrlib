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
* ErrorFunction.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*
*/

package imr.math.stat;

import imr.math.ComplexNumber;
import imr.math.Factorial;

/**
* This class implements some functionallity related to error function, also named the Gauss error function. <p>
* This implementation covers real and complex values for both error function <code>erf(x)</code> | <code>erf(z)</code> and its complementary ones <code>erfc(x)</code> | <code>erfc(z)</code> respectively. <p>
* The imaginary error function <code>erfi(z)</code> is also implemented.
* <p>
* @author Ismael Mosquera Rivera.
*
*/
public final class ErrorFunction
{

/**
* This static method computes the error function for real values. <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed result as a double floating-point value.
*
*/
public static double erf(double x)
{
double t = 2.0/Math.sqrt(Math.PI);
double sum = 0.0;
for(int n = 0; n < N; n++)
{
sum += (Math.pow(-1.0, n)*Math.pow(x, 2*n+1)) / (Factorial.compute(n)*(double)(2*n+1));
}
return t * sum;
}

/**
* This static method computes the complementary error function for real values. <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed result as a double floating-point value.
*
*/
public static double erfc(double x)
{
return 1.0 - erf(x);
}

/**
* This static method computes the imaginary error function for real values. <p>
* Despite of its name, this function can be also applied to real numbers. <p>
* @param x
* A double floating-point value.
* <p>
* @return Computed result as a double floating-point value.
*
*/
public static double erfi(double x)
{
double t = 2.0/Math.sqrt(Math.PI);
double sum = 0.0;
for(int n = 0; n < N; n++)
{
sum += Math.pow(x, 2*n+1) / (Factorial.compute(n)*(double)(2*n+1));
}
return t * sum;
}

/**
* This static method computes the error function for complex values. <p>
* @param z
* A complex number value.
* <p>
* @return Computed result as a complex number value.
*
*/
public static ComplexNumber erf(ComplexNumber z)
{
	ComplexNumber z0 = new ComplexNumber(2.0 / Math.sqrt(Math.PI), 0.0);
ComplexNumber _z = new ComplexNumber(-1.0, 0.0);
ComplexNumber sum = new ComplexNumber(0.0, 0.0);
for(int n = 0; n < N; n++)
{
	sum = sum.add(_z.pow(n).mul(z.pow(2*n+1)).div(new ComplexNumber(Factorial.compute(n)*(double)(2*n+1), 0.0)));
}
return z0.mul(sum);
}

/**
* This static method computes the complementary error function for complex values. <p>
* @param z
* A complex number value.
* <p>
* @return Computed result as a complex number value.
*
*/
public static ComplexNumber erfc(ComplexNumber z)
{
	ComplexNumber one = new ComplexNumber(1.0, 0.0);
	return one.sub(erf(z));
}

/**
* This static method computes the imaginary error function for complex values. <p>
* @param z
* A complex number value.
* <p>
* @return Computed result as a complex number value.
*
*/
public static ComplexNumber erfi(ComplexNumber z)
{
ComplexNumber _z = new ComplexNumber(2.0/Math.sqrt(Math.PI), 0.0);
ComplexNumber sum = new ComplexNumber(0.0, 0.0);
for(int n = 0; n < N; n++)
{
sum = sum.add(z.pow(2*n+1).div(new ComplexNumber(Factorial.compute(n)*(double)(2*n+1), 0.0)));
}
return _z.mul(sum);
}


// Private constructor so that this class cannot be instantiated
private ErrorFunction() {}

// Symbolic constant declared just for convinience.
private static final int N = 120;
}

// END

