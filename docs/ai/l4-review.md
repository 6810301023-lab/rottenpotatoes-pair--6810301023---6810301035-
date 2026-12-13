# Review of assistant test-case draft

| บรรทัดในร่าง | ปัญหา | ตัดสิน : แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 7 (TC-01) | ตรงตาม contract (RP1 ก่อนวันเริ่มกฎ คืน false) | เก็บ |
| 8 (TC-02) | ค่าขอบวันสุดท้ายก่อนเริ่มกฎ (1968-10-31) ตรงตาม contract | เก็บ |
| 9 (TC-03) | ค่าขอบวันแรกที่เริ่มกฎ (1968-11-01) ตรงตาม contract | เก็บ |
| 10 (TC-04) | ค่ากลางหลังวันเริ่มกฎ (RP2) ตรงตาม contract | เก็บ |
| 11 (TC-05) | ตรงตาม @throws NullPointerException เมื่อ releaseDate เป็น null | เก็บ |
| 12 (TC-06) | ซ้ำ partition กับ TC-07 (กลุ่มก่อนวันขอบและไม่มี rating เหมือนกัน) | ตัด |
| 13 (TC-07) | ค่าขอบก่อนวันเริ่มกฎและไม่มี rating ตรงตาม contract | เก็บ |
| 14 (TC-08) | ค่าขอบวันเริ่มกฎและมี rating ตรงตาม contract | เก็บ |
| 15 (TC-09) | ค่ากลางหลังวันเริ่มกฎและมี rating ตรงตาม contract | เก็บ |
| 16 (TC-10) | ตรงตาม @throws เมื่อ releaseDate เป็น null และ rating เป็น null | เก็บ |
| 17 (TC-11) | ตรงตาม @throws เมื่อ releaseDate เป็น null แม้จะมี rating | เก็บ |
| ไม่มี (ตารางส่วนที่ 1) | ตาราง test case ขาดกรณี releaseDate ตั้งแต่ 1968-11-01 และ rating เป็น null (เช่น 1968-11-01, null) ซึ่ง @return ของ isAllowed ยังไม่สัญญากรณี false | เพิ่ม |
| 20 (ส่วนที่ 2: DP) | ระบุ partition ของ releaseDate ครบ 3 กลุ่ม (DP1, DP2, DP3) ตรงตาม contract | เก็บ |
| 21 (ส่วนที่ 2: RT) | ระบุ partition ของ rating ครบ 2 กลุ่ม (RT1, RT2) ตรงตาม contract | เก็บ |
| 22 (ส่วนที่ 2: BV) | ระบุค่าขอบ 1968-10-31 และ 1968-11-01 ตรงตาม contract | เก็บ |
| 25 (ส่วนที่ 3: ข้อ 1) | ถูกต้องที่ชี้ว่า isAllowed(1968-11-01, null) ยังไม่ถูกสัญญาใน @return จึงต้องไปแก้ contract ก่อนเขียน test | แก้ |
| 26 (ส่วนที่ 3: ข้อ 2) | ถูกต้องสำหรับค่ากลาง isAllowed(1997-12-20, null) ด้วยเหตุผลเดียวกัน แต่ซ้ำ partition กับข้อ 1 | ตัด |
| 27 (ส่วนที่ 3: ข้อ 3) | สมมติฐานเรื่องค่า enum Rating ใดๆ ให้ผลเหมือนกัน ตรงตาม contract | เก็บ |
| 28 (ส่วนที่ 3: ข้อ 4) | ถูกต้องที่ระบุว่ากฎปี 1930 เป็นของคลาส Movie และสะกดคำว่า her ตกตัว e (here) | เก็บ |

Counts: แก้ 1 ตัด 2 เพิ่ม 1 เก็บ 15
Contract changed: ReleasePolicy.java บรรทัด @return ของ isAllowed (แก้เป็น true if and only if ในขั้น 2d)