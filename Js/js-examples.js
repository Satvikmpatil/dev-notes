/**
 * =====================================================
 * JavaScript Advanced Concepts - Examples to Test
 * =====================================================
 * Open browser console (F12) to see outputs
 * Or run with Node.js: node js-examples.js
 */

console.log("=".repeat(50));
console.log("JavaScript Advanced Concepts Examples");
console.log("=".repeat(50));

// =====================================================
// 1. EXECUTION CONTEXT
// =====================================================
console.log("\n--- 1. EXECUTION CONTEXT ---\n");

var n = 2;

function square(num) {
    var ans = num * num;
    return ans;
}

var square2 = square(n);
var square4 = square(4);

console.log("n:", n);           // 2
console.log("square2:", square2); // 4
console.log("square4:", square4); // 16


// =====================================================
// 2. CALL STACK
// =====================================================
console.log("\n--- 2. CALL STACK ---\n");

function a() {
    console.log("a called");
    b();
}

function b() {
    console.log("b called");
}

a();
console.log("End");
// Output: a called -> b called -> End


// =====================================================
// 3. HOISTING
// =====================================================
console.log("\n--- 3. HOISTING ---\n");

// Function declaration - fully hoisted
console.log("Calling getName before declaration:");
getName();

function getName() {
    console.log("Namaste JavaScript");
}

// Variable hoisting
console.log("Value of x before declaration:", x); // undefined
var x = 7;
console.log("Value of x after assignment:", x);   // 7

// Arrow function - treated as variable
console.log("Arrow function hoisting:");
// getNameArrow(); // Would throw TypeError!
var getNameArrow = () => {
    console.log("Arrow function called");
};
getNameArrow(); // Works after declaration


// =====================================================
// 4. SCOPE CHAIN
// =====================================================
console.log("\n--- 4. SCOPE CHAIN ---\n");

function outer() {
    var outerVar = 10;

    function inner() {
        console.log("Accessing outerVar from inner:", outerVar);
    }

    inner();
}

outer(); // 10

// Lexical scope example
var globalX = 1;

function funcA() {
    var globalX = 10;
    funcB();
}

function funcB() {
    // funcB's parent is global, not funcA
    console.log("globalX in funcB:", globalX); // 1, not 10
}

funcA();


// =====================================================
// 5. TEMPORAL DEAD ZONE (TDZ)
// =====================================================
console.log("\n--- 5. TEMPORAL DEAD ZONE ---\n");

// let and const are hoisted but in TDZ
// console.log(letVar); // ReferenceError!
let letVar = 10;
console.log("letVar after initialization:", letVar);

// var vs let
var varExample = 100;
{
    // This var shadows and modifies outer varExample
    var varExample = 200;
    console.log("var inside block:", varExample); // 200
}
console.log("var outside block:", varExample); // 200 (modified!)

let letExample = 100;
{
    // This let is a separate variable
    let letExample = 200;
    console.log("let inside block:", letExample); // 200
}
console.log("let outside block:", letExample); // 100 (unchanged!)


// =====================================================
// 6. BLOCK SCOPE & SHADOWING
// =====================================================
console.log("\n--- 6. BLOCK SCOPE & SHADOWING ---\n");

{
    var blockVar = 10;
    let blockLet = 20;
    const blockConst = 30;
    console.log("Inside block - var:", blockVar, "let:", blockLet, "const:", blockConst);
}

console.log("Outside block - var:", blockVar); // 10
// console.log(blockLet);   // ReferenceError
// console.log(blockConst); // ReferenceError

// Shadowing
var shadow = "global";
function shadowTest() {
    var shadow = "local";
    console.log("Inside function:", shadow); // local
}
shadowTest();
console.log("Outside function:", shadow); // global


// =====================================================
// 7. CLOSURES
// =====================================================
console.log("\n--- 7. CLOSURES ---\n");

