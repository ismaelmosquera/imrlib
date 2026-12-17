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
* iPolynomial.java
*
* Author: Ismael Mosquera Rivera
*
*/

import imr.util.Convert;
import imr.util.iArray;
import imr.math.Point2D;
import imr.math.ComplexNumber;
import imr.math.polynomial.*;
import imr.plot.*;

import java.text.NumberFormat;
import java.text.DecimalFormat;
import java.util.Locale;
import java.lang.NumberFormatException;
import java.util.LinkedList;
import java.util.ListIterator;
import java.io.File;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.filechooser.*;

/*
* this example demonstrates polynomial functions and roots for polynomials with real coefficients.
* anyway, a real polynomial can have complex roots; ex. x^2 + 1
* We first load a valid polynomial of real coefficients, then we plot its related function and compute its roots.
* All this information is showed through the visualizer, spinners and labels.
* You can also compute concrete polynomial types selecting them from a combo box and set its degree from a spinner.
* There are menu options to save coefficients and roots to a file.
* See the readme.txt file in this folder to know more about it.
*
*/
public class iPolynomial
{
public static void main(String[] args)
{
		try
		{
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}

javax.swing.SwingUtilities.invokeLater( new Runnable()
{
public void run()
{
	createAndShowGUI();
}
});
}

private static void createAndShowGUI()
{
iPolynomialGUI gui = new iPolynomialGUI();
	gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	gui.showGUI();
}
}

@SuppressWarnings("unchecked")
class iPolynomialGUI extends JFrame
{

@SuppressWarnings("removal")
public iPolynomialGUI()
{
this.setTitle("iPolynomial");

// Init local polynomial
_hasPoly = false;
_localDegree = 1;
_localPoly = PolyType.BERNOULLI;

// Init visualizer
_plot = new SignalPlot();
_plot.addRenderer("XAxis", new ZeroAxisRenderer());
_plot.addRenderer("YAxis", new LineRenderer());
_plot.getRenderer("Signal").setColor(Color.BLUE);
_plot.getRenderer("XAxis").setColor(Color.BLACK);
_plot.getRenderer("YAxis").setColor(Color.BLACK);
_plot.setVBounds(-1.0f, 1.0f);
((LineRenderer)_plot.getRenderer("YAxis")).setHBounds(-1.0f, 1.0f);
((LineRenderer)_plot.getRenderer("YAxis")).setPoints(new Point2D(0.0, -1.0), new Point2D(0.0, 1.0));

// Set grid layout
JPanel pane = new JPanel(new GridBagLayout());
pane.setFocusable(true);
// grid constrains
GridBagConstraints c = new GridBagConstraints();

// app fonts
Font groupLabelFont = new Font("Arial", Font.BOLD, 12);
Font appLabelFont = new Font("Arial", Font.PLAIN, 11);

// Add components
JLabel polyGroupLabel = new JLabel("Polynomial", SwingConstants.CENTER);
polyGroupLabel.setFont(groupLabelFont);
c.gridx = 0;
c.gridy = 0;
c.gridwidth = 2;
c.gridheight = 1;
pane.add(polyGroupLabel, c);

_coeffsSpinner = new JSpinner();
_coeffsSpinner.getAccessibleContext().setAccessibleName("poly coeffs index spinner");
_coeffsSpinner.setToolTipText(" poly coeffs index ");
_coeffsSpinner.setFocusable(true);
_coeffsSpinner.addChangeListener(new ChangeListener()
{
public void stateChanged(ChangeEvent e)
{
JSpinner source = (JSpinner)e.getSource();
int value = (int)source.getValue();
_coeffsLabel.setText(_coeffs[value]);
}
	});
c.gridx = 0;
c.gridy = 1;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_coeffsSpinner, c);

_coeffsLabel = new JLabel("undef", SwingConstants.CENTER);
_coeffsLabel.setFont(appLabelFont);
_coeffsLabel.setToolTipText(" coeff value ");
_coeffsLabel.setFocusable(true);
c.gridx = 1;
c.gridy = 1;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_coeffsLabel, c);

