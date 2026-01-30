# Test Login API

## 1. تشغيل الـ Backend

```bash
cd skills-swapping/backend
mvn spring-boot:run
```

تأكد أن PostgreSQL يعمل وقاعدة البيانات `swapping-skills` موجودة.

---

## 2. تسجيل مستخدم أولاً (مرة واحدة)

يجب أن يكون المستخدم مسجّلاً قبل تجربة **Login**.

### Postman

- **Method:** `POST`
- **URL:** `http://localhost:8081/api/auth/register`
- **Headers:** `Content-Type: application/json`
- **Authorization:** `No Auth`
- **Body (raw JSON):**

```json
{
  "email": "ahmed@example.com",
  "password": "Password123!",
  "firstName": "Ahmed",
  "lastName": "Ali"
}
```

اضغط **Send**. استجابة ناجحة: **200** مع `token` و `user`.

---

## 3. اختبار Login

### Postman

- **Method:** `POST`
- **URL:** `http://localhost:8081/api/auth/login`
- **Headers:** `Content-Type: application/json`
- **Authorization:** `No Auth`
- **Body (raw JSON):**

```json
{
  "email": "ahmed@example.com",
  "password": "Password123!"
}
```

**Send** → يجب **200** مع:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "user": {
    "id": 1,
    "email": "ahmed@example.com",
    "firstName": "Ahmed",
    "lastName": "Ali",
    "bio": null,
    "profilePicture": null,
    "location": null
  }
}
```

---

### cURL (من الطرفية)

**تسجيل:**

```bash
curl -X POST http://localhost:8081/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"ahmed@example.com\",\"password\":\"Password123!\",\"firstName\":\"Ahmed\",\"lastName\":\"Ali\"}"
```

**Login:**

```bash
curl -X POST http://localhost:8081/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"ahmed@example.com\",\"password\":\"Password123!\"}"
```

*(على PowerShell استخدم `` ` `` بدل `^` للسطر التالي، أو ضع الأمر في سطر واحد.)*

---

## 4. اختبار /users/me بعد Login

1. انسخ قيمة `token` من استجابة **Login**.
2. **GET** `http://localhost:8081/api/users/me`
3. **Headers:**  
   `Authorization: Bearer <الـ token>`

يجب **200** مع بيانات المستخدم الحالي.

---

## 5. حالات خطأ متوقعة

| الحالة              | الطلب    | الاستجابة  |
|---------------------|----------|------------|
| كلمة مرور خاطئة     | Login    | **401**    |
| إيميل غير موجود     | Login    | **401**    |
| إيميل/كلمة مرور ناقصة | Login    | **400**    |

---

## 6. Checklist

- [ ] PostgreSQL يعمل وقاعدة البيانات جاهزة
- [ ] الـ backend يعمل على port **8081**
- [ ] تم **Register** بنفس الإيميل/كلمة المرور المستخدمين في **Login**
- [ ] **Authorization** = **No Auth** لـ Register و Login
- [ ] **Content-Type: application/json** مضاف في الـ Headers