// Basic closure
function outerFn() {
    var a = 10;

    function innerFn() {
        console.log("Closure remembers a:", a);
    }

    return innerFn;
}

var closureFn = outerFn();
closureFn(); // 10 - still remembers 'a'!

// Counter using closure
function createCounter() {
    var count = 0;

    return {
        increment: function() {
            count++;
            console.log("Count:", count);
        },
        decrement: function() {
            count--;
            console.log("Count:", count);
        },
        getCount: function() {
            return count;
        }
    };
}

var counter = createCounter();
counter.increment(); // 1
counter.increment(); // 2
counter.increment(); // 3
counter.decrement(); // 2
console.log("Final count:", counter.getCount()); // 2


// =====================================================
// 8. setTimeout IN LOOPS - THE CLASSIC PROBLEM
// =====================================================
console.log("\n--- 8. setTimeout IN LOOPS ---\n");

// Problem with var
console.log("Problem with var (all print 6):");
function problemWithVar() {
    for (var i = 1; i <= 5; i++) {
        setTimeout(function() {
            console.log("var:", i);
        }, i * 100);
    }
}
// problemWithVar(); // Uncomment to test - prints 6,6,6,6,6

// Solution 1: Use let
console.log("Solution with let (prints 1,2,3,4,5):");
function solutionWithLet() {
    for (let i = 1; i <= 5; i++) {
        setTimeout(function() {
            console.log("let:", i);
        }, i * 100);
    }
}
// solutionWithLet(); // Uncomment to test

// Solution 2: Closure
console.log("Solution with closure:");
function solutionWithClosure() {
    for (var i = 1; i <= 5; i++) {
        function close(x) {
            setTimeout(function() {
                console.log("closure:", x);
            }, x * 100);
        }
        close(i);
    }
}
// solutionWithClosure(); // Uncomment to test

// Synchronous demonstration
console.log("Synchronous version:");
for (let i = 1; i <= 5; i++) {
    console.log("Sync loop:", i);
}


// =====================================================
// 9. FUNCTION TYPES
// =====================================================
console.log("\n--- 9. FUNCTION TYPES ---\n");

// Function Statement / Declaration
function funcStatement() {
    console.log("Function Statement");
}

// Function Expression
var funcExpression = function() {
    console.log("Function Expression");
};

// Named Function Expression
var namedFuncExp = function xyz() {
    console.log("Named Function Expression");
    // xyz(); // Can call itself recursively
};

// Arrow Function
var arrowFunc = () => {
    console.log("Arrow Function");
};

// First-class functions
function executeCallback(fn) {
    console.log("Executing callback:");
    fn();
}

funcStatement();
funcExpression();
namedFuncExp();
arrowFunc();
executeCallback(function() {
    console.log("I'm a callback!");
});


// =====================================================
// 10. CALLBACKS
// =====================================================
console.log("\n--- 10. CALLBACKS ---\n");

// Simple callback
function greet(name, callback) {
    console.log("Hello, " + name);
    callback();
}

greet("JavaScript", function() {
    console.log("Callback executed!");
});

// Async callback simulation
function fetchDataSimulation(callback) {
    console.log("Fetching data...");
    setTimeout(function() {
        var data = { id: 1, name: "User" };
        callback(data);
    }, 1000);
}

// fetchDataSimulation(function(data) {
//     console.log("Data received:", data);
// });


// =====================================================
// 11. EVENT LOOP & MICROTASKS
// =====================================================
console.log("\n--- 11. EVENT LOOP & MICROTASKS ---\n");

console.log("Start");

setTimeout(function() {
    console.log("setTimeout callback (macrotask)");
}, 0);

Promise.resolve().then(function() {
    console.log("Promise .then (microtask)");
});

Promise.resolve().then(function() {
    console.log("Another Promise (microtask)");
});

console.log("End");

// Output order: Start -> End -> Promise .then -> Another Promise -> setTimeout


