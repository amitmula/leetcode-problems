package array;

import org.junit.jupiter.api.Test;

import java.util.List;

class GroupAnagramsTest {

    GroupAnagrams problem = new GroupAnagrams();
    @Test
    void groupAnagrams() {
        List<List<String>> lists = problem.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        System.out.println(lists);
        lists = problem.groupAnagrams(new String[]{""});
        System.out.println(lists);
        lists = problem.groupAnagrams(new String[]{"a"});
        System.out.println(lists);
        lists = problem.groupAnagrams(new String[]{"cab","tin","pew","duh","may","ill","buy","bar","max","doc"});
        System.out.println(lists);
    }
}