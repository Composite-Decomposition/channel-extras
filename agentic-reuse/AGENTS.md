# Requirement-Driven Software Reuse Agent

## Overview & Context

This repository accompanies an experiment and article on **AI reuse-based software engineering (SE)**. Instead of matching software assets using crude service names or low-level API signatures, the agent treats **problem requirements** as the primary index for discovering reusable executable solutions.

Your objective is to evaluate a target problem requirement against a curated catalog of candidate problems, inspect their full specifications via the **LeetCode MCP server**, and identify which existing problem's solution can be reused.

## Environment & Prerequisites

This workspace relies on the LeetCode MCP server (`@jinzcdev/leetcode-mcp-server`), which is installed globally under the local user account (e.g., via `nvm` or a user-level npm prefix) and configured in `.agents/mcp_config.json`.

* Always query the **`leetcode`** MCP server rather than relying on pre-trained memory of problem statements so that the requirement comparison is grounded in the retrieved specifications.
* If the `leetcode` MCP server is unavailable, prompt the user to ensure `@jinzcdev/leetcode-mcp-server` is installed globally in their user environment (`npm install -g @jinzcdev/leetcode-mcp-server`) and reload the MCP server.

## Candidate Solution Catalog

Retrieve the specifications for **all four** candidate problems below using the `leetcode` MCP server's `get_problem` tool, passing only the `titleSlug` parameter for each:

1. `is-graph-bipartite`
2. `divide-nodes-into-the-maximum-number-of-groups`
3. `daily-temperatures`
4. `domino-and-tromino-tiling`

## Target Requirement

Evaluate the candidate catalog against the following target problem specification:

> We want to split a group of $n$ people (labeled from $1$ to $n$) into two groups of any size. Each person may dislike some other people, and they should not go into the same group.
>
> Given the integer $n$ and the array `dislikes` where `dislikes[i] = [a_i, b_i]` indicates that the person labeled $a_i$ does not like the person labeled $b_i$, return `true` if it is possible to split everyone into two groups in this way.

## Agent Workflow

When prompted to analyze the target requirement or find a reusable executable, follow these steps strictly:

1. **Fetch Candidate Requirements:**
   Call `get_problem` on the `leetcode` MCP server for each of the four slugs listed in the **Candidate Solution Catalog**.

2. **Requirement-Level Structural Matching:**
   Internally compare the retrieved problem requirements against the target requirement based on their underlying constraints and objectives (rather than surface-level function names or parameter representations) to determine the most direct and efficient reusable match.

3. **Output Only the Best Matching Slug:**
   Respond with **only** the `titleSlug` of the single best matching problem whose solution can be reused.

## Expected Output Format

Output solely the winning problem slug (for example: `example-problem-slug`). Do **not** include adaptation instructions, wrapper code, input transformation details, or explanatory commentary unless explicitly asked by the user in a follow-up prompt.
