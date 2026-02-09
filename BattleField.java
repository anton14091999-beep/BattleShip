package Final;


import java.util.Arrays;
import java.util.Scanner;

public class BattleField {
    private CellStatus[][] field;
    private CellStatus[][] fieldForEnemy;

    public String getPlayer() {
        return player;
    }

    public Ship[] getShips() {
        return ships;
    }

    private String player;
    private Ship[] ships;
    private boolean defeat = false;

    public boolean isDefeat() {
        return defeat;
    }

    BattleField(String player){
        placeShips(player);
    }

    public void placeShips(String player){
        this.player = player;
        field = new CellStatus[10][10];
        //Инициализируем поле пустотой
        for(CellStatus[] cellStatuses : field){
            Arrays.fill(cellStatuses, CellStatus.FREE);
        }
        ships = new Ship[10];
        //Инициализируем поле, которе отображается противнику
        fieldForEnemy = new CellStatus[10][10];
        for(CellStatus[] cellStatuses : fieldForEnemy){
            Arrays.fill(cellStatuses, CellStatus.FREE);
        }
        System.out.println("Начнем заполнение игрового поля " + player);
        printField();
//        while (!placeShip(4, 0));
//        System.out.println();
//        printField();
//        while (!placeShip(3, 1));
//        System.out.println();
//        printField();
//        while (!placeShip(3, 2));
//        System.out.println();
//        printField();
//        while (!placeShip(2, 1));
//        System.out.println();
//        printField();
//        while (!placeShip(2, 2));
//        System.out.println();
//        printField();
//        while (!placeShip(2, 3));
//        System.out.println();
//        printField();
        while (!placeShip(1, 1));
        System.out.println();
        printField();
        while (!placeShip(1, 2));
        System.out.println();
        printField();
//        while (!placeShip(1, 3));
//        System.out.println();
//        printField();
//        while (!placeShip(1, 4));
//        System.out.println();
//        printField();
        for (int i = 0; i < 10; i++) {
            System.out.println();
        }
        System.out.println("Формирование поля игрока " + player + " завершено");
        System.out.println();
    }

