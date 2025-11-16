package slotmachine;

import slotmachinepart2.SlotMachineDisplay;
import slotmachinepart2.Spinner;
//Create the class
public class SlotMachineState {
    // Create the Display to update results
    private SlotMachineDisplay display;
    
    // Create an array of spinners for the slot machine
    private Spinner[] spinners;

    //initialize the display and spinners
    public SlotMachineState(SlotMachineDisplay display) {
        this.display = display;
        this.spinners = new Spinner[SlotMachineDisplay.NUM_SPINNERS];

        // Initialize the spinners in the array
        for (int i = 0; i < spinners.length; i++) {
            spinners[i] = new Spinner();
        }
    }

    // Public method to perform one spin and calculate the amount of money
    public int doOneSpin() {
        spinAllSpinners();
        display.updateSpinners(spinners);
        return calculatePayout();
    }

    // Private method to spin spinners
    private void spinAllSpinners() {
        for (Spinner spinner : spinners) {
            spinner.spin();
        }
    }

    // Private method to calculate the amount of money after each spin
    private int calculatePayout() {
    	//Start from 1
        int matchCount = 1;
        int firstValue = spinners[0].getValue();

        // Loop through the rest of the spinners
        for (int i = 1; i < spinners.length; i++) {
            if (spinners[i].getValue() == firstValue) {
                matchCount++;
            } else {
            	//Stop when no more
                break;  
            }
        }

        // If match Count is Greater then or equal to 2 return below
        if (matchCount >= 2) {
            return 1 << (matchCount - 1);
        }
        // If less than 2 matches return 0
        return 0;
    }
}
