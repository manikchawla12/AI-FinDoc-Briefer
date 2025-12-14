# 📊 Multi-Agent Factsheet Analyzer (React + Spring Boot + Azure OpenAI)

This project is an **end-to-end AI-powered financial factsheet analyzer** built using:

- ⚛️ **React** (UI)
- 🎨 **Pure CSS responsive design**
- ☕ **Spring Boot backend**
- 🤖 **Azure OpenAI GPT-4o multi-agent architecture**

The system uses **two AI agents**:

### 🧠 Agent 1 — Document Briefer  
Summarizes any financial factsheet into concise bullet points.

### 🧮 Agent 2 — Financial Insights Analyzer  
Provides:
- Key insights  
- Risks  
- Opportunities  
- Trend analysis  
- Business health  
- Short-term outlook  

---

## 🚀 Features

- Paste any stock factsheet or financial document  
- Real-time summary + financial analysis  
- Fully responsive UI (mobile/tablet/desktop)  
- Beautiful card-based layout  
- Separation of concerns: UI + backend + AI agents  
- Works with **Azure OpenAI** (GPT-4o / GPT-4o-mini)

---

## 🧩 Tech Stack

### 🖥 Frontend
- React (Vite)
- Pure CSS (no Tailwind, no Bootstrap)
- Fetch API for backend calls

### 🔧 Backend
- Spring Boot (Java 17)
- Azure OpenAI SDK
- Multi-Agent orchestration layer

---

## 📦 How to Run (Frontend)

```bash
cd finDoc-UI
npm install
npm run dev