_valuesSpinner = new JSpinner();
_valuesSpinner.getAccessibleContext().setAccessibleName("poly values index spinner");
_coeffsSpinner.setToolTipText(" poly values index ");
_valuesSpinner.setFocusable(true);
_valuesSpinner.addChangeListener(new ChangeListener()
{
public void stateChanged(ChangeEvent e)
{
JSpinner source = (JSpinner)e.getSource();
int value = (int)source.getValue();
_valuesLabel.setText(_values[value]);
}
	});
c.gridx = 0;
c.gridy = 2;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_valuesSpinner, c);

_valuesLabel = new JLabel("undef", SwingConstants.CENTER);
_valuesLabel.setFont(appLabelFont);
_valuesLabel.setToolTipText(" polynomial value ");
_valuesLabel.setFocusable(true);
c.gridx = 1;
c.gridy = 2;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_valuesLabel, c);

_rootsSpinner = new JSpinner();
_rootsSpinner.getAccessibleContext().setAccessibleName("poly roots index spinner");
_rootsSpinner.setToolTipText(" poly roots index ");
_rootsSpinner.setFocusable(true);
_rootsSpinner.addChangeListener(new ChangeListener()
{
public void stateChanged(ChangeEvent e)
{
JSpinner source = (JSpinner)e.getSource();
int value = (int)source.getValue();
_rootsLabel.setText(_roots[value]);
}
	});
c.gridx = 0;
c.gridy = 3;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_rootsSpinner, c);

_rootsLabel = new JLabel("undef", SwingConstants.CENTER);
_rootsLabel.setFont(appLabelFont);
_rootsLabel.setToolTipText(" root value ");
_rootsLabel.setFocusable(true);
c.gridx = 1;
c.gridy = 3;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(_rootsLabel, c);

JLabel degreeLabel = new JLabel("Degree", SwingConstants.CENTER);
degreeLabel.setFont(appLabelFont);
c.gridx = 0;
c.gridy = 4;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(degreeLabel, c);

JSpinner degreeSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
degreeSpinner.getAccessibleContext().setAccessibleName("degree spinner");
degreeSpinner.setToolTipText(" Polynomial degree ");
degreeSpinner.setFocusable(true);
degreeSpinner.addChangeListener(new ChangeListener()
{
public void stateChanged(ChangeEvent e)
{
JSpinner source = (JSpinner)e.getSource();
int value = (int)source.getValue();
_localDegree = value;
}
	});
c.gridx = 1;
c.gridy = 4;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(degreeSpinner, c);

// Local polynomials
String[] polynomials = {"Bernoulli", "BESSEL", "CHEBYSHEV_T", "CHEBYSHEV_U", "FIBONACCI", "HERMITE_E", "HERMITE_H", "LAGUERRE", "LAH", "REV_BESSEL", "STIRLING_1st", "STIRLING_2nd"};
JComboBox polyTypeSelector = new JComboBox(polynomials);
polyTypeSelector.setFont(appLabelFont);
polyTypeSelector.getAccessibleContext().setAccessibleName("select polynomial type");
polyTypeSelector.setToolTipText(" select polynomial type ");
polyTypeSelector.setFocusable(true);
polyTypeSelector.setSelectedIndex(0);
polyTypeSelector.addActionListener(new ActionListener()
	{
		public void actionPerformed(ActionEvent event)
		{
JComboBox source = (JComboBox)event.getSource();
int w = (int)source.getSelectedIndex();
_localPoly = w;
		}
		});
c.gridx = 0;
c.gridy = 5;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(polyTypeSelector, c);

