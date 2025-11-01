import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld bean1 = (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld bean2 = (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println("HelloWorld beans: " + (bean1 == bean2));

        Cat cat1 = (Cat) applicationContext.getBean("cat");
        Cat cat2 = (Cat) applicationContext.getBean("cat");
        System.out.println("Cat beans: " + (cat1 == cat2));

        System.out.println("bean1: " + bean1);
        System.out.println("bean2: " + bean2);
        System.out.println("cat1: " + cat1);
        System.out.println("cat2: " + cat2);
    }
}