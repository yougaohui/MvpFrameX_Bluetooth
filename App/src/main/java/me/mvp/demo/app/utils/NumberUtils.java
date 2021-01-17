package me.mvp.demo.app.utils;


import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Created by gaohui.you on 2018/9/15 0015
 * Email:839939978@qq.com
 */
public class NumberUtils {
    /**
     * 格式化为指定位小数的数字,返回未使用科学计数法表示的具有指定位数的字符串。
     * 该方法舍入模式：向“最接近的”数字舍入，如果与两个相邻数字的距离相等，则为向上舍入的舍入模式。
     * <pre>
     * 	"3.1415926", 1			--> 3.1
     * 	"3.1415926", 3			--> 3.142
     * 	"3.1415926", 4			--> 3.1416
     * 	"3.1415926", 6			--> 3.141593
     * 	"1234567891234567.1415926", 3	--> 1234567891234567.142
     * </pre>
     *
     * @param precision 小数精确度总位数,如2表示两位小数
     * @return 返回数字格式化后的字符串表示形式(注意返回的字符串未使用科学计数法)
     */
    public static String keepPrecision(String number, int precision) {
        BigDecimal bg = new BigDecimal(number);
        return bg.setScale(precision, BigDecimal.ROUND_HALF_UP).toPlainString();
    }

    public static String keepPrecision(String number, int precision, int roundMode) {
        BigDecimal bg = new BigDecimal(number);
        return bg.setScale(precision, roundMode).toPlainString();
    }

    /**
     * 格式化为指定位小数的数字,返回未使用科学计数法表示的具有指定位数的字符串。<br>
     * 该方法舍入模式：向“最接近的”数字舍入，如果与两个相邻数字的距离相等，则为向上舍入的舍入模式。<br>
     * 如果给定的数字没有小数，则转换之后将以0填充；例如：int 123  1 --> 123.0<br>
     * <b>注意：</b>如果精度要求比较精确请使用 keepPrecision(String number, int precision)方法
     *
     * @param precision 小数精确度总位数,如2表示两位小数
     * @return 返回数字格式化后的字符串表示形式(注意返回的字符串未使用科学计数法)
     */
    public static String keepPrecision(Number number, int precision) {
        return keepPrecision(String.valueOf(number), precision);
    }

    public static String keepPrecision(Number number, int precision,int roundMode) {
        return keepPrecision(String.valueOf(number), precision,roundMode);
    }