JButton applyPoly = new JButton("Apply");
applyPoly.setFont(appLabelFont);
applyPoly.getAccessibleContext().setAccessibleName("apply changes");
applyPoly.setToolTipText(" Apply polynomial Changes ");
applyPoly.addActionListener(new ActionListener()
	{
		public void actionPerformed(ActionEvent event)
		{
			try
			{
				processInput(localCoeffs(_localPoly, _localDegree));
			}
			catch(Exception e)
			{
				showErrorMessage("Sorry, something was wrong.");
			}
	}
		});
c.gridx = 1;
c.gridy = 5;
c.gridwidth = 1;
c.gridheight = 1;
pane.add(applyPoly, c);

JLabel h1Label = new JLabel("DISPLAY", SwingConstants.CENTER);
h1Label.setFont(groupLabelFont);
c.gridx = 2;
c.gridy = 0;
c.gridwidth = 6;
c.gridheight = 1;
pane.add(h1Label, c);

// Add plot
_plot.setToolTipText(" Polynomial Plot ");
c.gridx = 2;
c.gridy = 1;
c.gridwidth = 6;
c.gridheight = 5;
pane.add(_plot, c);

JLabel logoGroupLabel = new JLabel("IMR", SwingConstants.CENTER);
logoGroupLabel.setFont(groupLabelFont);
logoGroupLabel.setToolTipText(" Author: Ismael Mosquera Rivera ");
c.gridx = 0;
c.gridy = 6;
c.gridwidth = 8;
c.gridheight = 1;
pane.add(logoGroupLabel, c);

// set content pane
this.getContentPane().setLayout(null);
this.setContentPane(pane);

// plot adjustment
_plot.setVisible(true);
_plot.setSize(600, 500);
_plot.setPreferredSize(new Dimension(600, 500));

// Create Menus
JMenu fileMenu = new JMenu("File");
 fileMenu.getAccessibleContext().setAccessibleName("file");

JMenuItem load = new JMenuItem("Load...");
load.getAccessibleContext().setAccessibleName("load polynomial");
load.addActionListener(new ActionListener()
{
	public void actionPerformed(ActionEvent event)
	{
JFileChooser chooser = new JFileChooser();
chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);

FileFilter filter = new FileNameExtensionFilter("*.dat polynomial files","dat");

chooser.setFileFilter(filter);

int retVal = chooser.showOpenDialog(null);
if(retVal == JFileChooser.APPROVE_OPTION)
{
	try
	{
File file = chooser.getSelectedFile();
String fileName = file.getAbsolutePath();
double[] p = Polynomial.clear(Polynomial.Storage.loadDouble(fileName));
if(p.length >= 2)
{
	processInput(p);
}
else
{
	showErrorMessage("sorry, polynomial order must be equal or greater than 1.");
}
}
catch(Exception e)
{
showErrorMessage("sorry, something was wrong.");
}
}
	}
	});

JMenu save = new JMenu("Save");
save.getAccessibleContext().setAccessibleName("Save");

JMenuItem saveCoeffs = new JMenuItem("Coeffs...");
saveCoeffs.getAccessibleContext().setAccessibleName("save polynomial coefficients");
saveCoeffs.addActionListener(new ActionListener()
{
	public void actionPerformed(ActionEvent event)
	{
		if(_hasPoly)
		{
			JFileChooser chooser = new JFileChooser();
			chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);

			FileFilter filter = new FileNameExtensionFilter("*.dat Polynomial files","dat");

			chooser.setFileFilter(filter);

			int retVal = chooser.showSaveDialog(null);
			if(retVal == JFileChooser.APPROVE_OPTION)
			{
			File file = chooser.getSelectedFile();
			String fileName = file.getAbsolutePath();
			try
			{
				Polynomial.Storage.store(_polyCoeffs, fileName);
			}
			catch(Exception e)
			{
showErrorMessage("Sorry, something was wrong.");
			}
		}
}
else
{
showErrorMessage("Sorry, there isn't a computed polynomial yet.");
}
	}
	});

