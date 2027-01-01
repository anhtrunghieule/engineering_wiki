console.log("Box office open");

const capacity = 48;
let bookings = 12;
console.log("Opening:", capacity - bookings);

bookings += 5;
console.log("After sales:", capacity - bookings);

bookings -= 2;
console.log("After cancellations:", capacity - bookings);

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
