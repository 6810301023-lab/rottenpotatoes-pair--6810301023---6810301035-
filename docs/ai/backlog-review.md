# Review of the backlog draft (backlog-draft.md)

ตรวจโดย Jirattapol ร่วมกับ Claude เทียบทุกบรรทัดกับ docs/intent/product.md และ SMART
Issue #11 และ #12 สร้างก่อน product.md เพื่อใช้ทำ storyboard จึงตรวจซ้ำกับ intent นี้แล้ว ตรงกับ S1 และ S3

| บรรทัดในร่าง | ปัญหา | ตัดสิน |
|---|---|---|
| 17: "newest first" (S2) | intent ไม่ได้บอกลำดับของรีวิว เป็นสมมติฐานข้อ 1 | แก้: ถาม customer proxy (ตอบว่าใหม่สุดก่อน) |
| 26: "the review is shown as Anonymous" (S3) | ไม่ใส่ชื่อเล่นไม่ใช่ความผิดพลาด จึงไม่ใช่ sad path | แก้: ย้ายเป็นเกณฑ์ happy |
| 40: "and poster" (S5) | intent ขอแค่รายละเอียดของหนัง ไม่ได้ขอภาพ poster (สมมติฐานข้อ 4) | ตัด |
| 40: "choose one of the matches" (S5) | หนังชื่อเดียวกันมีได้หลายปี เป็นสมมติฐานข้อ 3 | แก้: ถาม customer proxy (ตอบว่าให้ผู้ดูแลเลือกเอง) |
| 41: sad path ของ S5 | ไม่มีกรณีที่ rating จาก TMDb ไม่ใช่ห้าค่าของ Rotten Potatoes (ข้อกังวลข้อ 4) | แก้: เพิ่ม sad path ให้ rating ว่างไว้ให้ผู้ดูแลเลือก |
| 50: S7 Edit my own review | เป็น open question ข้อ 1 ลูกค้ายังไม่ตัดสิน | เก็บใน Icebox ยังไม่ยืนยัน |
| 57: S8 See the average stars | เป็น open question ข้อ 2 ลูกค้ายังไม่ตัดสิน | เก็บใน Icebox ยังไม่ยืนยัน |
| 64: S9 Filter search results by rating | intent ไม่ได้ขอ และการกรองตาม rating ทำแล้วใน L3 (Issue #5) | ตัด |
| 73: สมมติฐานข้อ 2 (หลายรีวิวต่อเรื่อง) | intent ไม่ได้บอก | แก้: ถาม customer proxy (ตอบว่าเขียนได้หลายรีวิว) |
| 79: ข้อกังวลข้อ 1 (Moviegoer เก็บ email) | ขัดกับ constraint ที่ไม่เก็บข้อมูลส่วนตัว | เก็บ: ทีมต้องเปลี่ยน Moviegoer ตอนเขียนโค้ด |
| 81: ข้อกังวลข้อ 3 (API key ของ TMDb) | ถูกต้อง ห้าม commit key | เก็บ |

Counts: แก้ 5 ตัด 2 เก็บ 4 (รวม S7 และ S8 ที่เก็บใน Icebox)

## SMART ของ story ที่เข้า Backlog

| story | Issue | S | M | A | R | T |
|---|---|---|---|---|---|---|
| S1 Search movies by title | #11 | ค้นจากชื่อบางส่วน | ตรวจด้วย scenario ได้ | ทำได้ใน 1 iteration | ปัญหาข้อ 1 ของ intent | points:2 |
| S2 Read a movie's reviews | #13 | รีวิวของหนังหนึ่งเรื่อง | ตรวจด้วย scenario ได้ | ทำได้ใน 1 iteration | ปัญหาข้อ 1 ของ intent | points:2 |
| S3 Write a review | #12 | ดาว 1 ถึง 5 กับข้อความ | ตรวจด้วย scenario ได้ | ทำได้ใน 1 iteration | outcome ของ intent | points:3 |
| S4 Add a movie by hand | #14 | ชื่อ rating วันที่ คำอธิบาย | ตรวจด้วย scenario ได้ | ทำได้ใน 1 iteration | outcome ของ intent | points:2 |
| S5 Fill in details from TMDb | #15 | ดึงรายละเอียดจากชื่อ | ตรวจด้วย scenario ได้ (TMDb จำลอง) | ทำได้ใน 1 iteration | ปัญหาข้อ 2 ของ intent | points:3 |
| S6 Remove a rude review | #16 | ลบรีวิวหนึ่งรายการ | ตรวจด้วย scenario ได้ | ทำได้ใน 1 iteration | outcome ของ intent | points:1 |

ขอบเขต: entity 3 ชนิดคือ Movie, Review และ Moviegoer บทบาทผู้ใช้ 2 แบบคือ moviegoer และ club admin
การเชื่อมต่อภายนอก 1 จุดคือ The Movie Database (TMDb)

## การยืนยันของ customer proxy (2026-12-22)

customer proxy คือ Claude (AI) รับบทผู้ปกครองที่ดูแลชมรมหนัง ตามที่ผู้สอนอนุญาต ยืนยันทั้ง 6 เรื่องตามตารางบน
แล้วเรียงตามคุณค่าต่อลูกค้า:

1. #11 Search movies by title: สมาชิกใช้บ่อยที่สุด
2. #13 Read a movie's reviews: เป็นเหตุผลหลักที่สมาชิกเข้ามาดู
3. #12 Write a review: ถ้าไม่มีคนเขียน ก็ไม่มีรีวิวให้อ่าน
4. #14 Add a movie by hand: ผู้ดูแลยังพิมพ์เองได้ระหว่างรอ TMDb
5. #15 Fill in details from TMDb: ช่วยผู้ดูแลประหยัดเวลา แต่ต้องมีการเพิ่มหนังก่อน
6. #16 Remove a rude review: เกิดไม่บ่อย

S7 และ S8 อยู่ใน Icebox จนกว่าลูกค้าจะตอบ open questions