JMenuItem saveRoots = new JMenuItem("Roots...");
saveRoots.getAccessibleContext().setAccessibleName("save polynomial roots");
saveRoots.addActionListener(new ActionListener()
{
	public void actionPerformed(ActionEvent event)
	{
		if(_hasPoly)
		{
			JFileChooser chooser = new JFileChooser();
			chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);

			FileFilter filter = new FileNameExtensionFilter("*.dat Polynomial files","dat");

			chooser.setFileFilter(filter);

			int retVal = chooser.showSaveDialog(null);
			if(retVal == JFileChooser.APPROVE_OPTION)
			{
			File file = chooser.getSelectedFile();
			String fileName = file.getAbsolutePath();
			try
			{
				Polynomial.Storage.store(_polyRoots, fileName);
			}
			catch(Exception e)
			{
showErrorMessage("Sorry, something was wrong.");
			}
		}
}
else
{
showErrorMessage("Sorry, there isn't a computed polynomial yet.");
}
	}
	});

save.add(saveCoeffs);
save.add(saveRoots);

JMenuItem quit = new JMenuItem("Exit");
	quit.getAccessibleContext().setAccessibleName("exit");
	quit.addActionListener(new ActionListener()
	{
		public void actionPerformed(ActionEvent event)
		{
			System.exit(0);
		}
				});

fileMenu.add(load);
fileMenu.add(save);
fileMenu.addSeparator();
fileMenu.add(quit);

// Create background color menu item
JMenu backgroundMenu = new JMenu("Background");
backgroundMenu.getAccessibleContext().setAccessibleName("background");

backgroundBlackMenuItem = new JCheckBoxMenuItem("Black",false);
backgroundBlackMenuItem.getAccessibleContext().setAccessibleName(" set background black ");
backgroundBlackMenuItem.addActionListener(new ActionListener()
{
	public void actionPerformed(ActionEvent event)
	{
	boolean state = backgroundBlackMenuItem.getState();
	if(state)
	{
		backgroundWhiteMenuItem.setState(false);
		setBackgroundBlack();
	}
	else
	{
backgroundWhiteMenuItem.setState(true);
setBackgroundWhite();
	}
	}
	});

backgroundWhiteMenuItem = new JCheckBoxMenuItem("White",true);
backgroundWhiteMenuItem.getAccessibleContext().setAccessibleName(" set background white ");
backgroundWhiteMenuItem.addActionListener(new ActionListener()
{
	public void actionPerformed(ActionEvent event)
	{
	boolean state = backgroundWhiteMenuItem.getState();
	if(state)
	{
	backgroundBlackMenuItem.setState(false);
		setBackgroundWhite();
	}
	else
	{
		backgroundBlackMenuItem.setState(true);
setBackgroundBlack();
	}
	}
	});

backgroundMenu.add(backgroundBlackMenuItem);
backgroundMenu.add(backgroundWhiteMenuItem);


// Create main menu bar and add items
JMenuBar menuBar = new JMenuBar();
this.setJMenuBar(menuBar);
// Add menus to the main menu bar
menuBar.add(fileMenu);
menuBar.add(backgroundMenu);

this.pack();
}

public void showGUI()
{
this.setVisible(true);
this.setLocation(XPOS, YPOS);
this.setSize(WIDTH, HEIGHT);
this.setResizable(false);
init();
refresh();
}

private void setBackgroundBlack()
{
_plot.setBackgroundColor(Color.BLACK);
_plot.getRenderer("Signal").setColor(Color.GREEN);
_plot.getRenderer("XAxis").setColor(Color.YELLOW);
_plot.getRenderer("YAxis").setColor(Color.YELLOW);
_plot.refresh();
}

private void setBackgroundWhite()
{
_plot.setBackgroundColor(Color.WHITE);
_plot.getRenderer("Signal").setColor(Color.BLUE);
_plot.getRenderer("XAxis").setColor(Color.BLACK);
_plot.getRenderer("YAxis").setColor(Color.BLACK);
_plot.refresh();
}

