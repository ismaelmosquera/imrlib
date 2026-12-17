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

import java.util.Map;
import java.util.HashMap;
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
String key = "("+n+"/"+k+")";
if(_cached.containsKey(key)) return _cached.get(key);
if((n == 0 && k == 0) || (n == 1 && k == 1  )) return new BigInteger("1");
if((k == 0) || (k > n)) return new BigInteger("0");
BigInteger value = ((new BigInteger((new Integer(n-1+k)).toString()))).multiply(compute(n-1, k)).add(compute(n-1, k-1));
_cached.put(key, value);
return value;
}

/**
* Static method to clear the internal structure used for catching. <p>
* We recommend you to call this method after doing your Lah number computation.
*
*/
public static void clear()
{
_cached.clear();
}


static
{
_cached = new HashMap<>();
}

// Hash table to keep cached values to optimize computation.
private static Map<String, BigInteger> _cached;

// Private constructor so this class cannot be instantiated
private LahNumber() {}
}

// END
