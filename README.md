## 🏗️ Architecture

```mermaid
flowchart LR
    Client --> Security
    Security --> Controller
    Controller --> Service
    Service --> Repository
    Repository --> PostgreSQL
```
