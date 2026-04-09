import java.util.Random;
import java.util.Scanner;

public class Monster {
    private String image = "Mm";
    private final int x, y;
    Random r = new Random();

    Monster(int sizeBoard){
        this.y = r.nextInt(sizeBoard - 1);
        this.x = r.nextInt(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public boolean conflictPerson(int perX, int perY){

        return perY - 1 == this.y && perX - 1 == this.x;
    }

    public void setImage(String image) {

        this.image = image;
    }

    public boolean taskMonster(int difficultGame){
        System.out.println("Ответь на вопрос: могут ли извергаться вулканы под водой?");
        System.out.println("Введите 'да' или 'нет':");
        Scanner sc = new Scanner(System.in);
        String ans = sc.nextLine();

        if ("да".equals(ans)) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        }
        System.out.println("Ты проиграл эту битву!");
        return false;
    }
}