// =====================================================
// 12. MORE EVENT LOOP EXAMPLES
// =====================================================
console.log("\n--- 12. MORE EVENT LOOP ---\n");

console.log("Script start");

setTimeout(function() {
    console.log("setTimeout 1");
}, 0);

setTimeout(function() {
    console.log("setTimeout 2");
}, 0);

Promise.resolve()
    .then(function() {
        console.log("Promise 1");
    })
    .then(function() {
        console.log("Promise 2");
    });

console.log("Script end");

// Order: Script start -> Script end -> Promise 1 -> Promise 2 -> setTimeout 1 -> setTimeout 2


// =====================================================
// 13. PROTOTYPE & PROTOTYPAL INHERITANCE
// =====================================================
console.log("\n--- 13. PROTOTYPE & INHERITANCE ---\n");

let arr = ["Akshay", "Satvik"];
let obj = {
    name: "Satvik"
};

console.log("arr.__proto__ === Array.prototype:", arr.__proto__ === Array.prototype);
console.log("obj.__proto__ === Object.prototype:", obj.__proto__ === Object.prototype);
console.log("arr.__proto__.__proto__ === Object.prototype:", arr.__proto__.__proto__ === Object.prototype);
console.log("Object.prototype.__proto__:", Object.prototype.__proto__); // null

// Prototypal Inheritance
let person = {
    name: "Akshay",
    city: "Dehradun",
    getIntro: function() {
        console.log(this.name + " from " + this.city);
    }
};

let person2 = {
    name: "Aditya"
};

// person2 inherits from person
Object.setPrototypeOf(person2, person);

person.getIntro();  // Akshay from Dehradun
person2.getIntro(); // Aditya from Dehradun (inherits city & method)


// =====================================================
// 14. THIS KEYWORD
// =====================================================
console.log("\n--- 14. THIS KEYWORD ---\n");

// In global context
console.log("this in global:", typeof this); // window (browser) or global (node)

// In object method
const myObj = {
    name: "Object",
    greet: function() {
        console.log("this.name:", this.name);
    }
};
myObj.greet(); // "Object"

// Arrow function doesn't have its own this
const arrowObj = {
    name: "ArrowObject",
    greet: () => {
        console.log("Arrow this:", typeof this); // undefined or global
    },
    greetNormal: function() {
        const arrow = () => {
            console.log("Arrow inside method - this.name:", this.name);
        };
        arrow();
    }
};
arrowObj.greet();
arrowObj.greetNormal(); // "ArrowObject"


// =====================================================
// 15. CURRYING
// =====================================================
console.log("\n--- 15. CURRYING ---\n");

// Normal function
function multiply(a, b, c) {
    return a * b * c;
}
console.log("Normal multiply:", multiply(2, 3, 4)); // 24

// Curried version
function curriedMultiply(a) {
    return function(b) {
        return function(c) {
            return a * b * c;
        };
    };
}
console.log("Curried multiply:", curriedMultiply(2)(3)(4)); // 24

// Partial application
const multiplyBy2 = curriedMultiply(2);
const multiplyBy2And3 = multiplyBy2(3);
console.log("Partial application:", multiplyBy2And3(4)); // 24


// =====================================================
// 16. DEBOUNCING & THROTTLING (Concepts)
// =====================================================
console.log("\n--- 16. DEBOUNCING & THROTTLING ---\n");

// Debounce - delays execution until after delay ms have passed since last call
function debounce(func, delay) {
    let timeoutId;
    return function(...args) {
        clearTimeout(timeoutId);
        timeoutId = setTimeout(() => {
            func.apply(this, args);
        }, delay);
    };
}

// Throttle - limits execution to once per delay ms
function throttle(func, limit) {
    let inThrottle;
    return function(...args) {
        if (!inThrottle) {
            func.apply(this, args);
            inThrottle = true;
            setTimeout(() => inThrottle = false, limit);
        }
    };
}

