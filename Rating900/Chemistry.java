package CP31.Rating900;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Chemistry {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            StringTokenizer nk = new StringTokenizer(reader.readLine());
            int n = Integer.parseInt(nk.nextToken()), k = Integer.parseInt(nk.nextToken());
            String str = reader.readLine();
            HashMap<Integer, Integer> freqMap = new HashMap<>();
            for (int j = 0; j < n; j++) {
                freqMap.put((int) str.charAt(j), freqMap.getOrDefault((int) str.charAt(j), 0) + 1);
            }
            int odd = 0;
            for (int key : freqMap.keySet()) {
                if (freqMap.get(key) % 2 == 1) {
                    ++odd;
                }
            }
            if (odd == k||odd-k==1) {
                sb.append("Yes\n");
            } else if (odd - k > 1) {
                sb.append("No\n");
            } else {
                sb.append("Yes\n");
            }
        }
        System.out.println(sb);
    }
}
