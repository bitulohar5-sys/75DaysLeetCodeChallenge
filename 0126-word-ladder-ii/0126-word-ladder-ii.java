
import java.util.*;

class Solution {

    Map<String, List<String>> parents = new HashMap<>();
    List<List<String>> result = new ArrayList<>();
    List<String> path = new ArrayList<>();

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList
    ) {

        Set<String> dict = new HashSet<>(wordList);

        if (!dict.contains(endWord)) {
            return result;
        }

        Map<String, Integer> dist = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(beginWord);
        dist.put(beginWord, 0);

        boolean found = false;

        // BFS
        while (!queue.isEmpty() && !found) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();
                int currDist = dist.get(word);

                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char c = 'a'; c <= 'z'; c++) {

                        if (c == original) continue;

                        arr[j] = c;
                        String next = new String(arr);

                        if (!dict.contains(next)) continue;

                        if (!dist.containsKey(next)) {
                            dist.put(next, currDist + 1);
                            queue.offer(next);
                        }

                        if (dist.get(next) == currDist + 1) {

                            parents.putIfAbsent(
                                next, new ArrayList<>()
                            );

                            parents.get(next).add(word);

                            if (next.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    arr[j] = original;
                }
            }
        }

        // DFS + Backtracking
        path.add(endWord);
        dfs(endWord, beginWord);

        return result;
    }

    private void dfs(String word, String beginWord) {

        if (word.equals(beginWord)) {

            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);

            result.add(temp);
            return;
        }

        if (!parents.containsKey(word)) {
            return;
        }

        for (String parent : parents.get(word)) {

            path.add(parent);

            dfs(parent, beginWord);

            path.remove(path.size() - 1);
        }
    }
}
