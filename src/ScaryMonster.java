import java.util.Scanner;

public class ScaryMonster extends Monster {
    private String image = "Sм";

    ScaryMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

     @Override
    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("Ответьте на вопрос: как называется гигантская волна, которую может вызвать подводное извержение?");
        Scanner sc = new Scanner(System.in);
        String ans = sc.nextLine();

        if ("цунами".equals(ans)) {
            System.out.println("Верно! Ты победил монстра");
            return true;
        } else {
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}
