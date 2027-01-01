//Exercise 1: Load the shift log
console.log("Box office open");

//Exercise 2: Track available seats
const capacity = 48;
let bookings = 12;
console.log("Opening:", capacity - bookings);

bookings += 5;
console.log("After sales:", capacity - bookings);

bookings -= 2;
console.log("After cancellations:", capacity - bookings);

//Exercise 3: Inspect the booking
const seat = "12";
const paid = false;
let receipt;
const discount = 0;

console.log(typeof seat);
console.log(typeof paid);
console.log(typeof receipt);
console.log(typeof discount);

const numericSeat = 12;
console.log(typeof numericSeat);
