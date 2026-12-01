# Review of docs/ai/l3-draft.md
Reviewers: PatinyaNarathong and Houngsakoun. Checked against docs/intent/movie-filter.md and SMART.

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด หรือเก็บ |
|---|---|---|
| 21: "REQ-7: When no movie has the chosen rating, the catalog returns an empty result" | ตอบ open question ข้อ 1 แทนลูกค้า | แก้: ถาม customer proxy |
| 19: "REQ-5: Movies with the same release date keep a stable, deterministic order" | ลูกค้าไม่ได้ขอ และ deterministic เป็นคำของโค้ด ผู้ใช้ทดสอบไม่ได้ | ตัด |
| 49: "### Story 3: Private use" | เป็นข้อจำกัดใน Constraints ของ intent ไม่ใช่ story ใหม่ | แก้: เป็นข้อจำกัดของ story 1 และ 2 |
| 111: "C1: ... exact-match filtering means choosing PG shows no G movies" | ข้อกังวลที่ถูกต้อง ผู้ปกครองอาจพลาดหนังที่ลูกดูได้ | เก็บ |

Kept: C1 ที่บอกว่าเลือก PG แล้วไม่เห็นหนัง G เพราะเป็นคำถามที่ต้องถามลูกค้าจริง
Counts: แก้ 2 ตัด 1 เก็บ 1
Customer proxy: ใช้คำตอบของ customer proxy ใน Lab L3 หน้า 10 ยืนยันบัตรทั้งสามใบ 2026-12-01