private void processInput(double[] p)
{
_polyCoeffs = (double[])iArray.clone(p);
_polyRoots = Polynomial.roots(_polyCoeffs);
double[] xbounds = xminmax(_polyRoots);
_xMin = xbounds[0] - 1.0;
_xMax = xbounds[1] + 1.0;
LinkedList<Double> list = new LinkedList<>();
for(double x = _xMin; x <= _xMax; x += 0.1)
{
list.add(evaluate(_polyCoeffs, x));
}
_polyValues = new double[list.size()];
ListIterator<Double> it = list.listIterator();
int i = 0;
while(it.hasNext())
{
_polyValues[i++] = it.next();
}
_yMax = Math.ceil(max(_polyValues));
_yMin = -_yMax;
_coeffs = getCoeffsLabels(_polyCoeffs);
_values = getValuesLabels(_polyValues);
_roots = getRootsLabels(_polyRoots);
setSpinners();
	_plot.setVBounds((float)_yMin, (float)_yMax);
((LineRenderer)_plot.getRenderer("YAxis")).setHBounds((float)_xMin, (float)_xMax);
((LineRenderer)_plot.getRenderer("YAxis")).setPoints(new Point2D(0.0, _yMin), new Point2D(0.0, _yMax));
((SignalPlot)_plot).setData(Convert.toFloatArray(_polyValues));
	_plot.refresh();
	_hasPoly = true;
}

private double max(double[] p)
{
double max = Math.abs(p[0]);
for(int k = 1; k < p.length; k++)
{
	if(max < Math.abs(p[k])) max = Math.abs(p[k]);
}
return max;
}

private double[] xminmax(ComplexNumber[] p)
{
double[] out = new double[2];
double max = Double.MIN_VALUE;
for(int k = 0; k < p.length; k++)
{
if(max < p[k].magnitude()) max = p[k].magnitude();
}
out[1] = (double)Math.round(max);
out[0] = -out[1];
return out;
}

private double evaluate(double[] p, double x)
{
double[] powers = new double[p.length];
powers[0] = 1.0;
powers[1] = x;
for(int k = 0; k < powers.length; k++)
{
powers[k] = Math.pow(x, k);
}
double[] _p = new double[p.length];
for(int k = 0; k < _p.length; k++) _p[k] = p[k]*powers[k];
double s = 0.0;
for(int k = 0; k < _p.length; k++) s += _p[k];
return s;
}

// Helper method to format a floating-point value
private String format(double x)
{
	if(Math.abs(x) < 1E-10) return "0.00";
NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
DecimalFormat df = (DecimalFormat)formatter;
if((x != 0.0 && Math.abs(x) < 0.01) || (x != 0.0 && Math.abs(x) >= 100.0))
{
	df.applyPattern("0.#E0");
}
else
{
df.setMinimumFractionDigits(2);
	df.setMaximumFractionDigits(2);
}
return df.format(x);
}

// Method to format a pair of floating-point coordinates
private String format(double x, double y)
{
	String s = "(";
s += format(x);
s += ", ";
s += format(y);
	return s +")";
}

private String[] getCoeffsLabels(double[] p)
{
	String[] labels = new String[p.length];
	for(int k = 0; k < labels.length; k++) labels[k] = "a"+k+" = "+format(p[k]);
	return labels;
}

private String[] getValuesLabels(double[] p)
{
String[] labels = new String[p.length];
int k = 0;
for(double x = _xMin; x <= _xMax; x += 0.1)
{
labels[k] = format(x, p[k]);
k++;
}
return labels;
}

private String[] getRootsLabels(ComplexNumber[] p)
{
String[] labels = new String[p.length];
for(int k = 0; k < labels.length; k++)
{
labels[k] = "("+format(p[k].getReal())+", "+format(p[k].getImag())+"i)";
}
return labels;
}

