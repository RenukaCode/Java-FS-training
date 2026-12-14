function showMessage(){
    alert("Welcome to external Javascript");
}
console.log("Js is connected successfully");

let x = 2;
let y = 3;
let z = x+y;
console.log(z);            // 5

var a = 56;
console.log(a);            // 56
var a = 78;                // in var, u can redeclare variable
console.log(a);            // 78

let b = 10;
b = 20;                    // in let, u cannot redeclare variable
console.log(b);           // 20

const c = 4;                   // can't redeclare
console.log(c)           // Error throws due to not allowing of reassigning


document.getElementById("heading").innerHTML="Welcome to Js Page";
document.getElementById("ptag").innerHTML="CHECKING";

document.getElementById("heading").textContent = "Hello!";
document.getElementById("heading").style.color = "olive";
document.getElementById("heading").style.backgroundColor = "skyblue";

function greet(){
    let a = 10
    let b =30
    let c = a+b
    document.getElementById("calc").innerHTML = c;
}

// Outer function that creates a bank account
        function bankAccount() {

            // Private variable: stores the account balance
            // It cannot be accessed directly from outside this function
            let balance = 1000;

            // Inner function to deposit ₹500
            function deposit() {

                // Increase the balance by ₹500
                balance += 500;
            }

            // Inner function to withdraw ₹200
            function withdraw() {

                // Decrease the balance by ₹200
                balance -= 200;
            }

            // Inner function to check the current balance
            function checkBalance() {

                // Get the HTML element using its ID
                // Update its content with the current balance
                document.getElementById("result").innerHTML =
                    "Balance: ₹" + balance;
            }

            // Return the inner functions as an object
            // These functions retain access to the balance variable
            return {
                deposit,
                withdraw,
                checkBalance
            };
        }

        // Call bankAccount() and store its returned object
        const account = bankAccount();

        // Global function called when the Deposit button is clicked
        function deposit() {

            // Call the deposit function returned by bankAccount()
            account.deposit();
        }

        // Global function called when the Withdraw button is clicked
        function withdraw() {

            // Call the withdraw function returned by bankAccount()
            account.withdraw();
        }

        // Global function called when the Check Balance button is clicked
        function checkBalance() {

            // Call the checkBalance function returned by bankAccount()
            account.checkBalance();
        }

const btn = document.getElementById("btn");
const heading1 = document.getElementById("heading1");
const input = document.getElementById("input");
btn.addEventListener("click", function(){
    heading1.innerHTML = "Clicked finally.";
    heading1.style.color = "green";
});
heading1.addEventListener("mouseover", function(){
    heading1.style.color = "red";
});
input.addEventListener("input", function(){
    console.log(input.value);
})



const parent = document.getElementById("fruitlist");
const selected = document.getElementById("selected");
parent.addEventListener("click", function(event){
    if(event.target.tagName === "BUTTON"){
        console.log(event.target.innerText);
        selected.innerHTML = "selected fruit is: " + event.target.innerText;
    }
})
//  Explanation:
// - parent.addEventListener() attaches one listener to the parent.
// - event contains information about the event.
// - event.target identifies the actual element that was clicked.
// - tagName checks whether the clicked element is a button.
// - innerText gets the button's visible tex 



// Arrow fn syntax is:  "const fnName = (params) => code;"
const btn1 = document.getElementById("btn1");
const res = document.getElementById("res");
const add = (a,b) => a + b;
btn1.addEventListener("click", ()=>{
    let ans = add(10,20);
    res.innerHTML = ("Answer is: "+ ans);
})


// ARRAYS
const demo = document.getElementById("demo");
const arr = ["Desire", "Volvo", "Porshe", "BMW"];
demo.innerHTML = arr;


// CallBack 
function displayMessage(callback){     // Function that accepts another function as an argument
    callback();                        // Calls the function passed as an argument
}
function greet(){
    document.getElementById("show").innerHTML = "Welcome Students!";
}
document.getElementById("btn3").addEventListener("click", ()=>{
    displayMessage(greet);            // Passes greet as a callback function (without parentheses)
})
// How it works:
// 1. User clicks the Click Me button.
// 2. addEventListener() detects the click event.
// 3. displayMessage(greet) calls the displayMessage() function.
// 4. greet is passed as a callback function.
// 5. callback() executes greet().
// 6. The message Hello Students! appears on the webpage.
// Important: greet passes the function, whereas greet() executes the function immediately. 



//Promise 
function doTask(){                                                       // Function that performs an asynchronous task
    return new Promise((resolve, reject) =>{                            // Creates and returns a Promise with resolve and reject
        setTimeout(()=>{                                               // Delays execution by 2 seconds
            resolve("Task completed successfully");                   // Marks the Promise as fulfilled and returns a success message
        }, 2000);
    });
}
document.getElementById("btn4").addEventListener("click", ()=>{
    document.getElementById("msg").innerHTML = "Please Wait";
    doTask()
        .then((message)=>{
            document.getElementById("msg").innerHTML = message;      // Displays the success message

        })
        .catch((error)=>{                                           // Executes if the Promise is rejected
            document.getElementById("msg").innerHTML = error;      // Displays the error message
        });
});
// .then()	Handles success
// .catch()	Handles errors
// .finally()	Runs after completion, whether success or failure



// Async Await Example
function getData(){
    return new Promise((resolve)=>{
        setTimeout(()=>{
            resolve("Student data loaded.");
        },2000);
    });
}
async function showData(){                              // async makes this function return a Promise
    document.getElementById("res2").innerHTML = "Loading...";
    const datas = await getData();                        // await pauses this function until getData() Promise resolves
                                                          // After 2 seconds, the returned value is stored in data
    document.getElementById("res2").innerHTML=datas;
}
document.getElementById("btn5").addEventListener("click", showData);



// Fetch API example
async function getStudents(){
    try{
        const response = await fetch("https://jsonplaceholder.typicode.com/users");
        if(!response.ok){                                     // Checks whether the HTTP response was successful
            throw new Error("Failed to fetch students");     // Throws an error if the request fails
        }
        const data = await response.json();                 // Converts the API response into JavaScript JSON data
        const container = document.getElementById("students");
        container.innerHTML = "";                         // Clears previous student data before displaying new data
        data.forEach((student) => {                       // Loops through each student object received from the API
            const card = document.createElement("div");           // Creates a new div for each student

            const heading = document.createElement("h3");
            heading.textContent = student.name;
            const email = document.createElement("p");
            email.textContent = student.email;
            card.append(heading, email);
            container.appendChild(card);                  // Adds the student card to the main container
        });
    }
    catch(error){                  // Executes if any error occurs inside the try block
        console.log("Error: ", error.message);
        document.getElementById("students").textContent = "Unable to load student data";        // Displays an error message on the webpage
    }
}
document.getElementById("btn6").addEventListener("click", getStudents);           // Calls getStudents() when the button is clicked