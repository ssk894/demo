package com.example.util;

public final class AmountToChinese {
    private static final String[] UPPER_NUMS = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};
    private static final String[] UNITS = {"佰", "拾", "万", "仟", "佰", "拾", "元"};

    private AmountToChinese() {}

    /**
     * Convert an integer amount to a fixed-format uppercase Chinese amount string.
     * Format: [百万位佰][十万位拾][万位万][千位仟][百位佰][十位拾][个位元]
     * Examples:
     *  - 2135 -> 零佰零拾零万贰仟壹佰叁拾伍元
     *  - 789  -> 零佰零拾零万零仟柒佰捌拾玖元
     *
     * @param amount integer in [0, 9_999_999]
     * @return formatted Chinese amount string
     */
    public static String convert(int amount) {
        if (amount < 0 || amount > 9_999_999) {
            throw new IllegalArgumentException("amount must be between 0 and 9,999,999");
        }
        String digits = String.format("%07d", amount);
        StringBuilder result = new StringBuilder(16);
        for (int i = 0; i < 7; i++) {
            int d = digits.charAt(i) - '0';
            result.append(UPPER_NUMS[d]).append(UNITS[i]);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(convert(2135)); // 零佰零拾零万贰仟壹佰叁拾伍元
        System.out.println(convert(789));  // 零佰零拾零万零仟柒佰捌拾玖元
        System.out.println(convert(0));    // 零佰零拾零万零仟零佰零拾零元
    }
}
