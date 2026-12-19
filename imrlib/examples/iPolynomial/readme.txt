Polynomial GUI example

This example demonstrates polynomial functions and roots for polynomials with real coefficients.
Anyway, a real polynomial can have complex roots; ex. x^2 + 1
We first load a valid polynomial of real coefficients, then we plot its related function and compute its roots.
All this information is showed through the visualizer, spinners and labels.
The format for polynomial files is as follows:

n
a0 a1 a2 ... an-1

where n is the polynomial size and a0 to an-1 its real coefficients.
So, the resulting polynomial will be n-1 order.
Example:
4
2.0 -1.0 -2.0 1.0

After loading, this polynomial will be:
[2.0, -1.0, -2.0, 1.0]
That is:
x^3 - 2x^2 - x + 2

There are several example files to load inside the bin folder, you can pick in them to know it better.
The files in the bin folder are:
poly1.dat
poly2.dat
poly3.dat

for first, second and third degree polynomials.

You can also select a concrete polynomial type from a combo box and set the wanted degree from a spinner.
There are available degrees in the range [1 .. 10] both included.
That is just for this example, using the methods in the library you can compute roots for any polynomial degree.
Note that in case of Newton polynomial ( expansion for the binomial: (x + y)^n ) we evaluate just for (x + 1)^n 
since this application example works for polynomials in 1 variable.
Anyway, if we evaluate for (1 + y) the result will be the same since this kind of polynomial expansion is a symmetric structure.
There is also a menu to save the polynomial coefficients and roots in our data files *.dat
since they are text files you can use your preferred extension. The format is as follows:

n
a0 a1 a2 .. an-1

for polynomial coefficients.
For polynomial roots the format is as follows:

n
real0 imag0
real1 imag1
...
realn-1 imagn-1

where 'n' is the size and real/imag the real and imaginary parts respectively.
For instance, to save the roots for:
x^2 + 1 -> 0 + i, 0 - i
this will be save in a file as:

2
0.0 1.0
0.0 -1.0

There are ToolTips for almost any relevant widget in the GUI to show a hint about it.
We encourage you to look at the API documentation or the source code for the imr.math.polynomial.Polynomial class
in order to know all the methods offer by this class.

**** build and run ****

The example is already compiled. Following, there are some instructions:

To run the example type:

run

or

./run.sh

depending in what kind of shell you are.

Although the example is already compiled, you can rebuild it if you wish.

To build the example just type:

build

if you are using a MsWindows command line shell.
If you are under a Linux like shell, type:

./build.sh