    /**
     * 对double类型的数值保留指定位数的小数。<br>
     * 该方法舍入模式：向“最接近的”数字舍入，如果与两个相邻数字的距离相等，则为向上舍入的舍入模式。<br>
     * <b>注意：</b>如果精度要求比较精确请使用 keepPrecision(String number, int precision)方法
     *
     * @param number    要保留小数的数字
     * @param precision 小数位数
     * @return double 如果数值较大，则使用科学计数法表示
     */
    public static double keepPrecision(double number, int precision) {
        BigDecimal bg = new BigDecimal(number);
        return bg.setScale(precision, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * 对float类型的数值保留指定位数的小数。<br>
     * 该方法舍入模式：向“最接近的”数字舍入，如果与两个相邻数字的距离相等，则为向上舍入的舍入模式。<br>
     * <b>注意：</b>如果精度要求比较精确请使用 keepPrecision(String number, int precision)方法
     *
     * @param number    要保留小数的数字
     * @param precision 小数位数
     * @return float 如果数值较大，则使用科学计数法表示
     */
    public static float keepPrecision(float number, int precision) {
        BigDecimal bg = new BigDecimal(number);
        return bg.setScale(precision, BigDecimal.ROUND_HALF_UP).floatValue();
    }


    /**
     * @param bytes
     * @return int
     * @Description: 二进制转换成十进制
     */
    public static byte binaryToDecimal(byte[] bytes) {
        String str = "";
        for (int i = bytes.length - 1; i >= 0; i--) {
            str += bytes[i];
        }
        BigInteger bi = new BigInteger(str.trim(), 2);
        //转换为BigInteger类型
        return bi.byteValue();
    }

    /**
     * 整形转二进制
     *
     * @return
     */
    public static byte[] intToBinary(int data) {
        byte[] bytes = new byte[8];
        for (int i = 0; i < 8; i++) {
            bytes[i] = (byte) ((data >> i) & 1);
        }
        return bytes;
    }

    // int转换为byte[4]数组
    public static byte[] floatToBytes(int i) {
        byte[] b = new byte[4];
        b[0] = (byte) ((i & 0xff000000) >> 24);
        b[1] = (byte) ((i & 0x00ff0000) >> 16);
        b[2] = (byte) ((i & 0x0000ff00) >> 8);
        b[3] = (byte) (i & 0x000000ff);
        return b;
    }

    // 从byte数组的index处的连续4个字节获得一个int
    public static int bytesToInt(byte[] arr, int index) {
        return (0xff000000 & (arr[index + 0] << 24)) |
                (0x00ff0000 & (arr[index + 1] << 16)) |
                (0x0000ff00 & (arr[index + 2] << 8)) |
                (0x000000ff & arr[index + 3]);
    }

    // float转换为byte[4]数组
    public static byte[] floatToBytes(float f) {
        int intbits = Float.floatToIntBits(f);//将float里面的二进制串解释为int整数
        return floatToBytes(intbits);
    }

    // 从byte数组的index处的连续4个字节获得一个float
    public static float bytesToFloat(byte[] arr, int index) {
        return keepPrecision(Float.intBitsToFloat(bytesToInt(arr, index)), 2);
    }

    //组合数组
    public static byte[] combineBytes(byte[] bytes1, byte[] bytes2) {
        byte[] bytes = new byte[bytes1.length + bytes2.length];
        int j = 0;
        for (int i = 0; i < bytes1.length; i++) {
            bytes[j++] = bytes1[i];
        }

        for (int i = 0; i < bytes2.length; i++) {
            bytes[j++] = bytes2[i];
        }
        return bytes;
    }


    //long类型转成byte数组
    public static byte[] longToByte(long number) {
        long temp = number;
        byte[] b = new byte[8];
        for (int i = 0; i < b.length; i++) {
            b[i] = new Long(temp & 0xff).byteValue();//将最低位保存在最低位
            temp = temp >> 8; // 向右移8位
        }
        return b;
    }

    //byte数组转成long
    public static long byteToLong(byte[] b) {
        long s = 0;
        long s0 = b[0] & 0xff;// 最低位
        long s1 = b[1] & 0xff;
        long s2 = b[2] & 0xff;
        long s3 = b[3] & 0xff;
        long s4 = b[4] & 0xff;// 最低位
        long s5 = b[5] & 0xff;
        long s6 = b[6] & 0xff;
        long s7 = b[7] & 0xff;

        // s0不变
        s1 <<= 8;
        s2 <<= 16;
        s3 <<= 24;
        s4 <<= 8 * 4;
        s5 <<= 8 * 5;
        s6 <<= 8 * 6;
        s7 <<= 8 * 7;
        s = s0 | s1 | s2 | s3 | s4 | s5 | s6 | s7;
        return s;
    }

    /**
     * 注释：字节数组到int的转换！
     *
     * @param b
     * @return
     */
    public static int bytesToInt(byte[] b) {
        int s;
        int s0 = b[0] & 0xff;// 最低位
        int s1 = b[1] & 0xff;
        int s2 = b[2] & 0xff;
        int s3 = b[3] & 0xff;
        s3 <<= 24;
        s2 <<= 16;
        s1 <<= 8;
        s = s0 | s1 | s2 | s3;
        return s;
    }


    public static byte[] shortToBytes(short n) {

        byte[] b = new byte[2];

        b[1] = (byte) (n & 0xff);

        b[0] = (byte) ((n >> 8) & 0xff);

        return b;

    }


    public static short bytesToShort(byte[] b) {

        return (short) (b[1] & 0xff

                | (b[0] & 0xff) << 8);

    }

    /**
     * int类型转换成byte[]
     *
     * @param num int数
     * @return byte[]
     */

    public static byte[] intToBytes(int num) {

        byte[] b = new byte[4];

        for (int i = 0; i < 4; i++) {

            b[i] = (byte) (num >>> (24 - i * 8));

        }

        return b;

    }

    public static int bytes2int(byte[] b) {

        int mask = 0xff;

        int temp = 0;

        int res = 0;

        for (int i = 0; i < 4; i++) {

            res <<= 8;

            temp = b[i] & mask;

            res |= temp;

        }

        return res;

    }

    public static byte[] longToBytes(long num) {

        byte[] b = new byte[8];

        for (int i = 0; i < 8; i++) {

            b[i] = (byte) (num >>> (56 - i * 8));

        }

        return b;

    }

    public static short getUnsignedByteaa(byte data){
        return (short) (data & 0x00ff);// 部分编译器会把最高位当做符号位，因此写成0x0FF.
    }

    public static int getUnsignedByte (short data){      //将data字节型数据转换为0~65535 (0xFFFF 即 WORD)。
        return data&0x0FFFF;
    }

    public static long getUnsignedIntt (int data){     //将int数据转换为0~4294967295 (0xFFFFFFFF即DWORD)。
        return data&0x0FFFFFFFFl;
    }
}
