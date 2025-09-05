import React, { useState } from "react";
import axios from "axios";

export default function Checkout() {
  const [itemsJson, setItemsJson] = useState("[]");
  const [total, setTotal] = useState(0);

  const handleCheckout = async () => {
    try {
      const token = localStorage.getItem("token");
      const res = await axios.post(
        "http://localhost:8080/api/orders/create",
        { itemsJson, total },
        { headers: { Authorization: `Bearer ${token}` } }
      );
      alert("Order placed successfully: " + res.data.id);
    } catch (err) {
      alert("Error placing order");
    }
  };

  return (
    <div>
      <h2>Checkout</h2>
      <textarea
        value={itemsJson}
        onChange={(e) => setItemsJson(e.target.value)}
      />
      <br />
      <input
        type="number"
        value={total}
        onChange={(e) => setTotal(e.target.value)}
      />
      <br />
      <button onClick={handleCheckout}>Place Order</button>
    </div>
  );
}