// Init
private void init()
{
_coeffsLabel.setText("undef");
_valuesLabel.setText("undef");
_rootsLabel.setText("undef");
_coeffsSpinner.setEnabled(false);
_valuesSpinner.setEnabled(false);
_rootsSpinner.setEnabled(false);
}

private void setSpinners()
{
	_coeffsSpinner.setEnabled(true);
	_valuesSpinner.setEnabled(true);
	_rootsSpinner.setEnabled(true);
_coeffsSpinner.setModel(new SpinnerNumberModel(0, 0, _coeffs.length-1, 1));
	_valuesSpinner.setModel(new SpinnerNumberModel(0, 0, _values.length-1, 1));
	_rootsSpinner.setModel(new SpinnerNumberModel(0, 0, _roots.length-1, 1));
	_coeffsLabel.setText(_coeffs[0]);
	_valuesLabel.setText(_values[0]);
	_rootsLabel.setText(_roots[0]);
}

// Method to show an error message
private void showErrorMessage(String message)
{
JOptionPane.showMessageDialog(null, message);
}

private void refresh()
{
_plot.refresh();
}

private double[] localCoeffs(int poly, int n)
{
switch(poly)
{
	case PolyType.BERNOULLI:
	return BernoulliPolynomial.compute(n);
	case PolyType.BESSEL:
	return BesselPolynomial.compute(n);
	case PolyType.CHEBYSHEV_T:
	return ChebyshevTPolynomial.compute(n);
	case PolyType.CHEBYSHEV_U:
	return ChebyshevUPolynomial.compute(n);
	case PolyType.FIBONACCI:
	return FibonacciPolynomial.compute(n+1);
	case PolyType.HERMITE_E:
	return HermiteEPolynomial.compute(n);
	case PolyType.HERMITE_H:
	return HermiteHPolynomial.compute(n);
	case PolyType.LAGUERRE:
	return Polynomial.reverse(LaguerrePolynomial.compute(n));
	case PolyType.LAH:
	return LahPolynomial.compute(n);
	case PolyType.REV_BESSEL:
	return Polynomial.reverse(BesselPolynomial.compute(n));
	case PolyType.STIRLING_1st:
	return Stirling1stPolynomial.compute(n);
	case PolyType.STIRLING_2nd:
	return Stirling2ndPolynomial.compute(n);
	default:
	return null;
}
}


// Data members
private boolean _hasPoly;
private int _localDegree;
private int _localPoly;

private double _xMin;
private double _xMax;
private double _yMin;
private double _yMax;
private double[] _polyCoeffs;
private double[] _polyValues;
private ComplexNumber[] _polyRoots;

private Plot _plot;

private String[] _coeffs;
private String[] _values;
private String[] _roots;

private JSpinner _coeffsSpinner;
private JSpinner _valuesSpinner;
private JSpinner _rootsSpinner;

private JLabel _coeffsLabel;
private JLabel _valuesLabel;
private JLabel _rootsLabel;

private JCheckBoxMenuItem backgroundBlackMenuItem;
private JCheckBoxMenuItem backgroundWhiteMenuItem;

// Some symbolic constants
private static final int XPOS = 200;
private static final int YPOS = 50;
private static final int WIDTH = 800;
private static final int HEIGHT = 700;

// Helper class just to keep some symbolic constantns
private static final class PolyType
{

private static final int BERNOULLI = 0;
private static final int BESSEL = 1;
private static final int CHEBYSHEV_T = 2;
private static final int CHEBYSHEV_U = 3;
private static final int FIBONACCI = 4;
private static final int HERMITE_E = 5;
private static final int HERMITE_H = 6;
private static final int LAGUERRE = 7;
private static final int LAH = 8;
private static final int REV_BESSEL = 9;
private static final int STIRLING_1st = 10;
private static final int STIRLING_2nd = 11;

}

}

// END
