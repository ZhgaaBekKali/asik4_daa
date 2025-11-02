
## Algorithms Implemented

```markdown
### 1. Strongly Connected Components (Kosaraju)
- Finds all SCCs in directed graph
- Builds condensation graph (DAG)
- Time complexity: O(V + E)

### 2. Topological Sort (Kahn's Algorithm)
- Computes linear ordering of DAG vertices
- Handles cycle detection
- Time complexity: O(V + E)

### 3. Shortest/Longest Paths in DAG
- Single-source shortest paths using topological order
- Longest path via weight inversion
- Time complexity: O(V + E)

## Requirements
- Java 8 or higher
- No external dependencies required


Input Format
Graph data in JSON format:

{
"directed": true,
"n": 8,
"edges": [
{"u": 0, "v": 1, "w": 3},
{"u": 1, "v": 2, "w": 2},
{"u": 2, "v": 3, "w": 4},
{"u": 3, "v": 1, "w": 1},
{"u": 4, "v": 5, "w": 2},
{"u": 5, "v": 6, "w": 5},
{"u": 6, "v": 7, "w": 1}
],
"source": 4,
"weight_model": "edge"
}

Output
The program outputs:

SCC components and sizes

Topological order of condensation graph

Shortest paths from source node

Critical path (longest path) and its length

Performance metrics (time, operations count)

Student Information
Name: Kadyrkhan Zhalgas

Group: SE-2435

Testing
The implementation includes test datasets of various sizes:

Small graphs (6-10 nodes)

Medium graphs (10-20 nodes)

Large graphs (20-50 nodes)