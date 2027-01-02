//Exercise 1: Describe every stop
const parcels = [0, 3, 5, 6, 10];

for (const parcel of parcels) {
    if (parcel < 1) {
        console.log("empty");
    } else if (parcel < 6) {
        console.log("light");
    } else {
        console.log("heavy");
    }
}

//Exercise 2: Find the first overloaded stop
let stops = [0, 3, 5, 6, 10];
let flag = true;
let index = 0;
for (let i = 0; i < stops.length; i++) {
    if (stops[i] > 5) {
        flag = false;
        index = i;
        break;
    }
}
if (flag) {
    console.log("All clear");
} else {
    console.log(`Stop ${index + 1}`);
}

stops = [7, 8];
flag = true;
index = 0;
for (let i = 0; i < stops.length; i++) {
    if (stops[i] > 5) {
        flag = false;
        index = i;
        break;
    }
}
if (flag) {
    console.log("All clear");
} else {
    console.log(`Stop ${index + 1}`);
}

stops = [];
flag = true;
index = 0;
for (let i = 0; i < stops.length; i++) {
    if (stops[i] > 5) {
        flag = false;
        index = i;
        break;
    }
}
if (flag) {
    console.log("All clear");
} else {
    console.log(`Stop ${index + 1}`);
}

//Exercise 3: Unload the van
let parcel_count = 10;
const trolley = "small";
let unload_rate = 0;
switch (trolley) {
    case "small":
        unload_rate = 2;
        break;
    case "large":
        unload_rate = 4;
        break;
    default:
        unload_rate = 0;
}
while (parcel_count > 0) {
    if (parcel_count > unload_rate) {
        parcel_count -= unload_rate;
        console.log(parcel_count);
    } else {
        parcel_count = 0;
        console.log(parcel_count);
    }
}