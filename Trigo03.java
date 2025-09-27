/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trigo03;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author ADMIN
 */
public class Trigo03 {

    /**
     * @param args the command line arguments
     */
    public static void main (String[] args) {
         Scanner input = new Scanner(System.in);
         int problem;

        do {
            System.out.println("Choose a function:");
            System.out.println("1. Trigonometric Function Calculator");
            System.out.println("2. Angle Quadrant Detector");
            System.out.println("3. Right Triangle Solver");
            System.out.println("4. Trigonometric Identity Verifier");
            System.out.println("5. Wave Properties Analyzer");
            System.out.println("0. Exit");
            problem = input.nextInt();
            
    switch (problem) {

case 0:
        System.out.println("Exiting program.");
        break;
       
case 1:
// PROBLEM 1: Trigonometric Function Calculator
        System.out.println("");
        System.out.println("TRIGONOMETRIC FUNCTION CALCULATOR:");
        System.out.print("Enter angle in degrees: ");
        double angleDeg = input.nextDouble();
        double angleRad = toRadians(angleDeg);

        System.out.println("\nChoose a function: ");
        System.out.println("1. Sine");
        System.out.println("2. Cosine");
        System.out.println("3. Tangent");
        System.out.println("4. All");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("sin(" + angleDeg + ") = " + sin(angleRad));
        } else if (choice == 2) {
            System.out.println("cos(" + angleDeg + ") = " + cos(angleRad));
        } else if (choice == 3) { 
        if ((angleDeg % 180) == 90) {
                System.out.println("Tangent is undefined at " + angleDeg + " degrees.");
        } else {
                System.out.println("tan(" + angleDeg + ") = " + tan(angleRad));
            }
        } else if (choice == 4) { 
            System.out.println("sin(" + angleDeg + ") = " + sin(angleRad));
            System.out.println("cos(" + angleDeg + ") = " + cos(angleRad));
        if ((angleDeg % 180) == 90) {
                System.out.println("Tangent is undefined at " + angleDeg + " degrees.");
        } else {
                System.out.println("tan(" + angleDeg + ") = " + tan(angleRad));
            }
        } else {
            System.out.println("Invalid choice.");
        }
        break;
        
    // Critical Thinking Questions
    // Why do we need to convert angles from degrees to radians?
        // answer: Because Java’s built‑in Math.sin, Math.cos, Math.tan, etc. expect angles in "radians", so it must be converted from degrees to radians first.
    // What makes tangent undefined at certain angles?
        // answer: Tangent becomes undefined at certain angles because it is defined by the formula tan(θ) = sin(θ) / cos(θ), and when cosine is 0, it will become undefined.
    // How could you modify what makes tangent undefined at certain angles? This program to also calculate reciprocal functions (cosecant, secant, cotangent)?
        // answer: By adding commands to declare certain angle is undefined in tan and applying the reciprocal identities: csc(θ) = 1/sin(θ), sec(θ) = 1/cos(θ), and cot(θ) = 1/tan(θ).
      
case 2:
// PROBLEM 2: Angle Quadrant Detector
        System.out.println("");
        System.out.println("ANGLE QUADRANT DETECTOR");
        System.out.print("Enter an angle in degrees: ");
        double angle = input.nextDouble();
        angle = angle % 360;
        if (angle < 0) {
            angle += 360;
        }

        if (angle == 0 || angle == 180) {
            System.out.println("Angle is on the x-axis.");
        } else if (angle == 90 || angle == 270) {
            System.out.println("Angle is on the y-axis.");
        } else if (angle > 0 && angle < 90) {
            System.out.println("\nQuadrant I \nsin + \ncos + \ntan +");
        } else if (angle > 90 && angle < 180) {
            System.out.println("\nQuadrant II \nsin + \ncos - \ntan -");
        } else if (angle > 180 && angle < 270) {
            System.out.println("\nQuadrant III \nsin - \ncos - \ntan +");
        } else if (angle > 270 && angle < 360) {
            System.out.println("\nQuadrant IV \nsin - \ncos + \ntan -");
        }
        break;

    // Critical Thinking Questions:
    // Why is it important to normalize angles before determining their quadrant?
        // answer: ecause angles can be greater than 360° or negative, so reducing them to the range [0°, 360°) ensures you correctly identify their position on the unit circle.
    // How does the sign of trigonometric functions change across different quadrants?
        // answer: In Quadrant I all are positive; in II only sine is positive; in III only tangent is positive; in IV only cosine is positive.
    // What special considerations are needed for angles exactly on the axes?
        // answer: For angles on the axes (0°, 90°, 180°, 270°), trigonometric values may be 0, ±1, or undefined (e.g. tan at 90°) and they don’t belong to any quadrant.
        
case 3:
// PROBLEM 3: Right Triangle Solver
        System.out.println("");
        System.out.println("RIGHT TRIANGLE SOLVER");
        System.out.println("What do you want to know?");
        System.out.println("1. Two sides");
        System.out.println("2. One side and one angle");
        int know = input.nextInt();

        double a = 0, b = 0, c = 0; // sides
        double A = 0, B = 0, C = 90; // angles (C = right angle)

        if (know == 1) {
            System.out.print("Enter side a: ");
            a = input.nextDouble();
            System.out.print("Enter side b: ");
            b = input.nextDouble();
            c = sqrt(a * a + b * b); // Pythagorean theorem
            A = toDegrees(atan(a / b)); // find angle A
            B = 90 - A; // other angle
        } else if (know == 2) {
            System.out.println("");
            System.out.print("Enter the side you know (a): ");
            a = input.nextDouble();
            System.out.print("Enter angle A (less than 90): ");
            A = input.nextDouble();
            if (A >= 90) {
                System.out.println("Invalid angle.");
            } else {
                double Arad = toRadians(A);
                B = 90 - A;
                c = a / sin(Arad); // sin(A) = a/c
                b = sqrt(c * c - a * a);
            }
        } else {
            System.out.println("Invalid choice.");
        }

        System.out.println("\nSides: \na= " + a + "\nb= " + b + "\nc= " + c);
        System.out.println("\nAngles: \nA= " + A + "\nB= " + B + "\nC= " + C);
        double area = (a * b) / 2;
        System.out.println("\nArea = " + area);
        break;
        
    // Critical Thinking Questions:
    // Why must we validate that angles in a right triangle are less than 90°?
        // answer: because in a right triangle the other two angles must be acute (less than 90°), since one angle is already exactly 90° and the sum of all angles is 180°.
    // How does your program handle the different cases of known values?
        // answer: It uses different formulas depending on whether two sides are given (Pythagorean theorem + inverse trigonometry) or one side + one acute angle is given (trigonometric ratio plus Pythagorean theorem) to solve for the remaining sides and angles.
    // What would happen if a user entered values that don't form a valid right triangle?
        // answer: If a user entered values that don’t form a valid right triangle (for example, an angle ≥ 90°, so I added checks to catch and report “invalid angle” before doing calculations.

case 4:
// PROBLEM 4: Trigonometric Identity Verifier
        System.out.println("");
        System.out.println("TRIGONOMETRIC IDENTITY VERIFIER");
        System.out.print("Enter an angle in degrees: ");
        double ang = input.nextDouble();
        double angRad = toRadians(ang);

        double left1 = pow(sin(angRad), 2) + pow(cos(angRad), 2);
        System.out.println("\nsin^2 + cos^2 = " + left1 + " (should be 1)");

        double left2 = 1 + pow(tan(angRad), 2);
        double right2 = 1 / pow(cos(angRad), 2);
        System.out.println("\n1 + tan^2 = " + left2 + " \nsec^2 = " + right2);

        double left3 = sin(2 * angRad);
        double right3 = 2 * sin(angRad) * cos(angRad);
        System.out.println("\nsin(2θ) = " + left3 + " \n2sinθcosθ = " + right3);
        break;

    // Critical Thinking (Problem 4):
    // Why do we need a tolerance when comparing floating-point values?
        // answer: Because floating‑point arithmetic introduces small rounding errors, so two values that should be exactly equal may differ by a tiny amount, and using a tolerance lets us treat “close enough” as equal.
    // Which identity might be most susceptible to floating-point precision issues and why?
        // answer: The identity 1 + tan² = sec² might be more sensitive, since computing tan² and 1 / cos² involves divisions and squares which amplify small errors.
    // How could you extend this program to verify more complex identities?
        // answer: It could allow the user to input both sides of a more complex identity (or a general expression), convert everything to functions of sine/cosine, simplify symbolically or numerically, and then compare both sides using a tolerance check over several sample angles.

case 5:
// PROBLEM 5: Wave Properties Analyzer
        System.out.println("");
        System.out.println("WAVE PROPERTIES ANALYZER");
        System.out.print("Enter amplitude: ");
        double amp = input.nextDouble();
        System.out.print("Enter frequency: ");
        double freq = input.nextDouble();
        System.out.print("Enter phase shift (degrees): ");
        double phase = input.nextDouble();
        System.out.print("Enter time: ");
        double t = input.nextDouble();

        double phaseRad = toRadians(phase);

        // formula: y(t) = A * sin(2πft + phase)
        
        double value = amp * sin(2 * PI * freq * t + phaseRad);
        System.out.println("\nInstantaneous value = " + value);

        if (abs(value - amp) < 0.0001) {
            System.out.println("At a peak");
        } else if (abs(value + amp) < 0.0001) {
            System.out.println("At a trough");
        } else if (abs(value) < 0.0001) {
            System.out.println("At zero-crossing");
        } else {
            System.out.println("At some other point of the wave");
        }

        // next peak time: when sine = 1
        double nextPeakTime = (PI / 2 - phaseRad) / (2 * PI * freq);
        if (nextPeakTime < t) {
            nextPeakTime += 1.0 / freq;
        }
        System.out.println("Next peak at time = " + nextPeakTime);
        break;

    // Critical Thinking Questions:
    // How did you determine if the wave is at a peak or trough?
        // answer: By checking if value is within a small tolerance of +amp (peak) or –amp (trough) using abs(value – amp) < 0.0001 and abs(value + amp) < 0.0001.
    // What mathematical approach did you use to find the next peak?
        // answer: To compute the next peak time, it uses the formula (𝜋/2 - phaseRad)/(2𝜋 * frequency).
    // How would you modify this program to handle non-sinusoidal waves?
        // answer: Replace the sin formula with the appropriate wave function (e.g. square, triangle, sawtooth) and adjust the “peak/trough/zero” detection logic and next‑peak calculation accordingly.
  
    default:
        System.out.println("Invalid problem choice.");
        break;
        }
     
        System.out.println();  // blank line before repeating
        } while (problem != 0);
        
        input.close();
    }
}



