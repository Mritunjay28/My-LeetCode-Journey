class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        // HashMap<Character, HashSet<Character>> map = new HashMap<>();
        // for (int i = 0; i < mappings.length; i++) {
        //     if (!map.containsKey(mappings[i][0]))
        //         map.put(mappings[i][0], new HashSet<>());
        //     map.get(mappings[i][0]).add(mappings[i][1]);
        // }
        // // return f(0, 0, s, sub, map);

        // boolean[][] dp = new boolean[n + 1][m + 1];
        // for (int i = 0; i < n + 1; i++)
        //     dp[i][m] = true;

        // for (int i = n - 1; i >= 0; i--) {
        //     for (int j = m - 1; j >= 0; j--) {
        //         boolean ok = false;
        //         if (sub.charAt(j) == s.charAt(i)
        //                 || (map.containsKey(sub.charAt(j)) && map.get(sub.charAt(j)).contains(s.charAt(i))))
        //             ok |= dp[i + 1][j + 1];

        //         dp[i][j] = ok;
        //     }
        // }

        // for (int i = 0; i <= n - m; i++) {
        //     if (dp[i][0]) return true;
        // }
        // return false;

        boolean[][] allowed = new boolean[128][128];

        for (char[] mapping : mappings) {
            allowed[mapping[0]][mapping[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !allowed[a][b]) {
                    break;
                }

                j++;
            }

            if (j == m) return true;
        }

        return false;
    }

    // public boolean f(int i, int j, String s, String sub, HashMap<Character, HashSet<Character>> map) {
    //     if (j == sub.length())
    //         return true;
    //     if (i == s.length())
    //         return false;

    //     boolean ok = false;
    //     if (sub.charAt(j) == s.charAt(i)
    //             || (map.containsKey(sub.charAt(j)) && map.get(sub.charAt(j)).contains(s.charAt(i))))
    //         ok |= f(i + 1, j + 1, s, sub, map);

    //     ok |= f(i + 1, 0, s, sub, map);
    //     return ok;
    // }
}