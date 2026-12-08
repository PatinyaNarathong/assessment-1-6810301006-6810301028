# Review of docs/ai/l4-testcases.md
Reviewers: PatinyaNarathong and Houngsakoun. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| บรรทัด 13: R1 requiresRating null -> NPE | ถูกต้องตาม `@throws NullPointerException` บรรทัด 27 ของ `ReleasePolicy.java` และอยู่ใน partition null | เก็บ |
| บรรทัด 14: R2 requiresRating 1968-10-31 -> false | ถูกต้อง เป็นค่าขอบวันสุดท้ายก่อนเข้ากฎ (off point) ตามตาราง 2.1 | เก็บ |
| บรรทัด 15: R3 requiresRating 1968-11-01 -> true | ถูกต้อง เป็นค่าขอบวันแรกที่เข้ากฎ (on point) ตามตาราง 2.1 | เก็บ |
| บรรทัด 16: R4 requiresRating 1968-11-02 -> true | ซ้ำกับ R7/R8 เพราะอยู่ใน partition `>= 1968-11-01` และไม่ใช่ค่าขอบของ contract | ตัด |
| บรรทัด 17: R5 requiresRating 1950-06-15 -> false | ถูกต้อง เป็นค่ากลางของ partition ก่อนวันขอบ (`< 1968-11-01`) | เก็บ |
| บรรทัด 18: R6 requiresRating 1920-01-01 -> false | ซ้ำกับ R5 (partition เดียวกัน) และ contract บรรทัด 11 ระบุว่ากฎปี 1930 อยู่ที่คลาส `Movie` ไม่เกี่ยวกับคลาสนี้ | ตัด |
| บรรทัด 19: R7 requiresRating 1995-07-04 -> true | ถูกต้อง เป็นค่ากลางของ partition ตั้งแต่วันขอบ (`>= 1968-11-01`) | เก็บ |
| บรรทัด 20: R8 requiresRating 1969-01-01 -> true | ซ้ำกับ R7 เพราะอยู่ใน partition `>= 1968-11-01` เหมือนกัน | ตัด |
| บรรทัด 21: R9 requiresRating 2100-01-01 -> true | ซ้ำกับ R7 เพราะ contract ไม่มีเพดานวันที่สูงสุด (no upper limit) | ตัด |
| บรรทัด 22: R10 requiresRating MPAA_START -> true | ซ้ำกับ R3 เพราะ `MPAA_START` มีค่าเท่ากับ `1968-11-01` | ตัด |
| บรรทัด 23: R11 requiresRating LocalDate.MIN -> false | เป็นเพียงค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำกับ R5 | ตัด |
| บรรทัด 24: R12 requiresRating LocalDate.MAX -> true | เป็นเพียงค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำกับ R7 | ตัด |
| บรรทัด 25: R13 (constant) read MPAA_START -> 1968-11-01 | ถูกต้อง ยืนยันค่าคงที่ `MPAA_START` บรรทัด 18 ของ `ReleasePolicy.java` | เก็บ |
| บรรทัด 31: A1 isAllowed (null, null) -> NPE | ถูกต้องตาม `@throws NullPointerException` บรรทัด 40 ของ `ReleasePolicy.java` | เก็บ |
| บรรทัด 32: A2 isAllowed (null, PG) -> NPE | ถูกต้อง ทดสอบกรณี `releaseDate` เป็น null แม้จะมี `rating` ระบุไว้ | เก็บ |
| บรรทัด 33: A3 isAllowed (1968-10-31, null) -> true | ถูกต้อง เป็นค่าขอบก่อนเข้ากฎ (off point) แบบไม่มี rating | เก็บ |
| บรรทัด 34: A4 isAllowed (1968-11-01, null) -> false | `@return` บรรทัด 39 ไม่ได้สัญญาว่าคืนค่า `false` เมื่อไม่มี rating ตั้งแต่วันที่ 1968-11-01 (ต้องเพิ่ม `@return` ใน contract ก่อน) | แก้: เพิ่มคำอธิบายใน Javadoc ของ `isAllowed` ว่าระบุ `false otherwise` แล้วจึงเก็บ test case นี้ |
| บรรทัด 35: A5 isAllowed (1968-11-02, null) -> false | ซ้ำกับ A10 เพราะอยู่ใน partition `>= 1968-11-01` แบบไม่มี rating และไม่ใช่ค่าขอบ | ตัด |
| บรรทัด 36: A6 isAllowed (1968-10-31, R) -> true | ถูกต้อง เป็นค่าขอบก่อนเข้ากฎ (off point) แบบมี rating | เก็บ |
| บรรทัด 37: A7 isAllowed (1968-11-01, R) -> true | ถูกต้อง เป็นค่าขอบวันแรกที่เข้ากฎ (on point) แบบมี rating | เก็บ |
| บรรทัด 38: A8 isAllowed (1950-06-15, null) -> true | ถูกต้อง เป็นค่ากลางของ partition ก่อนวันขอบ แบบไม่มี rating | เก็บ |
| บรรทัด 39: A9 isAllowed (1950-06-15, G) -> true | ถูกต้อง เป็นค่ากลางของ partition ก่อนวันขอบ แบบมี rating | เก็บ |
| บรรทัด 40: A10 isAllowed (1995-07-04, null) -> false | ถูกต้อง (เมื่อเพิ่ม `false otherwise` ใน contract แล้ว) เป็นค่ากลางของ partition ตั้งแต่วันขอบ แบบไม่มี rating | เก็บ |
| บรรทัด 41: A11 isAllowed (1995-07-04, G) -> true | ถูกต้อง เป็นค่ากลางของ partition ตั้งแต่วันขอบ แบบมี rating | เก็บ |
| บรรทัด 42: A12 isAllowed (1995-07-04, PG) -> true | ซ้ำกับ A11 เพราะ enum rating ทุกค่าอยู่ใน partition "มี rating (ไม่เป็น null)" เดียวกัน | ตัด |
| บรรทัด 43: A13 isAllowed (1995-07-04, PG-13) -> true | ซ้ำกับ A11 เพราะอยู่ใน partition "มี rating" เดียวกัน | ตัด |
| บรรทัด 44: A14 isAllowed (1995-07-04, R) -> true | ซ้ำกับ A11 เพราะอยู่ใน partition "มี rating" เดียวกัน | ตัด |
| บรรทัด 45: A15 isAllowed (1995-07-04, NC-17) -> true | ซ้ำกับ A11 เพราะอยู่ใน partition "มี rating" เดียวกัน | ตัด |
| บรรทัด 46: A16 isAllowed (1920-01-01, null) -> true | ซ้ำกับ A8 และกฎปี 1930 เป็นหน้าที่ของคลาส `Movie` ไม่เกี่ยวกับคลาสนี้ | ตัด |
| บรรทัด 47: A17 isAllowed (2100-01-01, null) -> false | ซ้ำกับ A10 เพราะอยู่ใน partition `>= 1968-11-01` แบบไม่มี rating | ตัด |
| บรรทัด 48: A18 isAllowed (MPAA_START, null) -> false | ซ้ำกับ A4 เพราะ `MPAA_START` คือ `1968-11-01` | ตัด |
| บรรทัด 49: A19 isAllowed (1969-01-01, null) -> false | ซ้ำกับ A10 เพราะอยู่ใน partition `>= 1968-11-01` แบบไม่มี rating | ตัด |
| บรรทัด 50: A20 consistency isAllowed(d, null) == !requiresRating(d) | ซ้ำกับ R1-R7 และ A1, A3-A4, A8, A10 ที่ทดสอบครบทุก partition แล้ว | ตัด |
| บรรทัด 62: ส่วนที่ 2 ค่าขอบ 1968-11-02 (first value inside upper partition) | ไม่ใช่ค่าขอบตามตาราง 2.1 ค่าขอบบนคือ `1968-11-01` (on point) ส่วน `1968-11-02` เป็นแค่ค่าทั่วไปใน partition | ตัด |
| บรรทัด 63: ส่วนที่ 2 Extra points (R6, R8, R9, R11, R12) | เป็นค่าซ้ำใน partition และค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract | ตัด |
| บรรทัด 74: ส่วนที่ 2 Boundary values ระบุ 1968-11-02 | ระบุ `1968-11-02` เป็น boundary value ซึ่งไม่ตรงกับตาราง 2.1 ที่มีแค่ `1968-10-31` และ `1968-11-01` | แก้: ตัด 1968-11-02 ออกจากรายการ boundary values |
| บรรทัด 79: ส่วนที่ 3 ข้อ 1 `isAllowed` returns false in which cases | ถูกต้อง ตรงตามปัญหาจริงของ contract บรรทัด 39 ที่ไม่ได้ระบุกรณีคืนค่า `false` ไว้ชัดเจน | เก็บ |
| บรรทัด 80: ส่วนที่ 3 ข้อ 2 Exception details | ถูกต้อง contract ระบุแค่ `NullPointerException` ไม่ได้บังคับข้อความ (message) ของ exception | เก็บ |
| บรรทัด 81: ส่วนที่ 3 ข้อ 3 Which null is reported when both arguments are null | ไม่จำเป็นต้องสงสัยเพราะ `rating` เป็น null ได้อย่างถูกต้องตาม `@param rating` บรรทัด 38 มีเพียง `releaseDate` ที่ห้าม null | ตัด |
| บรรทัด 82: ส่วนที่ 3 ข้อ 4 Extreme dates (LocalDate.MIN/MAX, ก่อน 1582) | ถูกต้อง contract ไม่ได้จำกัดช่วงปีต่ำสุดหรือสูงสุดของ `LocalDate` | เก็บ |
| บรรทัด 83: ส่วนที่ 3 ข้อ 5 Rating values beyond the five | เกินขอบเขตของ contract เพราะ `Rating` เป็น Java `enum` ที่จำกัดค่าไว้แน่นอนแล้ว | ตัด |
| บรรทัด 84: ส่วนที่ 3 ข้อ 6 Interaction with the 1930 rule | ถูกต้อง contract บรรทัด 11 ระบุชัดว่ากฎปี 1930 อยู่ที่ `Movie` และไม่นำมาคิดซ้ำที่นี่ | เก็บ |
| บรรทัด 85: ส่วนที่ 3 ข้อ 7 Time zones, calendar systems and time of day | ไม่เกี่ยวกับคลาสนี้เพราะพารามิเตอร์รับเป็น `LocalDate` ซึ่งไม่มีข้อมูลเวลาหรือโซนเวลาอยู่แล้ว | ตัด |
| บรรทัด 86: ส่วนที่ 3 ข้อ 8 Thread safety and repeatability | ถูกต้อง ตรงตาม contract บรรทัด 13 ที่ระบุว่าคลาสนี้ไม่มี state และเป็น pure functions | เก็บ |
| บรรทัด 89: ส่วนที่ 3 ข้อ A-1 สมมติฐาน `isAllowed` คืนค่า false | ถูกต้อง เป็นจุดที่ร่างจับได้ว่า contract ขาดคำอธิบาย `false otherwise` และตั้งสมมติฐานได้ตรงเจตนา | เก็บ |
| บรรทัด 90: ส่วนที่ 3 ข้อ A-2 สมมติฐานหนังมี rating ก่อน 1968-11-01 คืนค่า true | เป็นสิ่งที่ contract บรรทัด 39 ระบุไว้ชัดเจนอยู่แล้ว ("true if the movie has a rating or was released before...") ไม่ใช่เรื่องที่ contract ไม่ตัดสิน | ตัด |
| บรรทัด 91: ส่วนที่ 3 ข้อ A-3 สมมติฐาน `MPAA_START` คือ 1968-11-01 | ระบุไว้ชัดเจนในโค้ดบรรทัด 18 ของ `ReleasePolicy.java` แล้ว ไม่ใช่สมมติฐาน | ตัด |
| บรรทัด 92: ส่วนที่ 3 ข้อ A-4 สมมติฐานทดสอบทุกค่าใน enum | ถูกต้องที่วิเคราะห์ว่าทุกค่าใน enum อยู่ partition เดียวกัน แต่การใส่ A12-A15 เข้ามาทำให้ชุดทดสอบซ้ำซ้อน | เก็บ |
| บรรทัด 93: ส่วนที่ 3 ข้อ A-5 สมมติฐานความสอดคล้อง A20 | ซ้ำซ้อนกับการทดสอบราย partition ที่มีอยู่แล้ว | ตัด |
| บรรทัด 94: ส่วนที่ 3 ข้อ A-6 สมมติฐาน `LocalDate.MIN` และ `MAX` | นำไปสู่การสร้าง R11, R12 ที่ทดสอบค่าสุดขั้วของชนิดข้อมูลแทนที่จะเป็นค่าขอบของ contract | ตัด |

Kept: R2 (`requiresRating` วันที่ `1968-10-31`) และ R3 (`1968-11-01`) เพราะร่างจับคู่ค่าขอบ off point และ on point รอบวันเริ่มใช้ระบบ MPAA ได้แม่นยำตรงตามตาราง 2.1 และช่วยตรวจจับบั๊กประเภท off-by-one (`<` กับ `<=`) ได้จริง
Counts: แก้ 2 ตัด 26 เพิ่ม 0 เก็บ 22
Contract changed: บรรทัด 39 ของ ReleasePolicy.java (เพิ่ม `, false otherwise` ต่อท้าย `@return true if the movie has a rating or was released before November 1, 1968`)