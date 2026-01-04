function createAccount() {
  fetch("/api/bank/create", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      name: document.getElementById("name").value,
      balance: document.getElementById("balance").value,
      pin: document.getElementById("pin").value
    })
  })
  .then(res => res.json())
  .then(data => alert("Account created with ID: " + data.accountId));
}
