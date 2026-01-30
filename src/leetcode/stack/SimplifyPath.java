package leetcode.stack;

import java.util.Stack;

public class SimplifyPath {


    public static String simplifyPath(String path) {

        String[] folders = path.split("/");
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < folders.length; i++) {
            if (folders[i].equals("..") && !stack.isEmpty()) {
                stack.pop();
            } else if (folders[i].equals("") || folders[i].equals(".")) {
//                continue;
            } else {
                if(folders[i].equals("..")){
                    continue;
                }
                stack.push( folders[i]);
            }
        }
        StringBuilder outputpath = new StringBuilder("");
        for (String dir : stack) {
            outputpath = outputpath.append("/").append(dir);
        }

        if (outputpath.length() == 0){
            outputpath.append("/");
        }


        return outputpath.toString();
    }

    public static void main(String[] args) {
        String path = "/.../a/../b/c/../d/./";
        String out = simplifyPath(path);

        System.out.println(out);
    }
}
