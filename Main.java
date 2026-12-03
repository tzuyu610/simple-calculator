package calculator;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 简易计算器主程序（控制台交互入口）。
 *
 * <p>运行后循环显示菜单：输入两个数字和运算符，程序输出结果；
 * 用户可以继续计算，也可以选择退出。</p>
 *
 * <p>包含的基础异常处理：</p>
 * <ul>
 *     <li>输入的不是数字 → InputMismatchException；</li>
 *     <li>除数为 0 → ArithmeticException；</li>
 *     <li>运算符非法 → IllegalArgumentException；</li>
 *     <li>退出选项输入错误时重新提示。</li>
 * </ul>
 *
 * <p>难度等级：低。</p>
 *
 * @author 课程作业作者（请在提交前替换为本人姓名 / 学号）
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("===== 简易计算器 =====");

        // 外层循环：一次计算结束后询问是否继续
        while (true) {
            try {
                System.out.print("\n请输入第一个数字：");
                double a = scanner.nextDouble();

                System.out.print("请输入第二个数字：");
                double b = scanner.nextDouble();

                System.out.print("请输入运算符（+、-、*、/）：");
                // next() 读取一个非空白 token，charAt(0) 取第一个字符作为运算符
                char operator = scanner.next().charAt(0);

                double result = calculator.calculate(a, b, operator);
                System.out.printf("计算结果：%.2f %c %.2f = %.2f%n", a, operator, b, result);

            } catch (InputMismatchException e) {
                // 输入无法解析为数字时，清空错误输入，避免死循环
                System.out.println("输入错误：请输入有效的数字。");
                scanner.next();
            } catch (ArithmeticException e) {
                System.out.println("运算错误：" + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("运算符错误：" + e.getMessage());
            }

            // 询问是否再算一次
            System.out.print("\n是否继续计算？输入 y 继续，其他键退出：");
            String choice = scanner.next();
            if (!choice.equalsIgnoreCase("y")) {
                System.out.println("感谢使用，程序退出。");
                break;
            }
        }

        scanner.close();
    }
}
