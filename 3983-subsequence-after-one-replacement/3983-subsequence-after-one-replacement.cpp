class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int n = s.length(), m = t.length();
        if (n > m) {
            return false;
        }
        vector<int> pref(n, -1), suff(n, -1);
        int i = 0, j = 0;
        while (j < m) {
            if (s[i] == t[j]) {
                pref[i] = j;
                i++;
                if (i == n) break;
            }
            j++;
        }
        i = n - 1, j = m - 1;
        while (j >= 0) {
            if (s[i] == t[j]) {
                suff[i] = j;
                i--;
                if (i == -1) break;
            }
            j--;
        }

        if (n == 1 || pref[n - 1] != -1) {
            return 1;
        }
        if ((suff[1] != -1 && suff[1] > 0) || (pref[n - 2] != -1 && pref[n - 2] < m - 1)) return true;

        for (int i = 1; i < n - 1; i++) {
            int left = pref[i - 1], right = suff[i + 1];
            if (left != -1 && right != -1 && left < right - 1) return true;
        }
        return false;
    }
};