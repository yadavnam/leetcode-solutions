<div align="center">

# 4125. Find the Mirror Exception

![Difficulty](https://img.shields.io/badge/DIFFICULTY-Easy-00b8a3?style=for-the-badge&labelColor=1a1a2e)  ![Language](https://img.shields.io/badge/LANGUAGE-Java-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Solutions](https://img.shields.io/badge/SOLUTIONS-2-6c5ce7?style=for-the-badge&labelColor=1a1a2e)  ![Date](https://img.shields.io/badge/DATE-2026--12--02-605d5d?style=for-the-badge&labelColor=1a1a2e)

[![View on LeetCode](https://img.shields.io/badge/View%20on-LeetCode-ffa116?style=flat-square&logo=leetcode&logoColor=ffa116)](https://leetcode.com/problems/find-the-mirror-exception/)

</div>

---

<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="panel-dark.svg">
  <source media="(prefers-color-scheme: light)" srcset="panel-light.svg">
  <img alt="Topics: None — best runtime 2 ms (Beats 100%), best memory 46.6 MB (Beats 7%)" src="panel-dark.svg">
</picture>

</div>

### HOW IT WENT

| | |
|:--|:--|
| **Attempts** | 2 before accepted |
| **Time to solve** | 18 min |
| **Verdicts** | ✅ Accepted → ✅ Accepted |

---

### NOTES

_No notes yet._

---

### SOLUTIONS (2)

| # | File | Language | Date |
|:-:|------|:--------:|:----:|
| 1 | [sol1.java](./sol1.java) | `Java` | 2026-12-02 |
| 2 | [sol2.java](./sol2.java) | `Java` | 2026-12-02 ← **latest** |

---

### PROBLEM DESCRIPTION

You are given an integer array `nums`.

An integer in `nums` is a **Mirror Exception** if reversing its digits (ignoring leading zeros) produces an integer that is not in `nums`.

Return the **value** of the Mirror Exception, or -1 if none exists.

It is guaranteed that **at most** one **distinct** value in `nums` is a Mirror Exception, even if it appears multiple times.

 

**Example 1:**

**Input:** nums = [19,18,18,18,91]

**Output:** 18

**Explanation:**

	- The distinct integers in `nums` are 18, 19, and 91.

	- The reverse of 19 is 91, which is present in `nums`.

	- The reverse of 91 is 19, which is present in `nums`.

	- The reverse of 18 is 81, which is not present in `nums`.

	- Therefore, 18 is the Mirror Exception.

**Example 2:**

**Input:** nums = [7]

**Output:** -1

**Explanation:**

	- The reverse of 7 is 7 itself, which is present in `nums`.

	- Therefore, no Mirror Exception exists, and we return -1.

 

**Constraints:**

	- `1 <= nums.length <= 100`

	- `1 <= nums[i] <= 100`

	- It is guaranteed that **at most** one **distinct **value in nums is a Mirror Exception.

---

<div align="center">

<sub>Auto-synced by <strong>LeetSync</strong> · Built by <a href="https://deveshsamant.in/">Devesh Samant</a></sub>

</div>
