function saveProduct() {

    const product = {
        productId: document.getElementById("id").value,
        productName: document.getElementById("name").value
    };

    fetch("/api/products", {   // same backend, so no full URL needed
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(product)
    })
        .then(response => response.json())
        .then(data => {
            alert("Product saved successfully!");
            console.log(data);
        })
        .catch(error => console.error(error));
}