package Final;

import java.util.Arrays;
import java.util.Random;

public class BattleShip {
    public static void main(String[] args) {
        //Формируем игровые поля
        BattleField field1 = new BattleField("player1");
        BattleField field2 = new BattleField("player2");
        //Выбираем первого игрока
        Random random = new Random();
        int PlayerNumber = random.nextInt(2);
        //Начинаем игру
        while (true){
            if (PlayerNumber == 0) {
                System.out.println("Ходит игрок " + field1.getPlayer());
                field2.shoot(field1.getPlayer());
                if (field2.isDefeat())
                    break;
                PlayerNumber = 1;
            } else {
                System.out.println("Ходит игрок " + field2.getPlayer());
                field1.shoot(field2.getPlayer());
                if (field1.isDefeat())
                    break;
                PlayerNumber = 0;
            }

        }
        System.out.println("Игра окончена. Спасибо за игру!");
    }
}
