console.log("hello world!"); 
let devname = "aj";
console.log("my name is ", devname+ ". ");
const readline = require('readline');
const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

rl.question('What is your name? ', (name) => {
    console.log(`Hello, ${name}!`);
    rl.close();
});

const myHashMap = new Map();

// Adding key-value pairs
myHashMap.set("name", "Alice");
myHashMap.set(123, "a number key");
const objKey = { id: 1 };
myHashMap.set(objKey, "an object as a key");

// Retrieving values
console.log(myHashMap.get("name")); // Output: Alice
console.log(myHashMap.get(123));    // Output: a number key
console.log(myHashMap.get(objKey)); // Output: an object as a key

// Checking for key existence
console.log(myHashMap.has("name")); // Output: true
console.log(myHashMap.has("age"));  // Output: false

// Deleting a key-value pair
myHashMap.delete("name");
console.log(myHashMap.has("name")); // Output: false

// Getting the size
console.log(myHashMap.size); // Output: 2