const debouncedLog = debounce(() => console.log("Debounced!"), 300);
const throttledLog = throttle(() => console.log("Throttled!"), 300);

console.log("Debounce: Use for search input, resize events");
console.log("Throttle: Use for scroll events, button clicks");


// =====================================================
// 17. HIGHER ORDER FUNCTIONS
// =====================================================
console.log("\n--- 17. HIGHER ORDER FUNCTIONS ---\n");

// Higher Order Function - takes function as argument
function x(y) {
    console.log("Namaste");
    y();
}

function yCallback() {
    console.log("Hello");
}

x(yCallback);

// Calculate with logic function
const radius = [3, 1, 2, 4];

const areaFn = function(r) {
    return Math.PI * r * r;
};

const circumferenceFn = function(r) {
    return 2 * Math.PI * r;
};

const diameterFn = function(r) {
    return 2 * r;
};

// Reusable HOF
const calculate = function(radiusArr, logic) {
    const output = [];
    for (let i = 0; i < radiusArr.length; i++) {
        output.push(logic(radiusArr[i]));
    }
    return output;
};

console.log("Areas:", calculate(radius, areaFn));
console.log("Circumferences:", calculate(radius, circumferenceFn));
console.log("Diameters:", calculate(radius, diameterFn));


// =====================================================
// 18. MAP, FILTER, REDUCE
// =====================================================
console.log("\n--- 18. MAP, FILTER, REDUCE ---\n");

const arrNums = [5, 1, 3, 2, 6];

// MAP - Transform each element
console.log("Original:", arrNums);
console.log("Double:", arrNums.map(x => x * 2));
console.log("Triple:", arrNums.map(x => x * 3));
console.log("Binary:", arrNums.map(x => x.toString(2)));

// FILTER - Keep elements that pass test
console.log("Odd numbers:", arrNums.filter(x => x % 2 !== 0));
console.log("Even numbers:", arrNums.filter(x => x % 2 === 0));
console.log("Greater than 3:", arrNums.filter(x => x > 3));

// REDUCE - Reduce to single value
const sumResult = arrNums.reduce((acc, curr) => acc + curr, 0);
console.log("Sum:", sumResult);

const maxResult = arrNums.reduce((acc, curr) => curr > acc ? curr : acc, 0);
console.log("Max:", maxResult);

// Working with objects
const usersData = [
    { firstName: "Akshay", lastName: "Saini", age: 26 },
    { firstName: "Donald", lastName: "Trump", age: 75 },
    { firstName: "Elon", lastName: "Musk", age: 50 },
    { firstName: "Deepika", lastName: "Padukone", age: 26 }
];

// Map - get full names
const fullNames = usersData.map(x => x.firstName + " " + x.lastName);
console.log("Full names:", fullNames);

// Filter - age > 30
const above30 = usersData.filter(x => x.age > 30);
console.log("Above 30:", above30.map(x => x.firstName));

// Reduce - count by age
const countByAge = usersData.reduce((acc, curr) => {
    if (acc[curr.age]) {
        acc[curr.age]++;
    } else {
        acc[curr.age] = 1;
    }
    return acc;
}, {});
console.log("Count by age:", countByAge);

// CHAINING - filter + map
const above30Names = usersData
    .filter(x => x.age > 30)
    .map(x => x.firstName);
console.log("Names above 30 (chained):", above30Names);


// =====================================================
// 19. PROMISES
// =====================================================
console.log("\n--- 19. PROMISES ---\n");

// Creating a Promise
function createOrder(cart) {
    return new Promise(function(resolve, reject) {
        // Simulate validation
        if (!cart || cart.length === 0) {
            const err = new Error("Cart is empty");
            reject(err);
        } else {
            // Simulate async operation
            setTimeout(() => {
                const orderId = "ORD_" + Math.floor(Math.random() * 10000);
                resolve(orderId);
            }, 100);
        }
    });
}

