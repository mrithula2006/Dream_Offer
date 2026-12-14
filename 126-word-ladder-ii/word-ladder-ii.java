
import java.util.*;

class Solution {
    List<List<String>> result = new ArrayList<>();
    Map<String, List<String>> parents = new HashMap<>();

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return result;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        Map<String, Integer> distance = new HashMap<>();
        distance.put(beginWord, 0);

        while (!queue.isEmpty()) {
            String word = queue.poll();
            int level = distance.get(word);

            char[] arr = word.toCharArray();

            for (int i = 0; i < arr.length; i++) {
                char original = arr[i];

                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == original) continue;

                    arr[i] = c;
                    String next = new String(arr);

                    if (set.contains(next)) {
                        if (!distance.containsKey(next)) {
                            distance.put(next, level + 1);
                            queue.offer(next);
                            parents.putIfAbsent(next, new ArrayList<>());
                            parents.get(next).add(word);
                        } 
                        else if (distance.get(next) == level + 1) {
                            parents.get(next).add(word);
                        }
                    }
                }

                arr[i] = original;
            }
        }

        if (!distance.containsKey(endWord)) {
            return result;
        }

        List<String> path = new ArrayList<>();
        path.add(endWord);

        backtrack(endWord, beginWord, path);

        return result;
    }

    void backtrack(String word, String beginWord, List<String> path) {

        if (word.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            result.add(temp);
            return;
        }

        if (parents.containsKey(word)) {
            for (String parent : parents.get(word)) {
                path.add(parent);
                backtrack(parent, beginWord, path);
                path.remove(path.size() - 1);
            }
        }
    }
}
