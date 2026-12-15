package placement;

public class Day4_stringBuilerBuildin {
    public static void main(String[] args) {

                StringBuilder sb = new StringBuilder("Hello World");
                StringBuilder sb2 = new StringBuilder("hello world");

                System.out.println(sb.length());
                System.out.println(sb.charAt(0));
                System.out.println(sb.substring(6));
                System.out.println(sb.substring(0, 5));
                System.out.println(sb.toString().equals(sb2.toString()));
                System.out.println(sb.toString().equalsIgnoreCase(sb2.toString()));
                System.out.println(sb.toString().compareTo(sb2.toString()));
                System.out.println(sb.indexOf("o"));
                System.out.println(sb.lastIndexOf("o"));
                System.out.println(sb.indexOf("World") != -1);
                System.out.println(sb.toString().startsWith("Hello"));
                System.out.println(sb.toString().endsWith("World"));
                System.out.println(sb.toString().toUpperCase());
                System.out.println(sb.toString().toLowerCase());

                String s = "hello";
                String result = " ";
                for(int i = s.length() - 1; i >= 0; i--){
                    result += s.charAt(i);
                }
        System.out.println(result);

        String s1 = "hello";
        char[] arr = s1.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        String r = new String(arr);

        System.out.println(r);
        
            }
        }
