# Rotten Potatoes (310-2205 วิศวกรรมซอฟต์แวร์ 2/2569)

![ci](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/actions/workflows/ci.yml/badge.svg)

เว็บรายชื่อหนังของชมรมหนังในหมู่บ้าน: ค้นหนังจากชื่อ อ่านและเขียนรีวิว และให้ผู้ดูแลเพิ่มหนังพร้อมรายละเอียดจาก The Movie Database (TMDb)
ทีม: 6810301023-lab (A) และ Jirattapol (B) ตามที่ผู้สอนแจ้งให้ใช้ repository รายคู่นี้เป็นงานของทีม

- board ของทีม: https://github.com/users/Jirattapol/projects/1
- ตารางความเสี่ยง: อยู่ในหัวข้อตารางความเสี่ยงด้านล่าง

## Vision

- **สำหรับ** สมาชิกชมรมหนังในหมู่บ้าน
- **ผู้ซึ่ง** หาหนังที่อยากดูไม่เจอ และอยากรู้ว่าสมาชิกคนอื่นคิดอย่างไรก่อนดู
- **Rotten Potatoes คือ** เว็บรายชื่อหนังของชมรม
- **ที่ช่วย** ให้สมาชิกค้นหนังจากชื่อบางส่วน อ่านและเขียนรีวิวด้วยดาวและข้อความ และให้ผู้ดูแลเพิ่มหนังโดยดึงรายละเอียดจาก TMDb
- **ต่างจาก** รายชื่อเดิมที่ผู้ดูแลต้องพิมพ์ข้อมูลหนังเองทุกเรื่อง และไม่มีที่เก็บความเห็นของสมาชิก
- **ข้อจำกัด:** สมาชิกไม่ต้อง login และระบบไม่เก็บอีเมลหรือข้อมูลส่วนตัว มีแค่ชื่อเล่นในรีวิว

หลักฐานจากลูกค้า: [`docs/intent/product-interview.md`](docs/intent/product-interview.md) และ [`docs/intent/product.md`](docs/intent/product.md)
customer proxy คือ Claude (AI) รับบทผู้ปกครองที่ดูแลชมรมหนัง ตามที่ผู้สอนอนุญาต การยืนยัน story ทีละข้อและลำดับอยู่ใน [`docs/ai/backlog-review.md`](docs/ai/backlog-review.md)

## Backlog และลำดับ

จัดลำดับสองรอบ (Wiegers & Beatty, 2013): รอบแรกแบ่งเป็น High, Medium, Low ตามความสำคัญและความเร่งด่วน ซึ่งคือ Iteration 1, 2, 3
รอบสองเรียงในกลุ่มตามคุณค่าต่อลูกค้า customer proxy ยืนยันลำดับนี้วันที่ 2026-12-22

