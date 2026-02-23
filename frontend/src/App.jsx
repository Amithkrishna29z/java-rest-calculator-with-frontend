import { useState } from "react";

 function App() {
  
  const [a, setA] = useState("");
  const [b, setB] = useState("");
  const [result, setResult] = useState("");
  const [error, setError] = useState("");

  const BASE_URL = "http://localhost:8080/jaxrs-calculator/api/calculator";

  const callApi=async (operation) => {
    setError("");
    setResult("");

    if(a === "" || b === "") {
      setError("Please enter both numbers.");
      return;
    }

    try {
      const response = await fetch(`${BASE_URL}/${operation}?a=${a}&b=${b}`);
      if(!response.ok) {
        throw new Error("Server error");
      }
      const data = await response.json();
      setResult(data);
    }
    catch(error) {
      setError(error.message);
    }
  }

  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center">
      <div className="bg-white shadow-lg rounded-xl p-6 w-full max-w-md">
        <h1 className="text-2xl font-bold text-center mb-4"> Calculator</h1>

        <div className="space-y-3">
          <input
            type="number"
            placeholder="Enter first number"
            value={a}
            className="w-full border rounded px-3 py-2"
            onChange={(e) => setA(e.target.value)}
          />

          <input
            type="number"
            placeholder="Enter second number"
            value={b}
            className="w-full border rounded px-3 py-2"
            onChange={(e) => setB(e.target.value)}
          />
        </div>
        <div className="grid grid-cols-2 gap-3 mt-4">
          <button
            onClick={() => callApi("add")}
            className="bg-blue-500 text-white py-2 rounded hover:bg-blue-600"
          >
            Add
          </button>
          <button
            onClick={() => callApi("sub")}
            className="bg-green-500 text-white py-2 rounded hover:bg-green-600"
          >
            Sub
          </button>
          <button
            onClick={() => callApi("mul")}
            className="bg-purple-500 text-white py-2 rounded hover:bg-purple-600"
          >
            Mul
          </button>

          <button
            onClick={() => callApi("div")}
            className="bg-red-500 text-white py-2 rounded hover:bg-red-600"
          >
            Div
          </button>
        </div>

        {result && (
          <div className="mt-4 text-center text-lg font-semibold text-green-700"> Result: {result}</div>
        )}

        {error && (
          <div className="mt-4 text-center text-red-600">{error}</div>
        )}
      </div>
    </div>
  );

  
}

export default App;