<div align="center">

![Header](https://capsule-render.vercel.app/api?type=waving&color=0:00c6ff,100:0072ff&height=200&section=header&text=Birbank&fontSize=70&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Java%20OOP%20ile%20sade%20bank%20sistemi&descAlignY=60&descSize=20)

[![Typing SVG](https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=00C6FF&center=true&vCenter=true&width=600&lines=Java+OOP+Layihesi;Inheritance+(Miras+alma)+numunesi;Bank+hesabi+simulyasiyasi)](https://git.io/typing-svg)

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Inheritance-8A2BE2?style=for-the-badge)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/Status-Aktiv-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

</div>

---

## 📖 Layihə haqqında

**Birbank** — Java-da **OOP (Object-Oriented Programming)** prinsiplərini, xüsusilə **miras almanı (inheritance)** nümayiş etdirən sadə bank sistemi layihəsidir.

Layihədə `Bank` adlı əsas sinif və ondan miras alan `Birbank` sinfi var. İstifadəçinin balansı, depoziti (mədaxil) və çıxarışı (məxaric) saxlanılır, əməliyyatdan sonrakı balans avtomatik hesablanır.

---

## ✨ Xüsusiyyətlər

- 🏦 İstifadəçi məlumatlarının saxlanması (ID, ad, IBAN)
- 💳 Kart növünün təyin edilməsi (məsələn: `Visa`)
- 💰 Depozit (mədaxil) və Withdraw (məxaric) əməliyyatları
- 🧮 Əməliyyatdan sonrakı balansın avtomatik hesablanması
- 🔒 **Encapsulation** — bütün sahələr `private`, giriş `getter/setter` ilə
- 🧬 **Inheritance** — `Birbank`, `Bank` sinfindən miras alır
- 🖨️ `toString()` ilə səliqəli çıxış formatı

---

## 🧩 Sinif diaqramı

```mermaid
classDiagram
    class Bank {
        -int userId
        -long ibanNum
        -String username
        -double balance
        +getUserId() int
        +getIbanNum() long
        +getUsername() String
        +getBalance() double
        +setUserId(int)
        +setIbanNum(long)
        +setUsername(String)
        +setBalance(double)
    }

    class Birbank {
        -double depozit
        -double withdraw
        -String cardType
        -double afterBalans
        +getafterBalans() double
        +getDepozit() double
        +getWithdraw() double
        +getCardType() String
        +setDepozit(double)
        +setWithdraw(double)
        +setCardType(String)
        +toString() String
    }

    Bank <|-- Birbank : extends
```

---

## 📂 Layihənin strukturu

```
📦 Birbank
 ┣ 📜 Main.java      → Proqramın giriş nöqtəsi (main metodu)
 ┣ 📜 Bank.java      → Əsas (parent) sinif
 ┗ 📜 Birbank.java   → Bank sinfindən miras alan (child) sinif
```

| Fayl | Rolu |
|------|------|
| `Main.java` | Obyekt yaradır və nəticəni çap edir |
| `Bank.java` | `userId`, `ibanNum`, `username`, `balance` sahələrini saxlayır |
| `Birbank.java` | `depozit`, `withdraw`, `cardType` əlavə edir və yekun balansı hesablayır |

---

## 🧮 Balans necə hesablanır?

```
afterBalans = balance + depozit - withdraw
```

**Nümunə:**

```
73.5 + 30.3 - 12.8 = 91.0 AZN
```

---

## 🚀 Necə işə salmalı?

### 1️⃣ Layihəni klonla

```bash
git clone https://github.com/<github-username>/Birbank.git
cd Birbank
```

### 2️⃣ Kompilyasiya et

```bash
javac Main.java Bank.java Birbank.java
```

### 3️⃣ İşə sal

```bash
java Main
```

> 💡 **IntelliJ IDEA** istifadə edirsənsə, `Main` sinfini açıb yaşıl ▶️ düyməsinə klik etmək kifayətdir.

---

## 💻 İstifadə nümunəsi

```java
public static void main(String[] args) {
    Birbank birbank = new Birbank(1234, 567891, "Xalid", 73.5, "Visa", 30.3, 12.8);
    System.out.println(birbank.toString());
}
```

### 🖨️ Çıxış (Output)

```
===== BIRBANK =====

User ID: 1234
Username: Xalid
IBAN: 567891
Card Type: Visa
Balance: 73.5 AZN
Depozit: 30.3 AZN
Withdraw: 12.8 AZN
AfterBalans: 91.0 AZN
```

---

## 🎓 Burada hansı OOP anlayışları var?

| Anlayış | Layihədə harada? |
|---------|------------------|
| 🔐 **Encapsulation** | Bütün sahələr `private`, `getter/setter` ilə əlçatan |
| 🧬 **Inheritance** | `class Birbank extends Bank` |
| 🔁 **Polymorphism** | `toString()` metodu `@Override` olunub |
| 🏗️ **Constructor chaining** | `super(...)` ilə parent konstruktoru çağırılır |

---

## 🛣️ Gələcək planlar

- [ ] Depozit və withdraw üçün real əməliyyat metodları (`deposit()`, `withdraw()`)
- [ ] Balansdan çox pul çıxarmağın qarşısını almaq (yoxlama)
- [ ] Bir neçə istifadəçi üçün `ArrayList` ilə idarəetmə
- [ ] Konsol menyu (istifadəçi ilə qarşılıqlı əlaqə)
- [ ] Məlumatların fayla yazılması

---

## 🤝 Töhfə vermək

1. Repo-nu **Fork** et 🍴
2. Yeni branch yarat: `git checkout -b feature/yeni-xususiyyet`
3. Dəyişiklikləri **commit** et: `git commit -m "Yeni xüsusiyyət əlavə edildi"`
4. Branch-i **push** et: `git push origin feature/yeni-xususiyyet`
5. **Pull Request** aç 🚀

---

## 👤 Müəllif

**Xalid**

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/<XalidShikhverdiyev>)

---

<div align="center">

⭐ Layihəni bəyəndinsə, **ulduz** vurmağı unutma! ⭐

![Footer](https://capsule-render.vercel.app/api?type=waving&color=0:0072ff,100:00c6ff&height=120&section=footer)

</div>
