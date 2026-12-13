JPA සහ Hibernate කියන්නේ?
Java වලින් SQL ලියන්න ගියොත් ගොඩක් code ලියන්න වෙනවා. JPA කියන්නේ “Java objects, database rows බවට ස්වයංක්‍රීයව හරවන” ක්‍රමයක් (ORM). 
Hibernate කියන්නේ ඒක ක්‍රියාත්මක කරන library එක (Spring Boot එකේ එක්කම එනවා).

Java: Student object  ◄────── Hibernate ──────►  Database: students table එකේ row එකක්

ඔයා studentRepository.save(student) කිව්වාම, Hibernate එකම INSERT INTO students ... SQL එක ලියලා run කරනවා.
ඔයාට SQL ලියන්න වෙන්නේ නෑ.

Spring Data JPA
Repository එකට class එකක් ලියන්නේ නැතුව interface එකක් විතරක් ලියන්න දෙනවා. Spring එකම ඒකේ code එක හදනවා:

Controller → Service → StudentRepository (interface) → Hibernate → MySQL
Spring එකම implementation එක හදනවා

<dependencies> ඇතුලේ මේ දෙක add කරන්න, ඊට පස්සේ Maven Reload (🔄):

<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>



Dependency	                                මොකටද
spring-boot-starter-data-jpa	          JPA + Hibernate + Spring Data (repositories)
mysql-connector-j	                      Java app එකට MySQL එක්ක කතා කරන්න ඕන driver එක

Version දාන්න ඕනේ නෑ, Spring Boot parent එකම හරි version එක තෝරනවා.

4. පියවර 3: Database connect කරමු (application.properties)
   src/main/resources/application.properties (⚠️ target එකේ එක නෙවෙයි, Day 6 දී ඉගෙන ගත්තා 😉) එකට මේවා add කරන්න:

# ---- Database connection ----
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

# ---- JPA / Hibernate ----
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


පේළියෙන් පේළියට:

පේළිය	                                         තේරුම
spring.datasource.url	                        කොහේ තියෙන, කුමන database එකටද connect වෙන්නේ. localhost:3306 = ඔයාගේ computer එකේ MySQL (default port 3306), student_db = ඒ database නම
username	                                    MySQL user (root)
password	                                    MySQL password. ${DB_PASSWORD} කියන්නේ "මේක properties file එකේ ලියන්නේ නෑ, DB_PASSWORD කියන environment variable එකෙන් ගන්න" කියන එක
ddl-auto=update	                                Hibernate එකට table එක නැත්නම් හදන්න, තියෙනවා නම් අවශ්‍ය වෙනස්කම් විතරක් කරන්න කියනවා
show-sql=true	                                Hibernate හදන SQL queries console එකේ පෙන්නනවා (ඉගෙන ගන්න ගොඩක් වටිනවා)


ඇයි password එක මෙතන ලියන්නේ නැත්තේ?
ඔයා daily GitHub එකට push කරනවා. application.properties එකේ password එක ලිව්වොත්, ඒක ලෝකෙටම පෙනෙනවා. ඒ නිසා real projects වල password එක file එකෙන් පිටත තියාගන්නවා (environment variable). IntelliJ එකේ ඒක දාන හැටි:

1. උඩ දකුණේ FirstSpringAppApplication dropdown → Edit Configurations...
2. FirstSpringAppApplication තෝරන්න.
3. Modify options → Environment variables තෝරන්න.
4. Environment variables කොටුවේ ලියන්න: DB_PASSWORD=ඔයාගේ_mysql_password
OK.
(මේක අමතක වුණොත් ඔයා දන්න Could not resolve placeholder 'DB_PASSWORD' error එක එනවා 😄. ඒකෙන් තේරෙනවා Day 3 එකේ දේම.)


Annotation	                             තේරුම
@Entity	                                "මේ class එක database table එකකට සම්බන්ධයි"
@Table(name = "students")	            Table එකේ නම students
@Id	                                     මේ field එක Primary Key (හැම row එකක්ම අනන්‍යව හඳුනාගන්න ඒක)
@GeneratedValue(strategy = IDENTITY)	id එක database එකම auto-increment කරනවා (1, 2, 3...). අපි setId() කරන්න ඕනේ නෑ


Fields වලට (name, age ආදිය) වෙනම annotation ඕනේ නෑ. Hibernate ඒවා automatically columns කරනවා.

⚠️ Default constructor (public Student() {}) එක අනිවාර්යයෙන් තියෙන්න ඕනේ. Hibernate එකට object හදන්න ඒක ඕන. (ඔයාගේ class එකේ දැනටමත් තියෙනවා.)

⚠️ Default constructor (public Student() {}) එක අනිවාර්යයෙන් තියෙන්න ඕනේ. Hibernate එකට object හදන්න ඒක ඕන. (ඔයාගේ class එකේ දැනටමත් තියෙනවා.)


ඔව්, body එක හිස්! 😮 JpaRepository<Student, Long> extend කළාම මේ methods ඔක්කොම free ලැබෙනවා:

Method	                      කරන්නේ
save(student)	           අලුත් එකක් හෝ වෙනස් කරපු එකක් save කරනවා
findAll()	               හැම student කෙනෙක්ම
findById(id)	           එක student කෙනෙක් (Optional)
existsById(id)	           ඒ id එකට student කෙනෙක් ඉන්නවද (true/false)
deleteById(id)	           මකනවා
count()                 	මුළු ගණන
<Student, Long>           කියන්නේ: "මේ repository එක Student entity එකට, ඒකේ id type එක Long."

ඔයාගේ Service එකේ studentRepository.findAll(), findById(id), save(student) call කරන තැන් වලට වෙනසක් කරන්න ඕනේ නෑ (නම් එකමයි).


⭐ වැදගත් Points (Interview)
JPA = Java objects ↔ database tables ක්‍රමයේ specification එක (ORM). Hibernate = ඒකේ implementation එක.
@Entity = table එකකට සම්බන්ධ class එක. @Id = primary key.
JpaRepository<Entity, IdType> extend කළාම CRUD methods ස්වයංක්‍රීයව ලැබෙනවා.
ddl-auto values: update (අවශ්‍ය වෙනස්කම් විතරක්), create (හැම වතාවෙම මකලා අලුතින් හදනවා ⚠️), validate (පරීක්ෂා විතරයි), none. Production එකේ update/create පාවිච්චි කරන්නේ නෑ (validate හෝ none).
Layers වල වාසිය: Day 5 එකේ කිව්වා වගේ, database එකට මාරු වුණාම Repository එක (සහ පොඩි Service වෙනසක්) විතරයි වෙනස් වුණේ. Controller එක අත ගැහුවේ නෑ. 🎯
Passwords code/properties file එකේ hard-code කරන්නේ නෑ. Environment variables පාවිච්චි කරනවා.
Interview ප්‍රශ්න: “JPA සහ Hibernate වෙනස?”, “@GeneratedValue මොකටද?”, “ddl-auto values?”


   