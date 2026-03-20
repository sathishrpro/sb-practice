Here’s your content cleanly formatted in **Markdown (MD)**:

````md
## 1️⃣ H2 Console Not Opening

### Cause
- The H2 console URL in the browser was pointing to a file-based database (`/home/XX/testdb`) instead of your in-memory DB.
- Spring Boot H2 auto-config works only if you access the correct JDBC URL.

### Fix
Use in-memory database in `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
````

* In browser, open: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
* Make sure JDBC URL is exactly `jdbc:h2:mem:testdb`.

---

## 2️⃣ 404 on `/students`

### Cause

* Controller was annotated with `@Controller` instead of `@RestController`.
* `@Controller` expects view templates, so returning JSON caused Spring to look for a JSP page → 404.
* `@GetMapping("/")` mapped only `/students/` (with trailing slash), so `/students` failed.

### Fix

Change to `@RestController`:

```java
@RestController
@RequestMapping("/students")
public class StudentController { ... }
```

Remove trailing slash in `@GetMapping`:

```java
@GetMapping
public List<Student> get() { ... }
```

---

## 3️⃣ POST JSON Returning All Nulls

### Cause

* DTO had public fields but no `@RequestBody` annotation → Spring assumed form-data, not JSON.
* Jackson couldn’t map the request JSON to DTO → all fields null.

### Fix

Add `@RequestBody` on POST method parameter:

```java
@PostMapping("/add")
public Student create(@RequestBody CreateStudentDTO createStudentDTO) { ... }
```

* Now Jackson maps JSON keys to DTO fields automatically.

---

## 4️⃣ H2 / File-Based DB Errors

### Cause

* Initially the JDBC URL was file-based, and the DB file didn’t exist.
* H2 error: *“Database … not found, either pre-create it…”*

### Fix

* Switched to in-memory database: `jdbc:h2:mem:testdb`
* No files needed, tables auto-created by Hibernate.

---

## 5️⃣ Minor Best Practice Points

* DTO with public fields works with `@RequestBody`, but best practice is:

  * Make fields `private`
  * Add getters and setters
* Spring Boot 4.x milestone versions caused issues with H2 console → switched to stable `3.5.12`.

---

## ✅ Result After Fixes

* H2 console opens at [http://localhost:8080/h2-console](http://localhost:8080/h2-console) and shows tables.
* `GET /students` returns JSON list.
* `POST /students/add` with JSON creates new students correctly.
* Hibernate auto-creates the `students` table in memory.
* No more 404 or “database not found” errors.

```
```

