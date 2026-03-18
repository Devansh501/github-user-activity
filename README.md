<div align="center">
  <h1>🚀 GitHub User Activity CLI</h1>
  <p>A high-performance Java tool to monitor real-time GitHub events directly from your terminal.</p>

  <img src="https://img.shields.io/badge/Java-21%2B-blue?style=for-the-badge&logo=openjdk" alt="Java Version">
  <img src="https://img.shields.io/badge/Dependency-Gson-green?style=for-the-badge" alt="Gson">
  <img src="https://img.shields.io/badge/API-GitHub%20v3-lightgrey?style=for-the-badge&logo=github" alt="GitHub API">
</div>

<hr />

### 🛠️ Core Features

* **Activity Tracking**: Monitors `PushEvent`, `IssuesEvent`, `PullRequestEvent`, `WatchEvent`, and `CreateEvent`.
* **Deep Payload Parsing**: Extracts action types like *opened*, *closed*, or *merged* from nested JSON objects.
* **Relative Time**: Precise calculation of elapsed time (e.g., *"2 hours and 15 minutes ago"*).
* **Resilience**: Graceful handling of `404 Not Found` users and network connection timeouts.

---

### 💻 Tech Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java 21+ (HttpClient & java.time) |
| **JSON Parser** | [Google Gson](https://github.com/google/gson) |
| **Source** | GitHub REST API v3 |

---

### 🚀 Build and Run

#### 1. Build from Source (IntelliJ IDEA)
1. Navigate to **File > Project Structure > Artifacts**.
2. Click **+** → **JAR** → **From modules with dependencies**.
3. Set **Main Class** to `Main`.
4. Ensure `MANIFEST.MF` is pointed to `src/main/resources`.
5. Execute **Build > Build Artifacts > Build**.

#### 2. Run the JAR
Execute the generated artifact from your terminal:

```bash
# General Syntax
java -jar github-user-activity.jar <username>

# Example
java -jar github-user-activity.jar Devansh501
