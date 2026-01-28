import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int doorstep = 1000; // порог начала рассчета бонусов
        int deposit = 1100;  // внесенная сумма
        int score = 100;   // счет клиента
        int ratio = 100; // коэффициент рассчета бонусов
        int bonus = deposit / ratio;

        score = deposit > 1000 ? score + deposit + bonus : score + deposit;
        System.out.println("на вашем счете " + score + " рублей");
        //   bonus = deposit > 1000 ? bonus : 0;
        if (bonus < 11) {
            bonus = 0;
        }
        System.out.println("у вас " + bonus + " бонусных рублей");
    }
}