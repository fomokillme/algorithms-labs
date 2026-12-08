# Algorithms Labs

Лабораторные работы по алгоритмам на Java.

## Семестр 1

| Работа | Что внутри |
| --- | --- |
| [1](semester1/task1) | Brackets, Remove Element Inplace |
| [2](semester1/task2) | Сортировки вставками и слиянием, сортировка студентов |
| [3](semester1/task3) | Сортировки подсчётом, поразрядная и обобщённая сортировка вставками |
| [4](semester1/task4) | Стек с минимумом |
| [5](semester1/task5) | Хеш-таблица |
| [6](semester1/task6) | Задания 6.1–6.3 |
| [7](semester1/task7) | Задания 7.1–7.3 |
| [8](semester1/task8) | Префиксные суммы и дерево отрезков |
| [9.1](semester1/task9/task9_1) | Двоичное дерево поиска |

## Запуск работ 5 и 9.1

Нужен JDK. У каждой работы свой класс `Main`, поэтому компилируй и запускай их по отдельности. Из корня репозитория в PowerShell:

```powershell
New-Item -ItemType Directory -Force out/task5, out/task9_1 | Out-Null

javac -encoding UTF-8 -d out/task5 semester1/task5/HashMap.java semester1/task5/HashMapImpl.java semester1/task5/Main.java
java -cp out/task5 Main

javac -encoding UTF-8 -d out/task9_1 semester1/task9/task9_1/BinarySearchTree.java semester1/task9/task9_1/Main.java
java -cp out/task9_1 Main
```

Команды вводятся по одной на строку. Программа печатает ответы после конца ввода. В Windows для этого нажми Ctrl+Z и Enter, в Linux и macOS — Ctrl+D.
