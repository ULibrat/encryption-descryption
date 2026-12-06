# String Encryption / Decryption

**Author:** <Tagaev Uluk> | **Group:** <Sca-25C>

- Presentation: [<link to slides>](https://docs.google.com/presentation/d/1F39RJRnbz86EV7NueFGwEuu5cvw-K_rp/edit?usp=sharing&ouid=112485997016080504210&rtpof=true&sd=true)
- Video demo: [<link to video>](https://rutube.ru/video/private/fb660ecea01868e3a13a31b4abef21de/?p=stnJ9jmMUJ79oBU2-6YAMA)

## Overview

A console program in Java that encrypts and decrypts text using two classic ciphers:

1. **Caesar cipher**: every letter is shifted by an integer key.
2. **Vigenere cipher**: every letter is shifted by a different amount, taken from a keyword.

Only English letters are changed. Digits, spaces and punctuation stay as they are. Upper and lower case are kept.

### How to run

```
java src/Main.java          # Java 11+
```

or

```
javac src/Main.java
java -cp src Main
```

### How to use

1. Choose an algorithm (1 - Caesar, 2 - Vigenere, 0 - exit).
2. Choose a mode (1 - encrypt, 2 - decrypt).
3. Enter the text.
4. Enter the key (an integer for Caesar, a word for Vigenere).
5. The result is printed and the menu appears again.

To decrypt, use the same algorithm and the same key that were used to encrypt.

## Design

The code is split into small functions (18 in total, including `main`):

| Group             | Functions                                                    |
| ----------------- | ------------------------------------------------------------ |
| Character helpers | `isUpper`, `isLower`, `isLetter`, `letterIndex`              |
| Shift logic       | `normalizeShift`, `shiftChar`                                |
| Caesar            | `caesarEncrypt`, `caesarDecrypt`                             |
| Vigenere          | `cleanKey`, `vigenere`, `vigenereEncrypt`, `vigenereDecrypt` |
| Validation        | `isNumber`                                                   |
| Interface         | `printMenu`, `readMode`, `runCaesar`, `runVigenere`, `main`  |

Both ciphers use the same function `shiftChar`. Decryption is just encryption with a negative shift, so there is no duplicated logic.

## Algorithms and data structures

- **Caesar:** `new = (old - 'A' + shift) % 26 + 'A'`. A shift is first normalized with `((shift % 26) + 26) % 26`, so negative keys and keys above 26 work correctly.
- **Vigenere:** the key letter at position `keyPos % key.length()` gives the shift for the current letter. `keyPos` grows only on letters, so spaces and symbols do not use up the key.
- **Data structures:** `String`, `char` and `Scanner`. Text is processed with a `for` loop over `charAt(i)`.

## Challenges

- Wrap-around at the end of the alphabet (`z` -> `c`): solved with `% 26`.
- Negative shifts: in Java `-3 % 26` is `-3`, so the shift is normalized first.
- Vigenere key must advance only on letters, otherwise the decryption of text with spaces breaks.
- Wrong input (a text instead of a number, an empty key): checked with `isNumber` and `cleanKey`, the program prints an error and does not crash.

## Possible improvements

- Support the Russian alphabet.
- A substitution cipher as a third algorithm.
- Reading text from a file and saving the result.
- A graphical interface (Swing).
- Breaking the Caesar cipher by trying all 26 keys.

## Tests

14 test cases are stored in `tests/input/` and the expected output in `tests/expected/` (same file names).

| #   | Case                                                     | Type   |
| --- | -------------------------------------------------------- | ------ |
| 01  | Caesar encrypt "Hello, World!", key 3                    | normal |
| 02  | Caesar decrypt, key 3                                    | normal |
| 03  | Wrap-around `xyz XYZ`                                    | edge   |
| 04  | Key greater than 26 (29)                                 | edge   |
| 05  | Negative key (-3)                                        | edge   |
| 06  | Empty text                                               | edge   |
| 07  | Digits and symbols in text                               | edge   |
| 08  | Key is not a number                                      | error  |
| 09  | Vigenere encrypt (ATTACKATDAWN / LEMON)                  | normal |
| 10  | Vigenere decrypt                                         | normal |
| 11  | Vigenere with mixed case and symbols                     | normal |
| 12  | Vigenere key without letters                             | error  |
| 13  | Wrong menu choice and wrong mode, then a valid operation | error  |
| 14  | Caesar key 0                                             | edge   |

Run all tests:

```
./run_tests.sh
```

Expected result: `Passed: 14, Failed: 0`.

## Screenshots

<add screenshots: the menu, Caesar encryption, Vigenere decryption, the test run>
