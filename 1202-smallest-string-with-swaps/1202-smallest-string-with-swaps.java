class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) {
            int a = find(p.get(0)), b = find(p.get(1));
            if (a != b) parent[a] = b;
        }

        int[] root = new int[n];
        int[] start = new int[n + 1];
        for (int i = 0; i < n; i++) {
            root[i] = find(i);
            start[root[i] + 1]++;
        }
        for (int i = 0; i < n; i++) start[i + 1] += start[i];

        int[] fill = Arrays.copyOf(start, n);
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) pos[fill[root[i]]++] = i;

        int[] cnt = new int[27];
        for (int i = 0; i < n; i++) cnt[s.charAt(i) - 'a' + 1]++;
        for (int c = 0; c < 26; c++) cnt[c + 1] += cnt[c];
        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[cnt[s.charAt(i) - 'a']++] = i;

        int[] nxt = Arrays.copyOf(start, n);
        char[] res = new char[n];
        for (int i : order) {
            int r = root[i];
            res[pos[nxt[r]++]] = s.charAt(i);
        }
        return new String(res);
    }
}