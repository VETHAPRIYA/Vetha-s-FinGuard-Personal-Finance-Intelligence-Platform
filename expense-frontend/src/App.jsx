import { useEffect, useState } from "react";

export default function App() {

    const [expenses, setExpenses] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetch("http://localhost:8080/mywallet/expenses")
            .then(res => {
                if (!res.ok) {
                    throw new Error("API failed: " + res.status);
                }
                return res.json();
            })
            .then(data => {
                console.log("API DATA:", data);
                setExpenses(data);
                setLoading(false);
            })
            .catch(err => {
                console.error("Fetch error:", err);
                setExpenses([]);
                setLoading(false);
            });
    }, []);

    return (
        <div style={{ padding: 40 }}>
            <h1>My Expenses</h1>

            {loading && <p>Loading...</p>}

            {!loading && expenses.length === 0 && (
                <p>No expenses found</p>
            )}

            {Array.isArray(expenses) && expenses.map(e => (
                <div key={e.id} style={{
                    border: "1px solid #ccc",
                    padding: 15,
                    marginBottom: 15,
                    width: 350
                }}>
                    <h3>{e.title}</h3>
                    <p>Amount: ₹{e.amount}</p>
                    <p>Category: {e.category}</p>
                    <p>Date: {e.date}</p>
                    <p>Note: {e.note}</p>
                </div>
            ))}
        </div>
    );
}
