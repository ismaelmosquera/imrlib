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
* LaplaceDistribution.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*
*/

package imr.math.stat;

import imr.math.Range;
import imr.math.matrix.Vector;

/**
* This class implements some functionallity related to Laplace distributions. <p>
* The following formula is applied: <p>
* <code>1/2B * e^(-|X-M|/B)</code>
* <p>
* Notation: pr(X, M, B), where X: random variable - real; M: mean - real equal or greater than zero; B: scale - real greater than zero. <p>
* Such a distribution is symmetric around 'M' when 'B' = 1, but its shape is not like a bell curve as in a normal distribution. <p>
* This class uses assertions; to enable them you can use the 'ea' modifier at execution time: <p>
* <code>java -ea MyApp</code>
* <p>
* @author Ismael Mosquera rivera.
*
*/
public final class LaplaceDistribution
{

/**
* Static method to compute the probability of a given 'x' according a Laplace distribution. <p>
* @param x
* A double floating-point value.
* <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* A double floating-point value greater than 0.
* <p>
* @return Computed value.
*
*/
public static double pr(double x, double m, double b)
{
assert(m >= 0.0): "LaplaceDistribution -> pr(...): Bad parameter; 'm' must be equal or greater than zero.";
assert(b > 0.0): "LaplaceDistribution -> pr(...): Bad parameter; 'b' must be greater than zero.";
double p = 1.0/(2.0*b) * Math.exp(-Math.abs(x-m)/b);
return (p > 1.0) ? 1.0 : p;
}

/**
* Static method to compute the cumulative probability of a given 'x' according a Laplace distribution. <p>
* @param x
* A double floating-point value.
* <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* A double floating-point value greater than 0.
* <p>
* @return Computed value.
*
*/
public static double cu(double x, double m, double b)
{
assert(m >= 0.0): "LaplaceDistribution -> cu(...): Bad parameter; 'm' must be equal or greater than zero.";
assert(b > 0.0): "LaplaceDistribution -> vu(...): Bad parameter; 'b' must be greater than zero.";
	double p = 0.0;
	double y = m - (double)SPAN;
	for(double t = y; t <= x; t += 1.0)
	{
	p += pr(t, m, b);
	}
	return (p > 1.0) ? 1.0 : p;
}

/**
* Static method to compute the probability density function for a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* a double floating-point value greater than 0.
* <p>
* @return Probability density function as a double floating-point array.
*
*/
public static double[] pdf(double m, double b)
{
	double[] _pdf = new double[2*SPAN+1];
	Range r = new Range(m-(double)SPAN, m+(double)SPAN);
double p = 0.0;
double sum = 0.0;
int k = 0;
for(double x = r.getMin(); x <= r.getMax(); x += 1.0)
{
	p = pr(x, m, b);
	_pdf[k++] = p;
	sum += p;
}
for(int i = 0; i < _pdf.length; i++) _pdf[i] /= sum;
return _pdf;
}

/**
* Static method to compute the probability density function for a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* a double floating-point value greater than 0.
* <p>
* @return Probability density function as a <code>imr.math.matrix.Vector</code> object.
*
*/
public static Vector pdfVector(double m, double b)
{
double[] _pdf = pdf(m, b);
int n = _pdf.length;
Vector a = new Vector(n);
for(int i = 0; i < n; i++) a.set(i, _pdf[i]);
return a;
}

/**
* Static method to compute the cumulative density function for a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* a double floating-point value greater than 0.
* <p>
* @return Cumulative density function as a double floating-point array.
*
*/
public static double[] cdf(double m, double b)
{
double[] _pdf = pdf(m, b);
int n = _pdf.length;
double[] _cdf = new double[n];
_cdf[0] = _pdf[0];
for(int k = 1; k < n; k++)
{
_cdf[k] = _cdf[k-1] + _pdf[k];
}
return _cdf;
}

/**
* Static method to compute the cumulative density function for a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* a double floating-point value greater than 0.
* <p>
* @return Cumulative density function as a <code>imr.math.matrix.Vector</code> object.
*
*/
public static Vector cdfVector(double m, double b)
{
double[] _cdf = cdf(m, b);
int n = _cdf.length;
Vector a = new Vector(n);
for(int i = 0; i < n; i++) a.set(i, _cdf[i]);
return a;
}

/**
* Static method to get the mean of a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* A double floating-point value greater than 0.
* <p>
* @return Mean value.
*
*/
public static double mean(double m, double b)
{
assert(m >= 0.0): "LaplaceDistribution -> mean(...): Bad parameter; 'm' must be equal or greater than zero.";
	return m;
}

/**
* Static method to get the median of a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* A double floating-point value greater than 0.
* <p>
* @return Median value.
*
*/
public static double median(double m, double b)
{
assert(m >= 0.0): "LaplaceDistribution -> median(...): Bad parameter; 'm' must be equal or greater than zero.";
	return m;
}

/**
* Static method to get the variance of a Laplace distribution. <p>
* @param m
* A double floating-point value equal or greater than 0.
* <p>
* @param b
* A double floating-point value greater than 0.
* <p>
* @return Variance value.
*
*/
public static double var(double m, double b)
{
assert(b > 0.0): "LaplaceDistribution -> var(...): Bad parameter; 'b' must be greater than zero.";
	return 2.0 * Math.pow(b, 2);
}


// Private constructor so that this class cannot be instantiated
private LaplaceDistribution() {}

// Symbolic constant declared just for convinience.
private static final int SPAN = 8;
}

// END
