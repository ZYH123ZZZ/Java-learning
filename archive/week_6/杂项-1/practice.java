import java.util.Scanner;

public class practice {

    public static void main(String[] args) {
        String[][] numAndName = {{"1", "苹果"}, {"2", "香蕉"}, {"3", "梨"}};
        double[][] numAndPrice = {{1, 3.5}, {2, 3}, {3, 4.5}};

        while (true) {
            System.out.println("1.查看商品  2.结算商品");
            Scanner sc = new Scanner(System.in);
            System.out.print("请输入操作编号: ");
            Integer num = sc.nextInt();
            switch (num) {
                case 1:
                    getGoodsInfo(numAndName);
                    break;
                case 2:
                    System.out.print("请输入商品编号: ");
                    Integer n = sc.nextInt();
                    System.out.print("请输入商品重量（kg）: ");
                    double w = sc.nextDouble();
                    submitOrder(numAndPrice, n, w);
                    break;
                default:
                    System.out.println("操作输入有误！");
            }
        }
    }

    private static void getGoodsInfo(String[][] goods) {
        for (int i = 0; i < goods.length; i++) {
            for (int j = 0; j < goods[i].length; j++) {
                System.out.print(goods[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void submitOrder(double[][] numAndPrice, Integer n, double w) {
        for (int i = 0; i < numAndPrice.length; i++) {
            if (numAndPrice[i][0] == n) {
                double price = numAndPrice[i][1] * w;
                System.out.println("本次结算金额: " + price + "元");
            }
        }
    }
}