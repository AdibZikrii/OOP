#include <iostream>
#include <thread>
#include <chrono>

using namespace std;

// Shared variables
bool flag[2] = {false, false};
int turn = 0;
int accountBalance = 1000; // Initial account balance
const int maxIterations = 5; // Maximum number of iterations for each process

// Function to simulate ATM withdrawal
void ATMWithdrawal() {
    int processID = 0;
    int withdrawalAmount = 100;
    int iterations = 0;

    while (iterations < maxIterations) {
        flag[processID] = true;
        turn = 1 - processID;

        while (flag[1 - processID] && turn == 1 - processID);

        // Critical section
        cout << "ATM: Attempting to withdraw RM" << withdrawalAmount << endl;
        if (accountBalance >= withdrawalAmount) {
            accountBalance -= withdrawalAmount;
            cout << "ATM: Withdrawal successful. New balance: RM" << accountBalance << endl;
        } else {
            cout << "ATM: Insufficient funds. Withdrawal failed." << endl;
        }

        // Exit section
        flag[processID] = false;

        this_thread::sleep_for(chrono::seconds(2)); // Simulate time delay
        iterations++;
    }
}

// Function to simulate mobile deposit
void MobileDeposit() {
    int processID = 1;
    int depositAmount = 50;
    int iterations = 0;

    while (iterations < maxIterations) {
        flag[processID] = true;
        turn = 1 - processID;

        while (flag[1 - processID] && turn == 1 - processID);

        // Critical section
        cout << "Mobile: Attempting to deposit RM" << depositAmount << endl;
        accountBalance += depositAmount;
        cout << "Mobile: Deposit successful. New balance: RM" << accountBalance << endl;

        // Exit section
        flag[processID] = false;

        this_thread::sleep_for(chrono::seconds(2)); // Simulate time delay
        iterations++;
    }
}

int main() {
    thread atmThread(ATMWithdrawal);
    thread mobileThread(MobileDeposit);

    atmThread.join();
    mobileThread.join();

    return 0;
}