| ลำดับ | Issue | story | points | priority | iteration |
|---|---|---|---|---|---|
| 1 | [#11](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/11) | Search movies by title | 2 | High | It-1 |
| 2 | [#13](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/13) | Read a movie's reviews | 2 | High | It-1 |
| 3 | [#12](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/12) | Write a review for a movie | 3 | High | It-1 |
| 4 | [#14](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/14) | Add a movie by hand | 2 | Medium | It-2 |
| 5 | [#15](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/15) | Fill in movie details from TMDb | 3 | Medium | It-2 |
| 6 | [#16](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/16) | Remove a rude review | 1 | Low | It-3 |

ทุกข้อไม่เกิน 3 points จึงไม่มีข้อที่ต้องแยก (Fox & Patterson, 2021, p. 213)
story ที่ยังไม่ยืนยันอยู่ใน Icebox: [#17](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/17) Edit my own review และ [#18](https://github.com/6810301023-lab/rottenpotatoes-pair--6810301023---6810301035-/issues/18) See the average stars of a movie

## Velocity

velocity คือผลรวม points ของ story ที่ customer proxy ยอมรับ (Accepted) ในหนึ่ง iteration ไม่นับ story ที่ Delivered (Fox & Patterson, 2021, pp. 213-216)

| iteration | story | points ที่วางแผน | velocity (points ที่ Accepted) |
|---|---|---|---|
| It-0 (Lab L3 ถึงกิจกรรม A1) | ยังไม่มี story ของทีมที่ทำเสร็จ | - | 0 |
| It-1 | #11, #13, #12 (กลุ่ม High) | 7 | รอจบ iteration |

It-0 ยังไม่มี velocity ให้เทียบ ทีมจึงประมาณ It-1 ไว้ 7 points ตามกลุ่ม High
เมื่อจบ It-1 ทีมจะเติมค่าจริง แล้วใช้ค่านั้นวางแผน It-2

## ตารางความเสี่ยง

| # | ความเสี่ยง | โอกาส | ผลกระทบ | mitigation | เจ้าของ |
|---|---|---|---|---|---|
| 1 | คอมพิวเตอร์ของ A เสีย งานจึงตกอยู่ที่เครื่องของ B เครื่องเดียว | เกิดแล้ว | สูง | A review และ approve ผ่านเบราว์เซอร์ บันทึกใน PR ว่าใครพิมพ์งาน และหาเครื่องให้ A ก่อนเริ่มเขียนโค้ดของ It-1 | A |
| 2 | customer proxy เป็น AI จึงอาจไม่ตรงกับความต้องการของชมรมจริง | กลาง | สูง | ให้ผู้สอนหรือสมาชิกชมรมจริงดู story กลุ่ม High ก่อนนับเป็น Accepted | B |
| 3 | API key ของ TMDb รั่ว หรือ TMDb ใช้ไม่ได้ | กลาง | กลาง | เก็บ key ใน environment variable ห้าม commit ใช้ TMDb จำลองใน test และมี sad path ให้พิมพ์เอง (#15) | B |
| 4 | Moviegoer จาก L2 เก็บอีเมล ขัดกับข้อจำกัดเรื่องข้อมูลส่วนตัว | สูง | กลาง | เอาช่อง email ออกก่อนทำ #12 | A |
| 5 | ทีมมี 2 คนและมีสอบกลางภาคสัปดาห์ที่ 8 | สูง | กลาง | It-1 วางไว้แค่กลุ่ม High (7 points) | A และ B |

ความเสี่ยงอันดับหนึ่งคือข้อ 1

## สรุปงานของ Iteration 0

- intent ของทีมและบทสัมภาษณ์ customer proxy commit ก่อนร่าง backlog
- story 6 ข้อผ่าน SMART มี points และจัดลำดับแล้ว ส่วนอีก 2 ข้ออยู่ใน Icebox
- Lo-Fi storyboard อยู่ใน [`docs/lofi/`](docs/lofi/)
- feature ที่รันใน CI อยู่ใน [`src/test/resources/features/`](src/test/resources/features/)
- CI เขียว: `./mvnw -B verify` ได้ 47 tests และ 0 Checkstyle violations
- board มี 6 คอลัมน์ตั้งแต่ Icebox ถึง Accepted พร้อม label points และ iteration

## การใช้ AI

ผู้สอนอนุญาตให้ใช้ AI ได้ ทีมใช้ Claude (Anthropic) และบันทึกทุกครั้งไว้ใน [`docs/AI_LOG.md`](docs/AI_LOG.md)
- ร่าง backlog และการตรวจ: [`docs/ai/backlog-prompt.txt`](docs/ai/backlog-prompt.txt), [`backlog-draft.md`](docs/ai/backlog-draft.md) และ [`backlog-review.md`](docs/ai/backlog-review.md)
- รับบท customer proxy ตามที่ผู้สอนอนุญาต
- ช่วยร่าง storyboard, จัดรูปแบบโค้ดให้ผ่าน Checkstyle และร่าง README หัวข้อนี้
- ทีมอ่านทุกบรรทัด ตรวจกับ intent และ SMART และรัน `./mvnw -B verify` เอง

## อ้างอิง

- Fox, A., & Patterson, D. (2021). *Engineering software as a service: An agile approach using cloud computing* (2nd ed.). Pogo Press. ใช้กับเกณฑ์ SMART, points, การแยก story และ velocity (pp. 209-216)
- Wiegers, K., & Beatty, J. (2013). *Software requirements* (3rd ed.). Microsoft Press. ใช้กับการจัดลำดับตามความสำคัญและความเร่งด่วน (pp. 316-320)

---

## ส่วนของ template รายวิชา

Template repository for Lab L1 (310-2205 Software Engineering, semester 2/2569).

## เริ่มที่นี่ (Start here)

1. เข้าสู่ระบบ GitHub แล้วกดปุ่ม **Use this template** ด้านขวาบน เลือก **Create a new repository**
2. Owner = บัญชีของคุณ, Repository name = `rottenpotatoes-<รหัสนักศึกษา>`, Public, ไม่ติ๊ก Include all branches แล้วกด **Create repository from template**
3. เปิด IntelliJ IDEA กด **Clone Repository**, เลือก GitHub ด้านซ้าย, เลือก repository ใหม่ของคุณ, กด Clone แล้วกด **Trust Project**
4. เปิด Terminal ใน IntelliJ แล้วรัน `./mvnw -B verify` (Windows: `mvnw.cmd -B verify`) ต้องจบด้วย `BUILD SUCCESS`
5. ทำ Lab L1 ตามสไลด์ แล้วกรอก `docs/L1.md`

(Sign in, use this template to create `rottenpotatoes-<student id>` under your own account, clone it in IntelliJ IDEA, run `./mvnw -B verify`, then follow the L1 slides.)

## วิธี build

How to build. Requires JDK 25 (check with `java -version`).

```bash
./mvnw -B verify      # macOS / Linux
mvnw.cmd -B verify    # Windows
```

## โครงสร้าง

Project structure.

```
.devcontainer/devcontainer.json   ตั้งค่า Dev Container / Codespaces (JDK 25)
.github/workflows/ci.yml          CI: build + test + coverage ทุกครั้งที่ push
.mvn/wrapper/, mvnw, mvnw.cmd     Maven Wrapper (ไม่ต้องติดตั้ง Maven เอง)
docs/L1.md                        lab passport ของ L1 ที่ต้องกรอก
docs/AI_LOG.md                    บันทึกการใช้ AI
pom.xml                           ไฟล์ build: Java 25, Spring Boot 4.1.2, JaCoCo, Checkstyle
src/main/java/.../Greeting.java   class ตัวอย่างให้ build เขียวตั้งแต่วันแรก
src/test/java/.../GreetingTest.java  test ตัวอย่าง (JUnit 6 + AssertJ)
```

## L1 checklist

Lab L1 checklist.

- [ ] build เขียว: `./mvnw -B verify` ผ่านบนเครื่องของคุณ (build is green)
- [ ] commit แดง: เพิ่ม `FizzBuzzTest` แล้ว commit ตอนที่ test ยังไม่ผ่าน (red commit)
- [ ] commit เขียว: เขียน `FizzBuzz` ให้ test ผ่าน แล้ว commit (green commit)
- [ ] push แล้ว CI เขียวบน GitHub (push and CI is green)
- [ ] กรอก `docs/L1.md` ครบ (lab passport filled in)

## ที่มาของเครื่องมือ

Where the tools come from. ทุกรายการดาวน์โหลดจากผู้พัฒนาโดยตรงผ่าน HTTPS (checked 6 Nov 2026).

| เครื่องมือ (tool) | ผู้ดูแล (maintainer) | แหล่ง (source) |
|---|---|---|
| JDK 25 Eclipse Temurin | Eclipse Adoptium | adoptium.net; Windows `winget install EclipseAdoptium.Temurin.25.JDK`; macOS `brew install --cask temurin@25` |
| Git | Git project, Git for Windows | git-scm.com (macOS: Xcode Command Line Tools) |
| IntelliJ IDEA (free, unified since 2025.3) | JetBrains | jetbrains.com/idea |
| Apache Maven 3.9.11 | Apache Software Foundation | `mvnw` downloads it from repo.maven.apache.org and checks the SHA-256 pinned in `.mvn/wrapper/maven-wrapper.properties` |
| Spring Boot 4.1.2, JUnit 6.0.3, AssertJ 3.27.7, Mockito 5.23.0, JaCoCo 0.8.14, maven-checkstyle-plugin 3.6.0 | Spring team (Broadcom), JUnit, AssertJ, Mockito, EclEmma, Apache Maven, Checkstyle | Maven Central, versions from the Spring Boot BOM (`./mvnw dependency:tree`) |
| GitHub Actions `actions/checkout@v7`, `actions/setup-java@v6`, `actions/upload-artifact@v7` | GitHub | github.com/actions |
| Dev container `mcr.microsoft.com/devcontainers/java:25`; VS Code extensions Extension Pack for Java (Microsoft), Spring Boot Tools (VMware), Cucumber (Cucumber) | Microsoft, VMware, Cucumber | mcr.microsoft.com, marketplace.visualstudio.com |

ถ้าเพิ่ม dependency ใหม่ ให้ตรวจผู้ดูแลและแหล่งแบบเดียวกัน แล้วบันทึกใน `docs/L1.md` (Before adding a dependency, check its maintainer and source the same way and record it.)

## นโยบาย AI ขั้น R0

AI policy, level R0: ถามให้ AI อธิบายได้ แต่ห้ามวางcode หรือ test ที่ AI เขียนให้ และให้เขียนบรรทัด `AI used for: … / none` ใน `docs/L1.md`
(Ask AI to explain, never paste AI-written code or tests; record it in the `AI used for:` line.)
