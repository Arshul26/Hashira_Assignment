# Quadratic Equation Problem – Thought Process & Approach

## 🧩 Problem Understanding
We are given a JSON file where each entry represents a point `(x, y)`.  
- The key in JSON is the **x-coordinate**.  
- The value is encoded in a **different base system**.  
- The task is to **decode these values** and then apply **Lagrange Interpolation** to reconstruct the polynomial and finally compute the constant term `c = P(0)`.

---

## 🔑 Key Steps in My Approach

### 1. Decoding the Values
Each `y` value is stored as a string in some base (e.g., base 2, base 4, base 10).  
To handle this, I used **Java’s `BigInteger` class**:
```java
new BigInteger(value, base)

---
```
## 2. Preparing the Points

From the JSON:

"2": { "base": "2", "value": "111" }


Key "2" → x = 2

Decode "111" in base 2 → y = 7
So the point becomes (2, 7).

We repeat this for all keys and create a list of (x, y) pairs.

```
```
## 3. Applying Lagrange Interpolation

We need to reconstruct the polynomial P(x) that passes through k points with interpolation formula.
That means in the product, we substitute x = 0.
```
## ⚙️ Tools & Libraries Used

Java for implementation

org.json library for parsing JSON input

BigInteger for decoding values from arbitrary bases

```
```
## 🏁 Final Outcome

The program reads JSON input.

Decodes numbers from any base into decimal.

Applies Lagrange interpolation.

Prints the constant term c.