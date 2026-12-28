<div align="center">

# 💼 نظام إدارة الرواتب والإنتاجية

### Payroll Management System

![Java](https://img.shields.io/badge/Java-11%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Polymorphism-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

**👨‍🎓 إعداد الطالب: جمال عبدالناصر شلابي**

**🆔 رقم القيد: 3169116**

</div>

---

تطبيق بلغة Java (الإصدار 11 فأحدث) لحساب الرواتب والضرائب والمكافآت، باستخدام Interfaces و Polymorphism و Comparable و Comparator.

## 🔌 الواجهات (Interfaces)

| الواجهة | الدالة | الوظيفة |
|---|---|---|
| `Taxable` | `calculateTax()` | ضريبة بنسبة 15% من صافي الراتب |
| `BonusCalculable` | `calculateBonus(score)` | مكافأة حسب تقييم الأداء (1.0 إلى 5.0) |
| `Comparable<Employee>` | `compareTo(other)` | ترتيب تنازلي حسب صافي الراتب |

## 🏗️ الفئات (Classes)

```mermaid
classDiagram
    Comparable <|.. Employee
    Taxable <|.. Employee
    BonusCalculable <|.. Employee
    Employee <|-- FullTimeEmployee
    Employee <|-- ContractorEmployee
    PayrollSystem ..> Employee
```

- `Employee`: فئة مجردة تطبق الواجهات الثلاث.
- `FullTimeEmployee`: صافي الراتب = الأساسي + البدلات، والمكافأة = 10% من الأساسي × التقييم.
- `ContractorEmployee`: صافي الراتب = أجر الساعة × عدد الساعات، والمكافأة 500$ إذا كان التقييم أعلى من 4.0.
- `PayrollSystem`: تحتوي على دالة `main`.

## ⚙️ ما يقوم به البرنامج

1. إنشاء قائمة موظفين من أنواع مختلفة.
2. فرزهم حسب صافي الراتب باستخدام `Collections.sort()`.
3. فرزهم حسب الأقدمية باستخدام `Comparator`.
4. حساب إجمالي الضرائب والمكافآت بدون Downcasting.

## ▶️ طريقة التشغيل

```
javac -encoding UTF-8 *.java
java PayrollSystem
```

## 📊 النتيجة (ببيانات تجريبية)

- إجمالي الضرائب: 2400.00$
- إجمالي المكافآت: 3560.00$
