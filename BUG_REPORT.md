# Bug Report – Student Management App

**System under test:** Student management web app (Angular client + Spring Boot REST API), provided as part of the *Software Testing and Quality* university course.
**Test types:** API testing (Postman), UI testing (Selenium WebDriver), exploratory manual testing.
**Environment:** Windows 10, Chrome, API at `http://localhost:8080`, client at `http://localhost:4200`.

## Summary

| ID | Area | Title | Severity | Found by |
|---|---|---|---|---|
| BUG-01 | API | `PUT /student/{id}` overwrites the name with the branch value | High | Postman |
| BUG-02 | API | `DELETE /student/{id}` returns 200 but the student is not deleted | High | Postman |
| BUG-03 | UI | Add form accepts empty and invalid input | Medium | Selenium, manual |
| BUG-04 | UI | Letter "a" is appended to the student name after adding | Medium | Selenium |
| BUG-05 | UI | Branch column shows the student name instead of the branch | Medium | Selenium |
| BUG-06 | UI | Update button does nothing unless the branch is changed | High | Selenium, manual |
| BUG-07 | UI | Table shows wrong values after an update | High | Selenium |
| BUG-08 | UI | Updating a second student without changes overwrites its branch | High | Selenium, manual |

---

## API bugs

### BUG-01: `PUT /student/{id}` overwrites the name with the branch value
**Severity:** High

**Steps to reproduce**
1. `POST /student` with `{"studentId": 1, "studentName": "Ana", "studentEmail": "ana@example.com", "studentBranch": "BCA"}`
2. `PUT /student/1` with the same body, but `"studentName": "Ana K"`

**Expected:** `studentName` is `"Ana K"`.
**Actual:** `studentName` is `"BCA"`, the value of `studentBranch`. When the branch is lowercase (`"mca"`), it is stored in the name in uppercase (`"MCA"`). When the branch is empty, the name becomes empty.

**Failing tests:** `update 1`, `get new 1`, `update 3`, `update name 4`, `update name 5`, `update email 5`, `update branch 5`

### BUG-02: `DELETE /student/{id}` returns 200 but the student is not deleted
**Severity:** High

**Steps to reproduce**
1. `POST /student` to add a student with `studentId: 1`
2. `DELETE /student/1`, which returns `200 OK`
3. `GET /student/1`

**Expected:** Step 3 returns `404 Not Found`, and deleting the same student again also returns `404`.
**Actual:** Step 3 returns `200 OK` with the student's data. The second delete also returns `200`, and the total number of students does not decrease.

**Failing tests:** `get after delete`, `delete again by id 1`, `get all after delete`, `get all end`

---

## UI bugs

### BUG-03: Add form accepts empty and invalid input
**Severity:** Medium

**Steps:** Open *Add Student* and click *Submit* with all fields empty. Then try a too-short name (`Lea`) and an invalid email (`lea123`).
**Expected:** The form shows validation errors, since the fields are marked *Required*, and no student is created.
**Actual:** A student is created in both cases: one with empty data, and one with the invalid name and email.

**Tests:** `Add5EmptyTest`, `Add6InvalidTest`

### BUG-04: Letter "a" is appended to the student name after adding
**Severity:** Medium

**Steps:** Add a student with the name `Vlado Petrovic`.
**Expected:** The table shows `Vlado Petrovic`.
**Actual:** The table shows `Vlado Petrovica`.

**Failing test:** `Add2checkNameTest`, which fails with `Expected: is "Vlado Petrovic" but: was "Vlado Petrovica"`

### BUG-05: Branch column shows the student name instead of the branch
**Severity:** Medium

**Steps:** Add a student and select the branch `BCA`.
**Expected:** The *Branch* column shows `BCA`.
**Actual:** The *Branch* column shows the student name, with the extra "a" from BUG-04.

**Failing test:** `Add4checkBranchTest`

### BUG-06: Update button does nothing unless the branch is changed
**Severity:** High

**Steps:** Click *Update* on a student, change only the name and/or the email, and click *Update* in the dialog.
**Expected:** The data is saved and a confirmation message is shown.
**Actual:** Nothing happens. The button works only when a new branch is selected as well.

**Tests:** `Update8NameEmailTest`, `Update9checkNameEmailTest`

### BUG-07: Table shows wrong values after an update
**Severity:** High

**Observed behavior after a successful update (when the branch is changed):**
- The new email is **never** shown in the table, whatever combination of fields is changed.
- If the branch (and optionally the email) is changed, the branch value is written into the *Name* column (see BUG-01), and the *old* branch value is shown in the *Email* column.
- If the name and the branch are changed, the name is overwritten as above, and the *new name* is shown in the *Email* column.

**Tests:** `Update10WithBranchTest`, `Update11checkBranchTest`, `Update12chechEmailAfterBranchTest`, `Update13chechNameAfterBranchTest`

### BUG-08: Updating a second student without changes overwrites its branch
**Severity:** High

**Steps**
1. Update student A and change its branch, for example to `MCA`.
2. Click *Update* on student B and confirm without changing anything.

**Expected:** Student B stays unchanged.
**Actual:** Student B's branch is changed to the branch from the last update (`MCA`).

**Tests:** `Update15secondEmptyTest`, `Update16checkTest`