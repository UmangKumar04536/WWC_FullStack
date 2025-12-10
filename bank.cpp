/*
    withdrawal and deposit

*/

#include <bits/stdc++.h>
using namespace std;
class bank
{
public:
    int id;
    string name;
    long int balance = 0;

    void withdrawal(int amount)
    {
        if (amount > balance)
        {
            cout << "insufficient balance." << endl;
            return;
        }
        balance -= amount;
        cout << "Money withdawed " << amount << ". New Balance:" << balance << endl;
    }

    void deposit(int amount)
    {

        balance += amount;
        cout << "Money depositeded " << amount << ". New Balance:" << balance << endl;
    }
};

int main()
{
    bank b;
    // b.deposit(100000);
    // b.withdrawal(50000);

    while (true)
    {
        cout << "select options:" << endl;
        cout << "Enter 1 to deposit money:" << endl;
        cout << "Enter 2 to withdraw money:" << endl;
        cout << "Enter 3 to exit" << endl;
        int ent;
        cin >> ent;
        switch (ent)
        {
        case 1:
        {
            cout << "Enter Amount to deposit:";
            int amount2 = 0;
            cin >> amount2;
            b.deposit(amount2);
            break;
        }
        case 2:
        {
            cout << "Enter Amount to withdraw:";
            int amount1 = 0;
            cin >> amount1;
            b.withdrawal(amount1);
            break;
        }
        case 3:
            return 0;

        default:
        {
            cout << "Invalid input" << endl;
            break;
        }
        }
    }
    return 0;
}