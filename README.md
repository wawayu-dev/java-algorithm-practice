# java-daily-algorithm

每天一题，记录题目、思路与 Java 解法。

## 目录结构

```
java-algorithm-practice/
├── README.md
├── .gitignore
├── .github/workflows/ci.yml
└── questions/
    ├── 2026-04-14/
    │   ├── README.md
    │   └── Solution.java
    └── 2026-04-15/
        ├── README.md
        └── Solution.java
```

## 刷题统计

| Date | Problem | Status |
| ---- | ------- | ------ |
| 2026-04-14 | Two Sum（两数之和） | ✅ |

## 本地运行

建议使用 JDK 17+。

编译某一天的解法：

```bash
javac questions/2026-04-14/Solution.java
```

运行（如果该解法包含 main）：

```bash
java -cp questions/2026-04-14 Solution
```

## 每日题目模板（可直接复制）

1) 复制一个日期目录：

```bash
cp -R questions/2026-04-14 questions/2026-04-16
```

2) 编辑：
- `questions/YYYY-MM-DD/README.md`：补全题目描述、示例、思路、复杂度
- `questions/YYYY-MM-DD/Solution.java`：实现方法

## CI

GitHub Actions 只做一件事：在 push 时自动编译 `questions/` 下所有 `*.java` 文件，用于检查语法错误与基础可编译性。
