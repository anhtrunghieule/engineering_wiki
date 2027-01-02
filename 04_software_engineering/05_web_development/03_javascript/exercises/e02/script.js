//Exercise 1: Create a destination code
const city = " Helsinki ";
const new_format = city.trim().slice(0, 3).toUpperCase();
const length = city.trim().length;
console.log(new_format + " " + length);

const city1 = " oslo ";
const new_format1 = city1.trim().slice(0, 3).toUpperCase();
const length1 = city1.trim().length;
console.log(new_format1 + " " + length1);

//Exercise 2: Print a baggage label
const allowance = 20;
const fee = 6;

let weight = 18;
let baggage_fee = weight > allowance ? (weight - allowance) * fee : 0;
console.log(new_format + " - " + weight + " kg - €" + baggage_fee);

weight = 20;
baggage_fee = weight > allowance ? (weight - allowance) * fee : 0;
console.log(new_format + " - " + weight + " kg - €" + baggage_fee);

weight = 23;
baggage_fee = weight > allowance ? (weight - allowance) * fee : 0;
console.log(new_format + " - " + weight + " kg - €" + baggage_fee);

//Exercise 3: Check express handling
weight = 20;
let pass = false;
let premium = true;
console.log((weight <= 20) && (pass || premium));

weight = 21;
pass = true;
premium = true;
console.log((weight <= 20) && (pass || premium));

weight = 12;
pass = false;
premium = false;
console.log((weight <= 20) && (pass || premium));