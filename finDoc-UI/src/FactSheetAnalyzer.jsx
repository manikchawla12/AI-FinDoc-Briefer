import React, { useState } from "react";
import "./App.css";

export default function FactSheetAnalyzer() {
    const [document, setDocument] = useState("");
    const [response, setResponse] = useState(null);
    const [loading, setLoading] = useState(false);

    const analyzeDocument = async () => {
        if (!document.trim()) return;

        setLoading(true);
        setResponse(null);

        try {
            const res = await fetch("http://localhost:8082/api/agents/process", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ document }),
            });

            const data = await res.json();
            setResponse(data);
        } catch (err) {
            console.error(err);
            alert("Backend not reachable. Check API and CORS.");
        }

        setLoading(false);
    };

    return (
        <div className="container">
            {/* Header */}
            <header className="header">
                <h1>AI Factsheet Analyzer</h1>
                <p>Multi-Agent Powered | Summary + Financial Insights</p>
            </header>

            <div className="grid">
                {/* LEFT PANEL */}
                <div className="card">
                    <h2>Paste Factsheet</h2>

                    <textarea
                        className="input-textarea"
                        placeholder="Paste factsheet or document text here..."
                        rows={12}
                        value={document}
                        onChange={(e) => setDocument(e.target.value)}
                    />

                    <button className="btn" onClick={analyzeDocument}>
                        Analyze Document
                    </button>

                    {loading && <p className="loading">Processing… please wait.</p>}
                </div>

                {/* RIGHT PANEL */}
                <div className="output-area">
                    {response?.summary && (
                        <div className="resultCard">
                            <h2>Summary</h2>
                            <pre className="output-text">{response.summary}</pre>
                        </div>
                    )}

                    {response?.analysis && (
                        <div className="resultCard">
                            <h2>Financial Analysis</h2>
                            <pre className="output-text">{response.analysis}</pre>
                        </div>
                    )}
                </div>
            </div>
        </div>
    );
}