function proceedToPayment(orderId) {
    return new Promise(function(resolve, reject) {
        setTimeout(() => {
            resolve({ orderId: orderId, paymentStatus: "SUCCESS" });
        }, 100);
    });
}

// Using promises
const cart = ["shoes", "pants", "kurta"];

createOrder(cart)
    .then(function(orderId) {
        console.log("Order created:", orderId);
        return proceedToPayment(orderId);
    })
    .then(function(paymentInfo) {
        console.log("Payment done:", paymentInfo);
    })
    .catch(function(err) {
        console.log("Error:", err.message);
    });

// Promise states demo
const pendingPromise = new Promise((resolve) => {
    setTimeout(() => resolve("Done!"), 5000);
});
console.log("Pending promise:", pendingPromise);

const fulfilledPromise = Promise.resolve("Immediately resolved");
fulfilledPromise.then(val => console.log("Fulfilled:", val));

const rejectedPromise = Promise.reject(new Error("Immediately rejected"));
rejectedPromise.catch(err => console.log("Rejected:", err.message));


// =====================================================
// 20. FETCH API
// =====================================================
console.log("\n--- 20. FETCH API ---\n");

// Note: fetch only works in browser or Node 18+
// const GITHUB_URL = "https://api.github.com/users/akshaymarch7";

// fetch(GITHUB_URL)
//     .then(response => response.json())
//     .then(data => console.log("GitHub user:", data.login))
//     .catch(err => console.log("Fetch error:", err));

console.log("Fetch API demo (uncomment in browser):");
console.log("fetch(url).then(res => res.json()).then(data => ...)");


// =====================================================
// 21. PROMISE APIs
// =====================================================
console.log("\n--- 21. PROMISE APIs ---\n");

// Create test promises
const pa1 = new Promise(resolve => setTimeout(() => resolve("P1 Success"), 3000));
const pa2 = new Promise(resolve => setTimeout(() => resolve("P2 Success"), 1000));
const pa3 = new Promise(resolve => setTimeout(() => resolve("P3 Success"), 2000));

// Promise.all - waits for ALL, fails fast
console.log("Promise.all - waits for all promises:");
// Promise.all([pa1, pa2, pa3])
//     .then(results => console.log("all:", results))
//     .catch(err => console.log("all error:", err));

// Promise.allSettled - waits for all to settle
console.log("Promise.allSettled - returns all results:");
// Promise.allSettled([pa1, pa2, pa3])
//     .then(results => console.log("allSettled:", results));

// Promise.race - first to settle wins
console.log("Promise.race - first settled wins:");
// Promise.race([pa1, pa2, pa3])
//     .then(result => console.log("race:", result));

// Promise.any - first to fulfill wins
console.log("Promise.any - first fulfilled wins:");
// Promise.any([pa1, pa2, pa3])
//     .then(result => console.log("any:", result));

// Synchronous demo
Promise.resolve("Instant resolve").then(v => console.log("Quick demo:", v));


// =====================================================
// 22. ASYNC/AWAIT
// =====================================================
console.log("\n--- 22. ASYNC/AWAIT ---\n");

// async function always returns a promise
async function getData() {
    return "Namaste from async";
}

getData().then(res => console.log("async function returns:", res));

// await pauses until promise resolves
async function handlePromise() {
    console.log("Before await");

    const p = new Promise(resolve => {
        setTimeout(() => resolve("Promise resolved after 1s"), 1000);
    });

    const val = await p;  // Waits here
    console.log("After await:", val);
}

// handlePromise();  // Uncomment to test

// Multiple awaits
async function handleMultiplePromises() {
    const p1 = new Promise(resolve => setTimeout(() => resolve("First"), 500));
    const p2 = new Promise(resolve => setTimeout(() => resolve("Second"), 300));

    const val1 = await p1;
    console.log("val1:", val1);

    const val2 = await p2;
    console.log("val2:", val2);
}

