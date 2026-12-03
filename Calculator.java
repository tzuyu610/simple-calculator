package calculator;

/**
 * 简易计算器的核心计算类。
 *
 * <p>本类只负责“运算”这一件事：接收两个数字与运算符，返回计算结果，
 * 不直接处理控制台输入输出，便于单独理解和测试。</p>
 *
 * <p>难度等级：低（基础四则运算）。</p>
 *
 * @author 课程作业作者（请在提交前替换为本人姓名 / 学号）
 */
public class Calculator {

    /**
     * 根据运算符对两个数字进行四则运算。
     *
     * @param a        第一个操作数
     * @param b        第二个操作数
     * @param operator 运算符：+、-、*、/
     * @return 运算结果
     * @throws IllegalArgumentException 当运算符不支持时抛出
     * @throws ArithmeticException      当除数为 0 时抛出
     */
    public double calculate(double a, double b, char operator) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                // 除零检查：分母为 0 时交给 JDK 抛出 ArithmeticException
                if (b == 0) {
                    throw new ArithmeticException("除数不能为 0。");
                }
                return a / b;
            default:
                // 非法运算符：明确抛出带提示信息的异常
                throw new IllegalArgumentException("不支持的运算符：" + operator);
        }
    }
}
