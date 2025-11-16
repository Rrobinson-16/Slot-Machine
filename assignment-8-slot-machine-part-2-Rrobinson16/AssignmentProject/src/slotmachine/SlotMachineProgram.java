package slotmachine;

import slotmachinepart2.SlotMachineDisplay;
public class SlotMachineProgram {
    public static void main(String[] args) {
        SlotMachineDisplay display = new SlotMachineDisplay();
        SlotMachineState state = new SlotMachineState(display);

        // Initialize the player's balance
        int balance = SlotMachineDisplay.STARTING_CASH;

        // Keep playing until the player runs out of money
        while (balance > 0) {
            // Display current balance
            display.displayCurrentBalance(balance);

            // Get the user's bet
            int bet = display.getUserBet();

            // Validate the bet
            if (bet <= 0 || bet > balance) {
                display.displayMessage("Please enter a valid bet.");
                continue; // Ask for a valid bet again
            }

            // Deduct the bet from the balance
            balance -= bet;

            // Perform the spin and calculate payout
            int payoutMultiplier = state.doOneSpin();
            int winnings = bet * payoutMultiplier;

            // Update the balance with the winnings
            balance += winnings;

            // Display result
            if (payoutMultiplier > 0) {
                display.displayMessage("Congratulations! You won " + winnings + " coins.");
            } else {
                display.displayMessage("Sorry, you lost " + bet + " coins.");
            }
        }

        // End game message
        display.displayMessage("Game Over! Better luck next time. Final balance: " + balance + " coins.");
    }
}
