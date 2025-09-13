class Solution {
    public String predictPartyVictory(String senate) {
        boolean[] bannedList = new boolean[senate.length()];
        Arrays.fill(bannedList, false);
        int radCount = 0;
        int direCount = 0;
        for (int i = 0; i < senate.length(); ++i) {
            char c = senate.charAt(i);
            if (c == 'D') {
                direCount++;
            } else {
                radCount++;
            }
        }
        int radBanned = 0;
        int direBanned = 0;
        while (radCount > 0 && direCount > 0) {
            for (int i = 0; i < senate.length(); ++i) {
                boolean isBanned = bannedList[i];
                char c = senate.charAt(i);
                if (isBanned) {
                    continue;
                }
                if (c == 'D') {
                    if (direBanned > 0) {
                        bannedList[i] = true;
                        --direBanned;
                        --direCount;
                    } else {
                        ++radBanned;
                        if (radCount == 0) {
                            return "Dire";
                        }
                    }
                } else {
                    if (radBanned > 0) {
                        bannedList[i] = true;
                        --radBanned;
                        --radCount;
                    } else {
                        ++direBanned;
                        if (direCount == 0) {
                            return "Radiant";
                        }
                    }
                }
            }
        }
        if (radCount == 0) {
            return "Dire";
        }
        return "Radiant";
    }
}
