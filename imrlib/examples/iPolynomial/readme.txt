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

There are several example files to load, you can pick inside to know it better.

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
