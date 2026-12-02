<div align="center">

<img src="banner.svg" alt="Department Management — Java OOP" width="100%">

<br>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Inheritance%20%7C%20Polymorphism-7C3AED?style=for-the-badge)
![IS-A](https://img.shields.io/badge/IS--A-extends-00B8D9?style=for-the-badge)
![HAS-A](https://img.shields.io/badge/HAS--A-composition-FF4FA3?style=for-the-badge)
![Status](https://img.shields.io/badge/status-learning-22C55E?style=for-the-badge)

**Java-da OOP-nin əsas anlayışlarını — IS-A, HAS-A, Polymorphism, Encapsulation və static — <br> sadə bir "Departament" nümunəsi üzərində göstərən təlim layihəsi.**

[📖 Haqqında](#-layihə-haqqında) • [✨ Konseptlər](#-oop-konseptləri) • [🗺️ Diaqram](#️-sinif-diaqramı) • [🚀 İşə salma](#-necə-işə-salmaq-olar) • [🖥️ Nəticə](#️-proqramın-nəticəsi)

</div>

<br>

## 📖 Layihə haqqında

Bu layihədə təşkilat daxilindəki **departamentlər** modelləşdirilib:

- `Department` — bütün departamentlər üçün ümumi xüsusiyyətləri saxlayan **ata sinif** (ad, ID, işçi sayı, büdcə).
- `ITDepartment` və `BusinessDepartment` — `Department`-dən **miras alan** alt siniflər; hər biri öz statistikasına və iş başlama vaxtına malikdir.
- `CameraRoom` — departamentin istifadə etdiyi **kamera otağı**; `Department` onu özündə saxlayır (**HAS-A**).
- `Main` — hər şeyi bir araya gətirib işə salan giriş nöqtəsi.

<br>

## ✨ OOP konseptləri

| | Konsept | Harada istifadə olunub | Qısa izah |
|:-:|---|---|---|
| 🧬 | **Inheritance (IS-A)** | `ITDepartment extends Department`, `BusinessDepartment extends Department` | Alt sinif ata sinifin sahə və metodlarını miras alır |
| 🧩 | **Composition (HAS-A)** | `Department` → `CameraRoom` (`setCameraRoom`) | Departament kamera otağına *malikdir* |
| 🎭 | **Polymorphism** | `Department dep = new ITDepartment(...)`, `@Override showStatistics()` | Eyni çağırış, obyektin real tipinə görə fərqli davranış |
| 🔒 | **Encapsulation** | `private` sahələr + getter/setter | Məlumata nəzarətli giriş |
| ⚡ | **Static metod** | `Department.countOfDepartments()` | Obyekt yaratmadan, sinif adı ilə çağırılır |
| 🔗 | **Constructor chaining** | `super(departmetName, ...)` | Alt sinif konstruktoru ata sinfinkini çağırır |
| ♻️ | **Constructor overloading** | `Department()` və `Department(...)`, `CameraRoom()` və `CameraRoom(...)` | Eyni adlı, fərqli parametrli konstruktorlar |

<br>

## 🗺️ Sinif diaqramı

```mermaid
classDiagram
    direction TB

    class Department {
        -String departmetName
        -int departmentId
        -int countOFEmployee
        -double balanceOfDepatrment
        +double statisticsOfDepartment
        +String masterOfDeparment
        -CameraRoom cameraRoom
        +showStatistics() void
        +nameOfMaster() void
        +countOfDepartments()$ void
    }

    class ITDepartment {
        -double itStatistics
        +timeToStart() void
        +showStatistics() void
        +showDepartmentInfo() void
        +showRoomInfo() void
    }

    class BusinessDepartment {
        -double busiessStatistics
        +timeToStart() void
        +showStatistics() void
        +showDepartmentInfo() void
    }

    class CameraRoom {
        -int roomNumber
        -String cameraType
        +showCameraRoom() void
    }

    Department <|-- ITDepartment : IS-A
    Department <|-- BusinessDepartment : IS-A
    Department o-- CameraRoom : HAS-A
```

### 🔄 Proqramın axını

```mermaid
flowchart TD
    A(["▶ Main.main()"]) --> B["CameraRoom yaradılır<br/>(101, HD Camera)"]
    B --> C["ITDepartment və<br/>BusinessDepartment yaradılır"]
    C --> D["it.setCameraRoom(cameraRoom)<br/>HAS-A əlaqəsi qurulur"]
    D --> E["IT: showStatistics, timeToStart, showRoomInfo"]
    E --> F["Business: showStatistics, timeToStart"]
    F --> G["Department.countOfDepartments()<br/>static metod"]
    G --> H["Department dep = new ITDepartment(...)<br/>dep.showStatistics() — polymorphism"]
    H --> I(["⏹ Son"])
```

<br>

## 🗂️ Layihə strukturu

```
📦 DepartmentProject
 ┣ 📜 Main.java                  ← proqramın giriş nöqtəsi
 ┣ 📜 Department.java            ← ata sinif
 ┣ 📜 ITDepartment.java          ← IS-A: Department
 ┣ 📜 BusinessDepartment.java    ← IS-A: Department
 ┣ 📜 CameraRoom.java            ← HAS-A: departamentin kamera otağı
 ┣ 🎞️ banner.svg                 ← README üçün animasiyalı başlıq
 ┣ 🎞️ terminal.svg               ← animasiyalı terminal nəticəsi
 ┣ 🎞️ footer.svg                 ← animasiyalı alt hissə
 ┗ 📘 README.md
```

<br>

## 🔍 Siniflara baxış

<details>
<summary><b>🏢 Department</b> — ata sinif</summary>

<br>

| Üzv | Tip | Təsvir |
|---|---|---|
| `departmetName` | `private String` | Departamentin adı |
| `departmentId` | `private int` | Departamentin ID-si |
| `countOFEmployee` | `private int` | İşçi sayı |
| `balanceOfDepatrment` | `private double` | Departamentin balansı |
| `cameraRoom` | `private CameraRoom` | **HAS-A** — departamentə aid kamera otağı |
| `statisticsOfDepartment` | `public double` | Departament statistikası |
| `masterOfDeparment` | `public String` | Departamentin rəhbəri |
| `showStatistics()` | metod | `Statistics is: ` yazdırır (alt siniflər override edir) |
| `nameOfMaster()` | metod | `Master` yazdırır |
| `countOfDepartments()` | `static` metod | `Two` yazdırır |

Bütün `private` sahələr üçün getter/setter metodları mövcuddur.

</details>

<details>
<summary><b>💻 ITDepartment</b> — <code>extends Department</code></summary>

<br>

| Üzv | Təsvir |
|---|---|
| `itStatistics` | IT departamentinə məxsus statistika (`double`) |
| `timeToStart()` | İş başlama vaxtı: `9-pm` |
| `showStatistics()` | `@Override` — `Statistics is: ` + `itStatistics` |
| `showRoomInfo()` | Otaq məlumatı: `First room` |
| `showDepartmentInfo()` | Departament məlumatı üçün metod |

</details>

<details>
<summary><b>📊 BusinessDepartment</b> — <code>extends Department</code></summary>

<br>

| Üzv | Təsvir |
|---|---|
| `busiessStatistics` | Biznes departamentinə məxsus statistika (`double`) |
| `timeToStart()` | İş başlama vaxtı: `8-am` |
| `showStatistics()` | `@Override` — `Statistics is: ` + `busiessStatistics` |
| `showDepartmentInfo()` | Departament məlumatı üçün metod |

</details>

<details>
<summary><b>🎥 CameraRoom</b> — HAS-A üçün köməkçi sinif</summary>

<br>

| Üzv | Təsvir |
|---|---|
| `roomNumber` | Otaq nömrəsi (`int`) |
| `cameraType` | Kamera növü (`String`) |
| `showCameraRoom()` | Otaq nömrəsini və kamera növünü yazdırır |

</details>

<br>

## 💡 Kod nümunələri

**🧬 IS-A (miras alma)**

```java
public class ITDepartment extends Department {
    public ITDepartment(String departmetName, int departmentId,
                        int countOFEmployee, double balanceOfDepatrment,
                        double itStatistics) {
        super(departmetName, departmentId, countOFEmployee, balanceOfDepatrment);
        this.itStatistics = itStatistics;
    }
}
```

**🧩 HAS-A (sahib olma)**

```java
CameraRoom cameraRoom = new CameraRoom(101, "HD Camera");
it.setCameraRoom(cameraRoom);   // IT departamentinin kamera otağı var
```

**🎭 Polymorphism**

```java
Department dep = new ITDepartment("IT", 3, 10, 20000, 99.5);
dep.showStatistics();   // → ITDepartment-in versiyası işləyir: Statistics is: 99.5
```

**⚡ Static metod**

```java
Department.countOfDepartments();   // obyekt yaratmadan çağırılır
```

<br>

## 🚀 Necə işə salmaq olar

**Tələblər:** JDK 9 və ya yuxarı (tövsiyə olunur: JDK 17+).

```bash
# 1. Layihəni klonla
git clone <repo-url>
cd DepartmentProject

# 2. Kompilyasiya et
javac *.java

# 3. İşə sal
java Main
```

> 💡 **IntelliJ IDEA / Eclipse:** layihəni açın, `Main.java` faylına sağ klik edib **Run 'Main.main()'** seçin.

<br>

## 🖥️ Proqramın nəticəsi

<div align="center">

<img src="terminal.svg" alt="Proqramın terminal nəticəsi" width="760">

</div>

<details>
<summary>📋 Mətn şəklində nəticə</summary>

```text
===== IT DEPARTMENT =====
Statistics is: 95.5
9-pm
First room

===== BUSINESS DEPARTMENT =====
Statistics is: 0.0
8-am

===== STATIC METHOD =====
Two

===== POLYMORPHISM =====
Statistics is: 99.5
```

</details>

<br>

## 🛠️ Təkmilləşdirmə qeydləri

<details>
<summary>Kodu daha da yaxşılaşdırmaq üçün ideyalar (açmaq üçün klik edin)</summary>

<br>

1. **`BusinessDepartment` konstruktoru** — parametr adı `busiessStatistic`, mənimsətmə isə `busiessStatistics`-dir, yəni sahə özünə mənimsədilir və dəyər `0.0` qalır. Düzəliş:
   ```java
   this.busiessStatistics = busiessStatistic;
   ```
   Bundan sonra nəticə `Statistics is: 88.5` olacaq.
2. **`showDepartmentInfo()`** hər iki alt sinifdə boşdur, buna görə heç nə çap olunmur. Ya məzmun əlavə edin, ya da `Department`-də `abstract` metod kimi elan edin.
3. **`showRoomInfo()`** sabit `First room` yazdırır. HAS-A əlaqəsindən real istifadə üçün `getCameraRoom().showCameraRoom()` çağırmaq olar.
4. **`timeToStart()`** yalnız alt siniflərdədir. `Department`-də (məsələn, `abstract`) elan etsəniz, `dep.timeToStart()` də polymorphic işləyər.
5. **`countOfDepartments()`** sabit `Two` yazdırır. Real say üçün `static int` sayğac saxlamaq olar.
6. **İstifadə olunmayan `import jdk.jshell.EvalException;`** — silin; bu import-a görə layihə yalnız JDK 9+ ilə kompilyasiya olunur.

</details>

<br>

<div align="center">

<img src="footer.svg" alt="Uğurlu kodlaşdırmalar!" width="100%">

</div>
