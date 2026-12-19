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
* LahNumber.java
*
* imr-lib
*
* Author: Ismael Mosquera Rivera
*/

package imr.math;

import imr.math.polynomial.BinomialCoefficient;
import java.math.BigInteger;

/**
* This class computes Lah numbers. <p>
* We use big integers in order to avoid overflow. <p>
* this class uses assertions; to enable them you can use the '-ea' modifier when execute: <p>
* <code>java -ea MyApp</code>
* <p>
* @author Ismael Mosquera Rivera.
*
*/
public final class LahNumber
{

/**
* Static method to compute Lah numbers. <p>
* @param n
* An integer value equal or greater than 0.
* <p>
* @param k
* An integer value.
* <p>
* @return Computed value.
*
*/
public static BigInteger compute(int n, int k)
{
assert(n >= 0): "LahNumber -> compute(...): Bad parameter; 'n' must be equal or greater than 0";
if(n > 0 && k == 0) return new BigInteger("0");
if(n == 0) return new BigInteger("1");
	return BinomialCoefficient.compute(n-1, k-1).multiply(Factorial.bigFactorial(n).divide(Factorial.bigFactorial(k)));
}


// Private constructor so this class cannot be instantiated
private LahNumber() {}
}

// END
