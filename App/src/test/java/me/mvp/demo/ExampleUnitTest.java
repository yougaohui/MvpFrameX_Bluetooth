package me.mvp.demo;

import android.util.Log;

import com.blankj.utilcode.util.ConvertUtils;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void addition_isCorrect() {
        assertEquals(4, 2 + 2);
    }

    @Test
    public void test(){
        System.out.println(ConvertUtils.bytes2HexString(encode()));
    }

    private final byte HEADER = (byte) 0xFA;

    protected byte[] encode() {
        byte[] payload = null;
        System.out.println(ConvertUtils.bytes2HexString(payload));
        if (payload != null) {
            byte[] data = new byte[4 + payload.length];
            int index = 0;
            data[index++] = HEADER;
            data[index++] = 1;
            data[index++] = (byte) payload.length;
            for (byte b : payload) {
                data[index++] = b;
            }
            data[index++] = calCheckCode(data);
            return data;
        } else {
            byte[] data = new byte[4];
            int index = 0;
            data[index++] = HEADER;
            data[index++] = 1;
            data[index++] = 0;
            data[index++] = calCheckCode(data);
            return data;
        }
    }

    private byte calCheckCode(byte[] data) {
        byte checkCode = 0;
        for (int i = 1; i < data.length; i++) {
            checkCode ^= data[i];
        }
        System.out.println("checkCode:"+checkCode);
        return checkCode;
    }
}