// handleMultiplePromises();  // Uncomment to test

// Fetch with async/await
async function fetchUser() {
    try {
        const response = await fetch("https://api.github.com/users/akshaymarch7");
        const data = await response.json();
        console.log("Fetched user:", data.login);
    } catch (err) {
        console.log("Fetch error:", err);
    }
}

// fetchUser();  // Uncomment to test in browser


// =====================================================
// 23. THIS KEYWORD
// =====================================================
console.log("\n--- 23. THIS KEYWORD ---\n");

// In global space
console.log("this in global:", typeof this);

// In object method
const objThis = {
    a: 10,
    x: function() {
        console.log("this in method:", this);
    }
};
objThis.x();  // logs the object

// Arrow function doesn't have its own this
const objArrow = {
    a: 20,
    x: () => {
        console.log("this in arrow (inherits from enclosing scope):", typeof this);
    },
    y: function() {
        const arrowInside = () => {
            console.log("Arrow inside method - this.a:", this.a);
        };
        arrowInside();
    }
};
objArrow.x();
objArrow.y();  // 20 - inherits from y's this


// =====================================================
// 24. CALL, APPLY, BIND
// =====================================================
console.log("\n--- 24. CALL, APPLY, BIND ---\n");

const person1 = {
    firstName: "Akshay",
    lastName: "Saini"
};

const personB = {
    firstName: "Sachin",
    lastName: "Tendulkar"
};

function printFullName(hometown, state) {
    console.log(this.firstName + " " + this.lastName + " from " + hometown + ", " + state);
}

// call - invoke with individual arguments
console.log("Using call:");
printFullName.call(person1, "Dehradun", "Uttarakhand");
printFullName.call(personB, "Mumbai", "Maharashtra");

// apply - invoke with array of arguments
console.log("\nUsing apply:");
printFullName.apply(person1, ["Dehradun", "Uttarakhand"]);
printFullName.apply(personB, ["Mumbai", "Maharashtra"]);

// bind - returns new function, doesn't invoke
console.log("\nUsing bind:");
const printAkshay = printFullName.bind(person1, "Dehradun", "Uttarakhand");
const printSachin = printFullName.bind(personB, "Mumbai", "Maharashtra");

console.log("Bound functions created, now calling:");
printAkshay();
printSachin();

// Function borrowing
const calculator = {
    num: 10,
    double: function() {
        return this.num * 2;
    }
};

const anotherObj = { num: 5 };
console.log("\nFunction borrowing:");
console.log("Original:", calculator.double());  // 20
console.log("Borrowed:", calculator.double.call(anotherObj));  // 10


// =====================================================
// 25. FETCH API & HTTP METHODS
// =====================================================
console.log("\n--- 25. FETCH API & HTTP METHODS ---\n");

const API_URL = "https://jsonplaceholder.typicode.com";

// GET - Fetch single item
async function getPost(id) {
    try {
        const response = await fetch(`${API_URL}/posts/${id}`);
        const data = await response.json();
        console.log("GET Post:", data.title);
        return data;
    } catch (error) {
        console.log("Error:", error);
    }
}

// GET - Fetch list
async function getAllPosts() {
    const response = await fetch(`${API_URL}/posts`);
    const posts = await response.json();
    console.log("GET All Posts - Total:", posts.length);
    return posts;
}

// POST - Create new data
async function createPost(postData) {
    const response = await fetch(`${API_URL}/posts`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(postData)
    });
    const newPost = await response.json();
    console.log("POST Created:", newPost);
    return newPost;
}

