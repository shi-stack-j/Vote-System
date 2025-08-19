# 🎓 College Voting System – Backend

A **secure and feature-rich voting management backend** designed for college elections.  
This system enables **Admins** to manage elections, candidates, and students, while **Students** can vote and participate in a fair election process.  

Built using **Spring Boot**, it uses **Session-Based Authentication** (NOT JWT) and provides **role-based access control** for complete security.

---

## ✨ Key Features
✅ **Session-Based Authentication** for Students & Admins  
✅ **Role-Based Access Control** using `@PreAuthorize`  
✅ **Student & Admin Management**  
✅ **Election Management** (Create, Start, End, Reset)  
✅ **Candidate Approval & Management**  
✅ **Voting System with Real-Time Status**  
✅ **Winner Calculation & Storage**  
✅ **Profile Image Upload via Cloudinary**  
✅ **Granular Access Rules** (Section, Course, Session)  

---

## 🛠 Tech Stack
- **Spring Boot** (REST APIs)
- **Spring Security** (Role & Permission Management)
- **Hibernate/JPA** (ORM & Database)
- **Cloudinary API** (Image Handling)
- **Session-Based Authentication** (Stateful)

---

## 🔐 Security & Access Control
- **Authentication via Sessions** (not JWT)
- **Role Checks**:
  - `hasAuthority('ADMIN')` → Full admin control
  - `hasAuthority('STUDENT')` → Student features only
- **Conditional Access**:
  ```java
  @PreAuthorize("#studentId == authentication.principal.studentId")
  public ResponseEntity<?> ChangePassword(...);
  ```
- **Section/Course/Session checks** for election and data access.

---

## 📂 API Endpoints (Detailed)

---

### 🔑 **Authentication Controller** (`/Auth`)
Handles login and session management.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST** | `/StudentLogin` | Authenticate Student and start session. |
| **POST** | `/AdminLogin` | Authenticate Admin and start session. |
| **GET** | `/GetCurrentUser` | Get details of the logged-in user. |

---

### 🛡 **Admin Controller** (`/Admin`)
Admin-only operations: manage users & elections.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/GetAdmin?adminName={name}` | Get Admin details by username. |
| **POST** | `/CreateStudent` | Add a new student. |
| **POST** | `/CreateAdmin` | Add a new admin. |
| **GET** | `/GetAllStudents` | Fetch all students. |
| **GET** | `/GetStudentsCreated?adminName={name}` | Fetch students created by an Admin. |
| **DELETE** | `/ResetElectionForSession?session={session}` | Reset all elections in a session. |
| **DELETE** | `/ResetElectionForParticularPost?Post={post}` | Reset election for a specific post. |
| **DELETE** | `/ResetElectionForSessionPost?...` | Reset election for session + post. |
| **DELETE** | `/ResetElectionForSessionCourse?...` | Reset election for session + course. |
| **DELETE** | `/ResetElectionForSessionCourseSection?...` | Reset election for session + course + section. |
| **DELETE** | `/ResetElectionForSessionCourseSectionPost?...` | Reset election for session + course + section + post. |

---

### 👩‍🎓 **Student Controller** (`/Student`)
Student operations: profile, password, images, and class info.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/GetStudent?studentID={id}` | Get student details. |
| **DELETE** | `/DeleteStudent?studentId={id}` | Delete student (self or admin). |
| **PUT** | `/ChangePassword?studentId={id}` | Change password (requires old password). |
| **POST** | `/ApplyForPost` | Apply for a post with manifesto. |
| **POST** | `/UploadProfilePicture?studentID={id}` | Upload profile image. |
| **GET** | `/GetImage?studentID={id}` | Get student image URL. |
| **PUT** | `/UpdateImage?studentID={id}` | Update profile picture. |
| **DELETE** | `/DeleteStudentsOfCourseSection?...` | Delete students of a section in a session. |
| **DELETE** | `/DeleteStudentsOfCourse?...` | Delete students of a course in a session. |
| **GET** | `/GetAllStudentsOfSessionCourse?...` | Get students of session + course. |
| **GET** | `/GetAllStudentsOfSessionSectionCourse?...` | Get students of session + course + section. |
| **GET** | `/GetStudentsOfMyClass` | Get classmates of logged-in student. |
| **GET** | `/GetWinnersOfMyClass` | Get winners of the logged-in student’s class. |

