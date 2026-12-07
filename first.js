let password;
let attempts = 0;

while (password != 12345 && attempts < 3) {
    password = Number(prompt("Enter the password:"));
    attempts++;
}

if (password == 12345) {
    alert("Login Success!");
} else {
    alert("Too many attempts!");
}