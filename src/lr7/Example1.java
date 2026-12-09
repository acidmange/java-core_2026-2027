package lr7;

public class Example1 {

    public static void main(String[] args) {

        // Создание объекта родительского класса
        SuperClassTest superClassObject =
                new SuperClassTest("передал в конструктор суперкласса");

        String className = superClassObject.toString();
        System.out.println(className);

        // Создание объекта подкласса через конструктор
        // с одним параметром
        SubClassTest subClassObject1 =
                new SubClassTest("передал в конструктор подкласса");

        String subClassName = subClassObject1.toString();
        System.out.println(subClassName);

        // Создание объекта подкласса через конструктор
        // с двумя параметрами
        SubClassTest subClassObject2 =
                new SubClassTest(
                        "передал в конструктор подкласса",
                        "где два параметра"
                );

        String subClassName2 = subClassObject2.toString();
        System.out.println(subClassName2);
    }
}


// Родительский класс (суперкласс)
class SuperClassTest {

    private String str1;

    // Конструктор с одним параметром
    SuperClassTest(String strEx) {
        this.str1 = strEx;
    }

    // Конструктор без параметров
    SuperClassTest() {
    }

    // Переопределение метода класса Object
    @Override
    public String toString() {
        String superClassNameAndFieldValue;

        superClassNameAndFieldValue = "super" + "\n" +
                " Class name: " + this.getClass().getSimpleName() + "\n" +
                " str 1 = " + this.getStr1();

        return superClassNameAndFieldValue;
    }

    public String getStr1() {
        return str1;
    }

    public void setStr1(String str1) {
        this.str1 = str1;
    }
}


// Дочерний класс (подкласс)
class SubClassTest extends SuperClassTest {

    private String str2;
    private String str3;

    // Конструктор с одним параметром
    SubClassTest(String strEx) {

        // Явный вызов конструктора родительского класса
        super(strEx);
    }

    // Конструктор с двумя параметрами
    SubClassTest(String strEx2, String strEx3) {

        // Здесь Java неявно вызывает super()

        this.str2 = strEx2;
        this.str3 = strEx3;
    }

    // Переопределение метода родительского класса
    @Override
    public String toString() {
        String ClassNameAndFieldValue;

        ClassNameAndFieldValue = "sub" + "\n" +
                " Class name: " + this.getClass().getSimpleName() + "\n" +
                " str 1 = " + this.getStr1() + "\n" +
                " str 2 = " + this.str2 + "\n" +
                " str 3 = " + this.str3;

        return ClassNameAndFieldValue;
    }

    public String getStr3() {
        return str3;
    }

    public void setStr3(String str3) {
        this.str3 = str3;
    }

    public String getStr2() {
        return str2;
    }

    public void setStr2(String str2) {
        this.str2 = str2;
    }
}