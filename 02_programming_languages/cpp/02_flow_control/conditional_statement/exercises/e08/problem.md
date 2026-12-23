# Electricity bill

"Ding!!! Dong!!! Ding!!! Dong!!!" - Your doorbell rings non-stop on this day every month, because the electricity money-taker come to see you. You can see the electricity bill used last month, but you wonder if this number was calculated correctly.

You know the regulations on Electricity Retail Prices as follows:

| Rank | Electricity retail price for Living | Price(VND/kWh) |
| ---- | ----------------------------------- | -------------- |
| 1    | For kWh from 0 to 50                | 1,484          |
| 2    | For kWh from 51 to 100              | 1,533          |
| 3    | For kWh from 101 to 200             | 1,786          |
| 4    | For kWh from 201 to 300             | 2,242          |
| 5    | For kWh from 301 to 400             | 2,503          |
| 6    | For kWh over 401                    | 2,587          |

With the electricity index last and this month written on the bill, let re-calculate the amount of electricity **to pay** to compare the results.

Note: money have to pay `=` used electricity + VAT (10% of the total). The result only takes the integer part.

**Input:** 1 single line consisting of 2 non-negative integers, separated by a space.

First number is your electricity index at the beginning of the previous month, the next number is your electricity index at the beginning of this month. (Guaranteed that the next month's electricity index is no less than the previous month's electricity index and the electrical index are no more than $10^6$).

**Output:** Print out a number - the total money you have to pay for your electricity usage in last month.

**Explanation:** *Example 1:*

Last month you used 48 kWh of electricity (new number 168 - old number 120). If you look at the table above, you only use electricity at level 1, so your electricity bill is $48 \times 1484 = 71232$ (VND). So the payment is $71232 + 71232 \times 10\% = 78355.2$ (VND), you only need to print `78355`.

*Example 2:*

You've just in your first month at your new home and you used 203 kWh of electricity.

The first 50 kWh of electricity costs $50 \times 1484 = 74200$ (VND).

The next 50 kWh of electricity (from 51 to 100) costs $50 \times 1533 = 76650$ (VND).

The next 100 kWh of electricity (from 101 to 200) costs $100 \times 1786 = 178600$ (VND).

The last 3 kWh of electricity (from 201 to 203) costs $3 \times 2242 = 6726$ (VND).

So your electricity cost is $74200 + 76650 + 178600 + 6726 = 336176$ (VND). And the total amount you need to pay is $336176 + 336176 \times 10\% = 369793.6$, because we only take the integer part so the result is `369793`.

**Example 1:**

Input:

```
120 168
```

Output:

```
78355
```

**Example 2:**

Input:

```
0 203
```

Output:

```
369793
```
