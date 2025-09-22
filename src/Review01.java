
public class Review01 {

    public static void main(String[] args) {

        int teika = 1500;
        int syouhizei = tax(teika);
        int zeikomi = teika + syouhizei;
        System.out.println(teika + "円の商品の税込価格は" + zeikomi + "円（消費税は" + syouhizei + "円）です。");

    }

    public static int tax(int teika) {
        int zeiritsu = 10;
        int result = teika * zeiritsu / 100;
        return result;
    }
}
