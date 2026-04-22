# 🍔 Online Food Ordering System
### OTP-Based Login | Java Swing | Colorful Maximized UI

---

## 📁 Project Structure

```
OnlineFoodOrdering/
├── OtpService.java     ← Generates & verifies 4-digit OTP
├── LoginPage.java      ← Login screen (OTP authentication)
├── FoodPage.java       ← Food ordering screen
└── README.md           ← This file
```

---

## ⚙️ Requirements

- **Java JDK 8 or higher** (no external libraries needed)
- Any OS: Windows / macOS / Linux

---

## 🚀 How to Compile & Run

### Option 1 — Command Line

```bash
# 1. Open terminal and navigate to the project folder
cd OnlineFoodOrdering

# 2. Compile ALL three Java files at once
javac OtpService.java LoginPage.java FoodPage.java

# 3. Run the application (LoginPage has the main method)
java LoginPage
```

### Option 2 — IntelliJ IDEA / Eclipse / VS Code

1. Create a new **Java Project**
2. Copy all three `.java` files into the `src/` folder
3. Right-click `LoginPage.java` → **Run**

---

## 🎮 How to Use

### Login Page
1. Enter any **Username** (e.g., `Rahul`)
2. Enter a **10-digit Phone Number** (e.g., `9876543210`)
3. Click **Send OTP** → OTP appears in a popup AND in the console
4. Type the OTP into the OTP field
5. Click **Verify OTP**
6. ✅ Correct OTP → Food Ordering page opens

### Food Ordering Page
1. **Select a food item** from the dropdown (12 items available)
2. **Enter quantity** (e.g., `2`)
3. Click **Add Item** → item added, running total updates
4. Repeat for multiple items
5. Click **Generate Bill** → formatted receipt appears
6. Click **Save Order** → saves receipt to `order.txt`
7. Click **Place Order** → success popup, cart resets
8. Click **Clear** → reset entire order

---

## 🎨 UI Color Theme

| Element        | Color          | Hex       |
|----------------|----------------|-----------|
| Header         | Purple         | `#6A1B9A` |
| Background     | Cream          | `#FFF8E1` |
| Panels         | Soft Beige     | `#FFF3E0` |
| Text           | Brown          | `#4E342E` |
| Add Button     | Teal           | `#009688` |
| Generate       | Purple         | `#6A1B9A` |
| Save           | Orange         | `#FF6F00` |
| Clear          | Red            | `#D32F2F` |
| Place Order    | Green          | `#2E7D32` |

---

## 🍽️ Food Menu

| Item        | Price |
|-------------|-------|
| Pizza       | ₹120  |
| Burger      | ₹80   |
| Sandwich    | ₹60   |
| Diet Coke   | ₹40   |
| Fries       | ₹50   |
| Pasta       | ₹90   |
| Noodles     | ₹70   |
| Momos       | ₹60   |
| Cold Coffee | ₹80   |
| Tea         | ₹20   |
| Ice Cream   | ₹50   |
| Samosa      | ₹15   |

---

## 📌 Notes

- OTP is **simulated only** — no real SMS is sent
- OTP is shown in both a **popup dialog** and the **console**
- `order.txt` is saved in the **same folder** you run `java LoginPage` from
- Both windows open **maximized (full screen)**

---

© 2025 FoodExpress — Built with ❤️ using Core Java & Swing
