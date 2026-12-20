public class Que4 {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        boolean[] counted = new boolean[tags.length];

        for (int i = 0; i < tags.length; i++) {
            if (counted[i]) {
                continue;
            }
            int count = 0;

            for (int j = i; j < tags.length; j++) {

                if (tags[i] == tags[j]) {
                    count++;
                    counted[j] = true;
                }
            }
            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}

