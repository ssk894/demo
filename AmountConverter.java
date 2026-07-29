/**
 * 金额转换工具类
 * 将数字金额转换为中文大写形式
 */
public class AmountConverter {
    
    // 中文数字大写
    private static final String[] CHINESE_NUMBERS = {
        "零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"
    };
    
    // 单位
    private static final String[] UNITS = {
        "元", "拾", "佰", "仟", "万", "拾", "佰", "拾"
    };
    
    /**
     * 将金额转换为中文大写
     * @param amount 金额数字
     * @return 中文大写金额字符串
     */
    public static String convertToChinese(int amount) {
        if (amount < 0 || amount > 9999999) {
            throw new IllegalArgumentException("金额必须在0到9999999之间");
        }
        
        // 将数字转换为7位字符串，不足补零
        String numStr = String.format("%07d", amount);
        
        // 构建结果
        StringBuilder result = new StringBuilder();
        
        // 从高位到低位处理
        // 位置0: 百万位
        // 位置1: 十万位
        // 位置2: 万位
        // 位置3: 千位
        // 位置4: 百位
        // 位置5: 十位
        // 位置6: 个位
        
        int[] digits = new int[7];
        for (int i = 0; i < 7; i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        
        // 构建格式：X佰X拾X万X仟X佰X拾X元
        result.append(CHINESE_NUMBERS[digits[0]]).append("佰");
        result.append(CHINESE_NUMBERS[digits[1]]).append("拾");
        result.append(CHINESE_NUMBERS[digits[2]]).append("万");
        result.append(CHINESE_NUMBERS[digits[3]]).append("仟");
        result.append(CHINESE_NUMBERS[digits[4]]).append("佰");
        result.append(CHINESE_NUMBERS[digits[5]]).append("拾");
        result.append(CHINESE_NUMBERS[digits[6]]).append("元");
        
        return result.toString();
    }
    
    /**
     * 主方法，用于测试
     */
    public static void main(String[] args) {
        // 测试用例
        System.out.println("2135 -> " + convertToChinese(2135));
        System.out.println("789 -> " + convertToChinese(789));
        System.out.println("1234567 -> " + convertToChinese(1234567));
        System.out.println("1000000 -> " + convertToChinese(1000000));
        System.out.println("1 -> " + convertToChinese(1));
    }
}
