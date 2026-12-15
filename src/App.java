import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        String des = "";
        String p = "Fodyh ghvfliudgd:" +
                "7zQxdglKtSAT8ka8ks1UQ+JWtEXQKTOKx+t3n7lokvn=";

        char asci[] = p.toCharArray();
        for (int j = 0; j < asci.length; j++) {
            if (Character.isLetter(asci[j])) {
                if (asci[j] - 3 < 65) {
                    des += (char) (90 - (3 - (65 - asci[j])));
                } else {
                    if (asci[j] - 3 < 97) {
                        des += (char) (122 - (3 - (97 - asci[j])));
                    } else {
                        des += (char) (asci[j] - 3);
                    }
                }
            } else {
                des += asci[j];
            }

            System.out.println(des);
        }

    }
}