    private boolean placeShip(int size, int number){
        //Запрашиваем координаты
        int switchCase = 10 * size + number;
        switch (switchCase){
            case 40:
                System.out.println("Введите координаты четырехпалубного корабля (формат: x,y;x,y;x,y;x,y):");
                break;
            case 31:
                System.out.println("Введите координаты первого трехпалубного корабля (формат: x,y;x,y;x,y):");
                break;
            case 32:
                System.out.println("Введите координаты второго трехпалубного корабля (формат: x,y;x,y;x,y):");
                break;
            case 21:
                System.out.println("Введите координаты первого двухпалубного корабля (формат: x,y;x,y):");
                break;
            case 22:
                System.out.println("Введите координаты второго двухпалубного корабля (формат: x,y;x,y):");
                break;
            case 23:
                System.out.println("Введите координаты третьего двухпалубного корабля (формат: x,y;x,y):");
                break;
            case 11:
                System.out.println("Введите координаты первого однопалубного корабля (формат: x,y):");
                break;
            case 12:
                System.out.println("Введите координаты второго однопалубного корабля (формат: x,y):");
                break;
            case 13:
                System.out.println("Введите координаты третьего однопалубного корабля (формат: x,y):");
                break;
            case 14:
                System.out.println("Введите координаты четвертого однопалубного корабля (формат: x,y):");
                break;
        }

        //Формируем массив точек
        Scanner scanner = new Scanner(System.in);
        CellCoords[] coords = new CellCoords[size];
        String[] coordsString = scanner.nextLine().split(";");
        if (coordsString.length < size){
            System.out.println("Некорректный ввод");
            return false;
        }

        for (int i = 0; i < coords.length; i++) {
            String[] parts = coordsString[i].split(",");
            if (parts.length < 2){
                System.out.println("Некорректный ввод");
                return false;
            }
            coords[i] = new CellCoords();
            try{coords[i].setX(Integer.parseInt(parts[0]));}
            catch (NumberFormatException e){
                System.out.println("Некорректный ввод");
                return false;
            }
            try{coords[i].setY(Integer.parseInt(parts[1]));}
            catch (NumberFormatException e){
                System.out.println("Некорректный ввод");
                return false;
            }
            //Сразу проверяем корректность координат клетки
            if (coords[i].getX() > 9 || coords[i].getX() < 0 || coords[i].getY() > 9 || coords[i].getY()<0){
                System.out.println("Расположение корабля невозможно, точка "  + coords[i].getX() + "," + coords[i].getY() + " вне игрового поля" );
                return false;
            }
            //Сразу проверяем пустая ли клетка
            if (field[coords[i].getY()][coords[i].getX()] != CellStatus.FREE){
                System.out.println("Расположение корабля невозможно, точка " + coords[i].getX() + "," + coords[i].getY() + " занята");
                return false;
            }
        }


        //Проверяем, что координаты располагаются в линию и не равны друг другу
        //Берем первую точку как опорную
        CellCoords refCell = coords[0];
        //Предполагаем что корабль расположен или вертикально, или горизонтально
        boolean isVert = true;
        boolean isHor = true;
        for (CellCoords coord : coords) {
            if (coord.getX() != refCell.getX()) {
                isVert = false;
                break;
            }
        }
        for (CellCoords coord : coords) {
            if (coord.getY() != refCell.getY()) {
                isHor = false;
                break;
            }
        }
        if (!isHor && !isVert){
            System.out.println("Неверное расположение корабля, нарушение геометрии");
            return false;
        }
        //Проверяем что координаты не повторяются и нет разрывов
        if (isVert) {
            for (int i = 0; i < coords.length - 1; i++) {
                for (int j = i + 1; j < coords.length; j++) {
                    if (coords[i].getY() == coords[j].getY()){
                        System.out.println("Обнаружена повторяющаяся точка");
                        return false;
                    }
                }
                if (Math.abs(coords[i].getY()-coords[i+1].getY()) > 1){
                    System.out.println("Обнаружен разрыв между координатами");
                    return false;
                }
            }
        }
        if (isHor) {
            for (int i = 0; i < coords.length - 1; i++) {
                for (int j = i + 1; j < coords.length; j++) {
                    if (coords[i].getX() == coords[j].getX()){
                        System.out.println("Обнаружена повторяющаяся точка");
                        return false;
                    }
                }
                if (Math.abs(coords[i].getX()-coords[i+1].getX()) > 1){
                    System.out.println("Обнаружен разрыв между координатами");
                    return false;
                }
            }
        }
        //Если все прошло хорошо, располагаем корабль на поле
        for (CellCoords coord : coords){
            field[coord.getY()][coord.getX()] = CellStatus.SHIP;
        }
        //создаем корабль
        for (int i = 0; i < ships.length; i++){
            if (ships[i] == null){
                ships[i] = new Ship(size, coords);
                break;
            }
        }
        //Добавление ореола кораблю
        for(CellCoords coord : coords){
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if ((coord.getY() + i) >= 0 && (coord.getY() + i) <= 9 && (coord.getX() + j) >= 0 && (coord.getX() + j) <= 9 && field[coord.getY() + i][coord.getX() + j] == CellStatus.FREE){
                        field[coord.getY() + i][coord.getX() + j] = CellStatus.HALO;
                    }
                }
            }
        }
        return true;
    }

    public void printField(){
        for(CellStatus[] cells : field){
            for (CellStatus cell : cells){
                System.out.print(cell);
            }
            System.out.println();
        }
    }

    public void printFieldForEnemy(){
        for(CellStatus[] cells : fieldForEnemy){
            for (CellStatus cell : cells){
                System.out.print(cell);
            }
            System.out.println();
        }
    }

    public void shoot (String attackingPlayer){
        Scanner scanner = new Scanner(System.in);
        boolean miss = false;
        System.out.println("Поле Вашего противника");
        printFieldForEnemy();
        while (!miss) {
            System.out.println(attackingPlayer + " введите координаты для удара (формат x,y):");
            String[] coordsString = scanner.nextLine().split(",");
            if (coordsString.length < 2) {
                System.out.println("Некорректный ввод");
                continue;
            }
            CellCoords coords = new CellCoords();
            try {
                coords.setX(Integer.parseInt(coordsString[0]));
                coords.setY(Integer.parseInt(coordsString[1]));

            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод");
                continue;
            }
            //Игрок промахнулся
            if (field[coords.getY()][coords.getX()] == CellStatus.FREE || field[coords.getY()][coords.getX()] == CellStatus.HALO ||
                    field[coords.getY()][coords.getX()] == CellStatus.DAMAGED) {
                System.out.println("Мимо!");
                field[coords.getY()][coords.getX()] = CellStatus.HALO;
                fieldForEnemy[coords.getY()][coords.getX()] = CellStatus.HALO;
                miss = true; // Прерываем цикл выстрелов
            }
            //Игрок попал
            if (field[coords.getY()][coords.getX()] == CellStatus.SHIP) {
                field[coords.getY()][coords.getX()] = CellStatus.DAMAGED;
                //Заменяем клетку на поле
                fieldForEnemy[coords.getY()][coords.getX()] = CellStatus.DAMAGED;
                //Передаем урон соответствующему кораблю
                for (int i = 0; i < ships.length; i++) {
                    //Если корабля не существует, смотрим следующий
                    if (ships[i] == null)
                        continue;

                    for (CellCoords cellCoords : ships[i].getCoords()){
                        if (cellCoords.getX() == coords.getX() && cellCoords.getY() == coords.getY()) {
                            if (ships[i].takeDamage()) //Если метод возвращает true, корабль потонул и мы удаляем его с поля
                                ships[i] = null;
                        }
                    }
                }
                //Проверяем остались ли на поле еще корабли
                //Предполагаем, что игрок проиграл
                defeat = true;
                //Проверяем проиграл ли игрок
                for (Ship ship : ships){
                    if (ship != null){
                        defeat = false;
                        break;
                    }
                }
            }
            printFieldForEnemy();
            if (isDefeat()){
                System.out.println("Победа! Игрок " + attackingPlayer + " победил.");
                break;
            }

        }

    }







}





