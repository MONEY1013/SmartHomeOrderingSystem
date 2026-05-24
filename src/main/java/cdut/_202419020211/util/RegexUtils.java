package cdut._202419020211.util;

import java.util.regex.Pattern;

/**
 * 正则表达式工具类
 * 提供常用的正则验证方法
 */
public class RegexUtils {

    /**
     * 手机号正则表达式 (中国大陆)
     * 规则：1开头，第二位为3-9，后面跟9位数字
     */
    public static final String PHONE_REGEX = "^1[3-9]\\d{9}$";

    /**
     * 邮箱正则表达式
     * 规则：用户名@域名.后缀
     */
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";

    /**
     * 密码正则表达式
     * 规则：至少8位，包含大小写字母、数字
     */
    public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,}$";

    /**
     * 身份证号码正则表达式 (18位)
     */
    public static final String ID_CARD_REGEX = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";

    /**
     * 用户名正则表达式 (4-20位字母、数字、下划线)
     */
    public static final String USERNAME_REGEX = "^[a-zA-Z0-9_]{4,20}$";

    /**
     * 真实姓名正则表达式 (2-10位中文字符)
     */
    public static final String REAL_NAME_REGEX = "^[\\u4e00-\\u9fa5]{2,10}$";

    /**
     * QQ号正则表达式 (5-11位数字)
     */
    public static final String QQ_REGEX = "^[1-9][0-9]{4,10}$";

    /**
     * IP地址正则表达式 (IPv4)
     */
    public static final String IP_REGEX = "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";

    /**
     * URL正则表达式
     */
    public static final String URL_REGEX = "^([hH][tT][tT][pP][sS]?://)?[\\w-]+(\\.[\\w-]+)+([\\w.,@?^=%&:/~+#-]*[\\w@?^=%&/~+#-])?$";

    /**
     * 邮政编码正则表达式 (6位数字)
     */
    public static final String POST_CODE_REGEX = "^\\d{6}$";

    // 预编译正则表达式以提高性能
    private static final Pattern PHONE_PATTERN = Pattern.compile(PHONE_REGEX);
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);
    private static final Pattern ID_CARD_PATTERN = Pattern.compile(ID_CARD_REGEX);
    private static final Pattern USERNAME_PATTERN = Pattern.compile(USERNAME_REGEX);
    private static final Pattern REAL_NAME_PATTERN = Pattern.compile(REAL_NAME_REGEX);
    private static final Pattern QQ_PATTERN = Pattern.compile(QQ_REGEX);
    private static final Pattern IP_PATTERN = Pattern.compile(IP_REGEX);
    private static final Pattern URL_PATTERN = Pattern.compile(URL_REGEX);
    private static final Pattern POST_CODE_PATTERN = Pattern.compile(POST_CODE_REGEX);

    /**
     * 验证手机号
     * @param phone 手机号字符串
     * @return 是否匹配
     */
    public static boolean isPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 验证邮箱
     * @param email 邮箱字符串
     * @return 是否匹配
     */
    public static boolean isEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 验证密码强度
     * @param password 密码字符串
     * @return 是否匹配
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * 验证身份证号码
     * @param idCard 身份证号码字符串
     * @return 是否匹配
     */
    public static boolean isIdCard(String idCard) {
        if (idCard == null || idCard.trim().isEmpty()) {
            return false;
        }
        return ID_CARD_PATTERN.matcher(idCard).matches();
    }

    /**
     * 验证用户名格式
     * @param username 用户名字符串
     * @return 是否匹配
     */
    public static boolean isUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username).matches();
    }

    /**
     * 验证真实姓名
     * @param realName 真实姓名字符串
     * @return 是否匹配
     */
    public static boolean isRealName(String realName) {
        if (realName == null || realName.trim().isEmpty()) {
            return false;
        }
        return REAL_NAME_PATTERN.matcher(realName).matches();
    }

    /**
     * 验证QQ号码
     * @param qq QQ号字符串
     * @return 是否匹配
     */
    public static boolean isQQ(String qq) {
        if (qq == null || qq.trim().isEmpty()) {
            return false;
        }
        return QQ_PATTERN.matcher(qq).matches();
    }

    /**
     * 验证IP地址
     * @param ip IP地址字符串
     * @return 是否匹配
     */
    public static boolean isIP(String ip) {
        if (ip == null || ip.trim().isEmpty()) {
            return false;
        }
        return IP_PATTERN.matcher(ip).matches();
    }

    /**
     * 验证URL
     * @param url URL字符串
     * @return 是否匹配
     */
    public static boolean isURL(String url) {
        if (url == null || url.trim().isEmpty()) {
            return false;
        }
        return URL_PATTERN.matcher(url).matches();
    }

    /**
     * 验证邮政编码
     * @param postCode 邮政编码字符串
     * @return 是否匹配
     */
    public static boolean isPostCode(String postCode) {
        if (postCode == null || postCode.trim().isEmpty()) {
            return false;
        }
        return POST_CODE_PATTERN.matcher(postCode).matches();
    }

    /**
     * 通用正则匹配
     * @param input 输入字符串
     * @param regex 正则表达式
     * @return 是否匹配
     */
    public static boolean matches(String input, String regex) {
        if (input == null || regex == null) {
            return false;
        }
        return Pattern.matches(regex, input);
    }
}