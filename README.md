# Lab 7: Triển khai CI Pipeline với Jenkins, Maven, Nexus & SonarQube

[![Lab 7 CI Verification](https://github.com/tudavid9a-stack/devops-lab7-ci-demo/actions/workflows/ci.yml/badge.svg)](https://github.com/tudavid9a-stack/devops-lab7-ci-demo/actions/workflows/ci.yml)

## Thông tin Sinh viên
- **Họ và tên:** Lê Anh Tú
- **Lớp:** KTPM K22B
- **MSSV:** DTC235180185
- **GitHub:** https://github.com/tudavid9a-stack

## Kiến trúc CI Pipeline

```text
GitHub Push ─▶ Jenkins Checkout ─▶ Maven Build (mvn clean compile)
                                        │
                                        ▼
Nexus Repository ◀─ Package (.jar) ◀─ SonarQube Scan ◀─ JUnit 5 Test (6/6)
```

## Cấu trúc thư mục

```text
devops-lab7-ci-demo/
├── .github/workflows/ci.yml        # GitHub Actions kiểm thử Maven CI tự động
├── docker-compose.yml              # Stack Jenkins (8080) + Nexus (8081) + SonarQube (9000)
├── Jenkinsfile                     # Declarative CI Pipeline 6 stages (root)
├── ho_ten_mssv.txt                 # Thông tin sinh viên
└── sample-java-app/
    ├── Jenkinsfile                 # Declarative CI Pipeline 6 stages (Script Path)
    ├── pom.xml                     # Maven + JUnit 5 + SonarQube Scanner
    └── src/
        ├── main/java/com/devops/lab7/
        │   ├── Calculator.java
        │   └── Main.java
        └── test/java/com/devops/lab7/
            └── CalculatorTest.java # 6 unit tests với JUnit 5
```

## Hướng dẫn chạy local (khi có Docker Desktop & Maven)

1. **Khởi động stack Jenkins + Nexus + SonarQube:**
   ```bash
   docker compose up -d
   docker exec lab7-jenkins cat /var/jenkins_home/secrets/initialAdminPassword
   docker exec lab7-nexus cat /nexus-data/admin.password
   ```
2. **Test dự án Java/Maven:**
   ```bash
   cd sample-java-app
   mvn clean test
   ```
3. **Cấu hình Jenkins:**
   - Truy cập `http://localhost:8080`, cài plugins: `Pipeline: Stage View`, `SonarQube Scanner`, `Nexus Artifact Uploader`, `Config File Provider`.
   - Tools: thêm Maven `M3` (Install automatically) và JDK `JDK21` (`/opt/java/openjdk`).
   - Credentials:
     - `sonarqube-token` (Secret text từ SonarQube `http://localhost:9000`)
     - `nexus-credentials` (Username/Password từ Nexus `http://localhost:8081`)
     - Managed Config File `maven-settings-nexus`
   - Tạo Pipeline Job `DevOps-Lab7-CI-Pipeline` trỏ tới repo `https://github.com/tudavid9a-stack/devops-lab7-ci-demo.git`, Script Path: `sample-java-app/Jenkinsfile`.
4. **Dọn dẹp sau khi hoàn thành:**
   ```bash
   docker compose down
   ```
