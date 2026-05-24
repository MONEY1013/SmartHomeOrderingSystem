package cdut._202419020211.util;


public class GenerateFamilyCodeUtil {
    public static String generateFamilyCode() {
        // 生成6位随机数字
        return String.format("%06d", (int) (Math.random() * 1000000));
    }
}
