# Violin Blade (Forge 1.20.1)

สิ่งที่มีให้ในโปรเจกต์นี้
- ไอเท็ม 2 ชิ้น: ดาบว่องไว (swift_sword) และไวโอลิน (violin) ตีได้ทั้งคู่
- ดาบเปลี่ยนเป็นโมเดลคันชักเมื่ออยู่มือรอง + มือหลักถือไวโอลินเท่านั้น
- สูตรคราฟต์, ภาษา อังกฤษ/ไทย, texture ชั่วคราว 16x16

สิ่งที่ยังต้องทำเอง
1. โมเดล HD: ปั้นใน Blender → ส่งออก OBJ ไปไว้ใน models/item/obj/ → ใช้ violin.json.obj_example เป็นแบบ
2. Epic Fight: ท่าหมุนรอบตัวและ datapack ของอาวุธ (ต้องเปิดดูตัวอย่างจาก wiki/addon ของ Epic Fight ที่รองรับ 1.20.1)
   แล้วเปิด dependency ใน build.gradle และ mods.toml