// PUT - Full update
async function updatePost(id, postData) {
    const response = await fetch(`${API_URL}/posts/${id}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(postData)
    });
    const updatedPost = await response.json();
    console.log("PUT Updated:", updatedPost);
    return updatedPost;
}

// PATCH - Partial update
async function patchPost(id, updates) {
    const response = await fetch(`${API_URL}/posts/${id}`, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(updates)
    });
    const patchedPost = await response.json();
    console.log("PATCH Updated:", patchedPost);
    return patchedPost;
}

// DELETE - Remove data
async function deletePost(id) {
    const response = await fetch(`${API_URL}/posts/${id}`, {
        method: 'DELETE'
    });
    if (response.ok) {
        console.log("DELETE Success - Post", id, "deleted");
        return true;
    }
    return false;
}

// Demo - Run these examples (uncomment to test in browser)
console.log("API Examples (uncomment in browser to test):");
console.log("- getPost(1)");
console.log("- getAllPosts()");
console.log("- createPost({title: 'Test', body: 'Content', userId: 1})");
console.log("- updatePost(1, {id: 1, title: 'New', body: 'Body', userId: 1})");
console.log("- patchPost(1, {title: 'Only Title Changed'})");
console.log("- deletePost(1)");

// Quick test (uncomment one at a time)
// getPost(1);
// getAllPosts();
// createPost({ title: 'My Post', body: 'Hello World', userId: 1 });
// patchPost(1, { title: 'Updated Title' });
// deletePost(1);


// =====================================================
// 26. REAL WORLD CRUD EXAMPLE
// =====================================================
console.log("\n--- 26. CRUD OPERATIONS ---\n");

// Complete CRUD Service
const todoService = {
    baseUrl: `${API_URL}/todos`,

    async getAll() {
        const res = await fetch(this.baseUrl);
        return res.json();
    },

    async getById(id) {
        const res = await fetch(`${this.baseUrl}/${id}`);
        if (!res.ok) throw new Error('Not found');
        return res.json();
    },

    async create(todo) {
        const res = await fetch(this.baseUrl, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(todo)
        });
        return res.json();
    },

    async update(id, updates) {
        const res = await fetch(`${this.baseUrl}/${id}`, {
            method: 'PATCH',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(updates)
        });
        return res.json();
    },

    async delete(id) {
        await fetch(`${this.baseUrl}/${id}`, { method: 'DELETE' });
        return true;
    }
};

console.log("Todo Service methods: getAll(), getById(id), create(todo), update(id, updates), delete(id)");

// Test the service (uncomment to run)
// (async () => {
//     const todos = await todoService.getAll();
//     console.log("Todos:", todos.slice(0, 3));
//
//     const newTodo = await todoService.create({
//         title: 'Learn Fetch API',
//         completed: false,
//         userId: 1
//     });
//     console.log("Created:", newTodo);
//
//     const updated = await todoService.update(1, { completed: true });
//     console.log("Updated:", updated);
// })();


// =====================================================
// 27. HTTP STATUS CODES REFERENCE
// =====================================================
console.log("\n--- 27. HTTP STATUS CODES ---\n");

const statusCodes = {
    success: {
        200: "OK - Request successful",
        201: "Created - Resource created",
        204: "No Content - Success, no body"
    },
    clientError: {
        400: "Bad Request - Invalid syntax",
        401: "Unauthorized - Login required",
        403: "Forbidden - Access denied",
        404: "Not Found - Resource doesn't exist",
        422: "Unprocessable Entity - Validation error"
    },
    serverError: {
        500: "Internal Server Error",
        502: "Bad Gateway",
        503: "Service Unavailable"
    }
};

console.log("Common HTTP Status Codes:");
console.log("2xx Success:", Object.keys(statusCodes.success).join(", "));
console.log("4xx Client Error:", Object.keys(statusCodes.clientError).join(", "));
console.log("5xx Server Error:", Object.keys(statusCodes.serverError).join(", "));


// =====================================================
// END
// =====================================================
console.log("\n" + "=".repeat(50));
console.log("All examples completed!");
console.log("Open js-notes.html in browser for visual notes");
console.log("=".repeat(50));