---

### 🏅 **Candidate Controller** (`/Candidate`)
Candidate management and approval workflows.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/GetProfile?candidateId={id}` | Get candidate profile. |
| **GET** | `/GetApprovedStatus?candidateId={id}` | Get approval status of a candidate. |
| **GET** | `/GetUnApprovedCandidates` | Fetch all unapproved candidates. |
| **GET** | `/GetApprovedCandidates` | Fetch all approved candidates. |
| **POST** | `/ChangeApprovedStatus` | Toggle candidate approval status. |
| **GET** | `/GetApprovedCandidatesForPostForSession?...` | Approved candidates for a post in a session. |
| **GET** | `/GetUnApprovedCandidatesForPost?post={p}` | Unapproved candidates for a post. |
| **GET** | `/GetAllCandidatesForParticularPostSessionCourse?...` | All candidates for post + session + course. |
| **GET** | `/GetAllApprovedCandidatesForParticularPostSessionCourseSection?...` | Approved candidates for post + session + course + section. |
| **GET** | `/GetAllUnApprovedCandidatesForParticularPostSessionCourseSection?...` | Unapproved candidates for post + session + course + section. |
| **GET** | `/GetAllApprovedCandidatesForSessionPost?...` | Approved candidates for session + post. |
| **GET** | `/GetAllUnApprovedCandidatesForSessionPost?...` | Unapproved candidates for session + post. |
| **GET** | `/GetAllCandidatesForPostSession?...` | All candidates for post + session. |
| **GET** | `/GetAllCandidatesForMyClassPost?post={p}` | Candidates for logged-in student’s class. |

---

### 🗳 **Election Controller** (`/Election`)
Create and manage elections.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST** | `/CreateElection?adminName={name}` | Create a new election. |
| **PUT** | `/StartElection?...` | Start an election. |
| **PUT** | `/EndElection?...` | End an election. |
| **DELETE** | `/DeleteMapping?...` | Delete an election. |
| **GET** | `/GetElectionStatus?...` | Get election status for session + course + post. |
| **GET** | `/GetMyClassElectionStatus?post={p}` | Election status for logged-in student’s class. |
| **GET** | `/GetAllElectionForSession?session={s}` | All elections for a session. |

---

### ✅ **Voting Controller** (`/Vote`)
Vote casting and vote details.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST** | `/VoteToCandidate?candidateID={id}` | Cast vote to a candidate (only if approved). |
| **GET** | `/GetStudentVotesForParticularPost?...` | Votes given by a student for a post. |
| **GET** | `/GetAllVotesForParticularPost?post={p}` | All votes for a post. |
| **GET** | `/GetVoteToForParticularUser?studentID={id}` | Who a student voted for. |
| **GET** | `/GetVotesOfParticularCandidate?candidateID={id}` | All votes received by a candidate. |
| **GET** | `/GetAllVotesForParticularPostSessionSectionCourse?...` | Votes filtered by session, section, course, post. |

---

### 🏆 **Winner Controller** (`/Winner`)
Manage and store election results.

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/GetWinnerOfMyClass` | Get winners of the logged-in student’s class. |
| **GET** | `/GetWinnersForCourseSession?...` | Winners for session + course. |
| **GET** | `/GetWinnersForSessionPost?...` | Winners for session + post. |
| **GET** | `/GetWinnerForSession?...` | Winners for entire session. |
| **GET** | `/GetWinnerForSessionPostCourse?...` | Winners for session + post + course. |
| **POST** | `/SaveWinnersForSessionCoursePost?...` | Save winners for session + course + post. |
| **POST** | `/SaveWinnerForSessionCourseSectionPost?...` | Save winners for session + course + section + post. |

---

## ⚙️ Setup & Installation
1. Clone repository:
   ```bash
   git clone https://github.com/shi-stack-j/Vote-System.git
   ```
2. Configure **`application.properties`**:
   - Database (MySQL/PostgreSQL)
   - Cloudinary credentials
   - Session settings
3. Start application:
   ```bash
   mvn spring-boot:run
   ```

---

## ✅ Notes
- **Session-Based Authentication** ensures stateful login.
- **Students** can only vote during **active elections**.
- **Admins** have full control over elections and student management.
- Elections can be filtered by **Session, Course, Section, Post**.
- Profile pictures stored in **Cloudinary**.

---

