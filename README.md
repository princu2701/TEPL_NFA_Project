# 🧪 QA Testing Report – TEPL NFA System (BPAAS V2.0)

## 📌 Project Overview
This repository documents my QA testing work on the **TEPL – NFA System (Business Process Automation as a Service V2.0)**.  
The system is designed to handle **CAPEX/OPEX workflows**, user/role management, approvals, delegations, and audit-driven processes.  

**Status:** 🚧 *Testing in Progress*  

---

## 🎯 Scope of Testing

- **Manual Testing**:  
  Covered end-to-end workflows across modules including:
  - User Management  
  - Approval Workflow (Initiator → HOD → PMO → CFO, etc.)  
  - Delegation  
  - Dashboard & Search  
  - Email Templates  
  - NFA Creation (forms, limits, validation, revoke, reject, refer)  

- **Automation Testing**:  
  - Due to time constraints, automation is being focused **only on the Admin Module**.  
  - Tools & Frameworks: `Java + Selenium`, `TestNG`, `Maven`, `Page Object Model (POM)`.  
  - CI/CD planned with Jenkins.  

---

## 🐞 Major Bug Clusters Identified

### 1. **Delegation Issues**
- Reciprocal (vice versa) delegation allowed 🚨  
- Same user can delegate to multiple users for same period  
- Active cases not shown to delegated users  
- Current delegation wrongly appears in delegation history  
- Delegation file handling issues (stuck file, missing validation)  

### 2. **Role & Workflow Integrity**
- Admin can change user roles mid-case  
- Role changes not reflected in approval matrix immediately  
- Workflow continues even after invalid role updates  

### 3. **Dashboard & Search**
- Search results not resetting after clearing keywords  
- Wrong error messages for empty search  
- Inconsistent “In Progress” counts  
- Date filters not working at all  

### 4. **Document Management**
- Same document upload allowed multiple times  
- Rejected case docs can still be deleted (audit/compliance gap)  
- 20MB upload allowed instead of 3MB SRS limit  

### 5. **Email Templates**
- Unlimited “Add Body” clicks possible  
- Generic error handling: always shows *“Failed, please try again”*  
- Update feature not working consistently  

### 6. **Session & Security**
- Browser forward/backward allows re-entry after logout  
- Incognito login reuses old session without authentication  
- Session invalidation missing  

### 7. **General Functional Issues**
- “Save as Draft” active without mandatory data  
- Title character limits mismatch (150 vs. SRS 200)  
- Revoked cases still actionable for approvers (design clarification needed)  

---

## 📑 Detailed Bug Reports

All bugs have been tracked and documented in detail with:
- Unique Bug IDs
- Severity & Priority levels
- Steps to Reproduce
- Expected vs Actual Results
- Impact & Suggested Fix

👉 [View Full Bug Report (Google Sheets)](https://docs.google.com/spreadsheets/d/1PWea-81ntAkPfPWKdArJxvU0Uk-oxv3cvsBAAoOiA_w/edit?usp=sharing)

---

## 🔍 Testing Approach

- **Requirement Analysis** – Read SRS in detail to derive validation rules.  
- **Scenario-Driven Testing** – Focused on edge cases like delegation loops, incomplete workflows, invalid role changes.  
- **Exploratory Testing** – Found multiple hidden UI/UX issues (hover effects, random buffering, stale state issues).  
- **Bug Reporting** – Logged all bugs in structured template with:
  - Title, Module, Severity/Priority  
  - Steps to Reproduce  
  - Expected vs Actual Results  
  - Impact + Suggested Fix  

---

## 🛠 Tech Stack & Project Setup

- **Language:** Java  
- **Automation Tool:** Selenium WebDriver  
- **Framework:** TestNG  
- **Design Pattern:** Page Object Model (POM) with PageFactory  
- **Build Tool:** Maven  
- **Config:** `config.properties` for environment handling  
- **IDE:** IntelliJ IDEA  

### 📂 Project Structure
- `AdminPage/` → Page classes for Admin module (MDM, Dashboard, Delegation, Email Template)  
- `AllTestClasses/` → Test class packages (Admin test suites)  
- `ApproverPackage/` → Approver-related page/tests  
- `BaseTest/` → Base classes and setup configuration  
- `InitiatorPackage/` → Initiator-specific pages/tests  
- `LoginHandling/` → LoginPage object and handling  
- `Utils/` → PropertyReader and utility classes  
- `resources/TestSelConfig/` → Config properties (URLs, credentials, environment setup)  

This modular structure ensures:  
- High maintainability  
- Scalability for future modules  
- Separation of test logic (Admin, Initiator, Approver flows)  

---

## ▶️ How to Run Tests

```bash
# 1. Clone the repository
git clone <repo-link>
cd NFTEPL

# 2. Install dependencies via Maven
mvn clean install

# 3. Run tests using Maven + TestNG
mvn test

# 4. (Optional) Run specific test suite
mvn -Dtest=AdminTestClass1 test

# Reports will be generated under /target folder

## 📊 Current Status

- **Modules Covered (Manual):** ~80%  
- **Automation:** Admin Module only (in progress)  
- **Total Bugs Logged:** 50+ (clustered for dev handoff)  
- **Severity Distribution:**  
  - Critical (P0): Session mgmt, Delegation not working, Role change mid-case  
  - High (P1): Document deletion post-rejection, Wrong workflow role reflection  
  - Medium/Low: UI state issues, hover effects, filter validations  

---

## 🚀 Next Steps

- Complete Admin module automation test suite.  
- Expand automation to Delegation + Dashboard modules.  
- Regression testing on fixes (critical bugs first).  
- Final UAT readiness report.  

---

## ✨ Key Takeaway
> This project is **still in progress** but already highlights deep QA insights:  
> - I think critically beyond test cases (workflow integrity, compliance, audit trails).  
> - I balance **functional + usability + security testing**.  
> - I’m comfortable combining **manual + automation** efforts under time constraints.  

---

👤 **Author:** QA Tester  
📅 **Timeline:** Ongoing (2025)  


---

✅ Now every single word is inside the same markdown block.  
Do you also want me to **add a small severity-wise bug count table** (Critical, High, Medium, Low) so recruiters get a quick glance of your testing impact?
