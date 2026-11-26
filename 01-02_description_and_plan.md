# Lab 02: คลาส AirPurifier (ข้อ 1–2)

## ข้อ 1: อธิบายคลาส AirPurifier

| หมวด | สมาชิก | เหตุผล |
|---|---|---|
| instance variables | model, isOn, fanSpeed (0–3), pm25 | แต่ละเครื่องมีค่าเป็นของตัวเอง |
| instance methods | turnOn(), turnOff(), setFanSpeed(int), updateAirQuality(int), getAirQualityLevel() | การกระทำกับเครื่องใดเครื่องหนึ่ง |
| class variables | totalManufactured, MAX_FAN_SPEED = 3 | ใช้ร่วมกันทุกเครื่อง (ตามสไลด์ 18) |
| class methods | getTotalManufactured(), classifyPm25(int) | ไม่ขึ้นกับเครื่องใดเครื่องหนึ่ง |

## ข้อ 2: แผนการทำงานของแต่ละ method

- **constructor AirPurifier(String model)**: รับ model ตั้งค่าเริ่มต้นให้ปิดอยู่ ความแรง 0 และ pm25 เป็น 0 แล้วเพิ่ม totalManufactured ขึ้น 1 ไม่มีค่าที่คืน
- **turnOn()**: ไม่รับ input ตั้ง isOn = true และถ้าความแรงเป็น 0 ให้ตั้งเป็น 1 ไม่มีค่าที่คืน
- **turnOff()**: ไม่รับ input ตั้ง isOn = false และความแรงเป็น 0 ไม่มีค่าที่คืน
- **setFanSpeed(int speed)**: รับความแรงที่ต้องการ ถ้าเครื่องเปิดอยู่และค่าอยู่ในช่วง 1 ถึง MAX_FAN_SPEED จะบันทึกค่าและคืน true นอกนั้นคืน false
- **updateAirQuality(int pm25)**: รับค่า PM2.5 ที่วัดได้ แล้วเก็บไว้ ไม่มีค่าที่คืน
- **getAirQualityLevel()**: ไม่รับ input เรียก classifyPm25 ด้วยค่า pm25 ที่เก็บไว้ แล้วคืนข้อความระดับคุณภาพอากาศ
- **getTotalManufactured()** (static): ไม่รับ input คืนค่า totalManufactured
- **classifyPm25(int pm25)** (static): รับค่า PM2.5 คืน "Good" ถ้าไม่เกิน 25 คืน "Moderate" ถ้าไม่เกิน 50 นอกนั้นคืน "Poor"
