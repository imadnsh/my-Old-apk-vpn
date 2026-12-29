package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.C3597R5;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.z4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2870z4 {

    /* renamed from: a */
    private static final byte[] f26411a = {-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};

    /* renamed from: b */
    private static final byte[] f26412b;

    /* renamed from: com.applovin.impl.z4$a */
    public enum a {
        NONE(-1),
        DEFAULT(0),
        V2(1);


        /* renamed from: a */
        private final int f26417a;

        a(int i) {
            this.f26417a = i;
        }

        /* renamed from: b */
        public int m15873b() {
            return this.f26417a;
        }

        /* renamed from: a */
        public static a m15871a(int i) {
            return i == 0 ? DEFAULT : i == 1 ? V2 : DEFAULT;
        }
    }

    static {
        byte[] bArr = new byte[32];
        f26412b = bArr;
        System.arraycopy(new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, 0, bArr, 0, 21);
    }

    /* renamed from: a */
    public static byte[] m15860a(String str, long j, a aVar, C2782l c2782l) {
        String m14692k0 = c2782l.m14692k0();
        if (m14692k0 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (m14692k0.length() >= 86) {
            return TextUtils.isEmpty(str) ? new byte[0] : a.NONE == aVar ? str.getBytes() : a.V2 == aVar ? m15862a(str, j, false, m14692k0, c2782l) : m15861a(str, j, m14692k0, c2782l);
        }
        throw new IllegalArgumentException("SDK key is too short");
    }

    /* renamed from: b */
    public static String m15867b(String str, long j, a aVar, C2782l c2782l) {
        String m14692k0 = c2782l.m14692k0();
        if (m14692k0 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (m14692k0.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str) || a.NONE == aVar) {
            return str;
        }
        byte[] m15862a = a.V2 == aVar ? m15862a(str, j, true, m14692k0, c2782l) : m15861a(str, j, m14692k0, c2782l);
        if (m15862a != null) {
            return new String(m15862a);
        }
        return null;
    }

    /* renamed from: c */
    private static String m15870c(byte[] bArr) {
        return m15855a(Base64.encode(bArr, 2));
    }

    /* renamed from: a */
    private static byte[] m15861a(String str, long j, String str2, C2782l c2782l) {
        char c = ' ';
        try {
            String substring = str2.substring(32);
            byte b = 0;
            String substring2 = str2.substring(0, 32);
            byte[] bytes = str.getBytes(Constants.ENCODING);
            byte[] m15863a = m15863a(substring2, f26411a, c2782l);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(((byte) (j & 255)) ^ m15863a[0]);
            char c2 = '\b';
            byteArrayOutputStream.write(((byte) ((j >> 8) & 255)) ^ m15863a[1]);
            char c3 = 16;
            byteArrayOutputStream.write(((byte) ((j >> 16) & 255)) ^ m15863a[2]);
            byteArrayOutputStream.write(((byte) ((j >> 24) & 255)) ^ m15863a[3]);
            byteArrayOutputStream.write(((byte) ((j >> 32) & 255)) ^ m15863a[4]);
            byteArrayOutputStream.write(((byte) ((j >> 40) & 255)) ^ m15863a[5]);
            byteArrayOutputStream.write(((byte) ((j >> 48) & 255)) ^ m15863a[6]);
            byteArrayOutputStream.write(((byte) ((j >> 56) & 255)) ^ m15863a[7]);
            int i = 0;
            while (i < bytes.length) {
                char c4 = c2;
                char c5 = c3;
                long j2 = j + i;
                long j3 = (j2 ^ (j2 >> 33)) * (-4417276706812531889L);
                long j4 = (j3 ^ (j3 >> 29)) * (-8796714831421723037L);
                long j5 = j4 ^ (j4 >> c);
                char c6 = c;
                byteArrayOutputStream.write((byte) (((i >= bytes.length ? b : bytes[i]) ^ m15863a[i % m15863a.length]) ^ (j5 & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 1 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> c4) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 2 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> c5) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 3 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> 24) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 4 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> c6) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 5 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> 40) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 6 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> 48) & 255)));
                byteArrayOutputStream.write((byte) ((m15863a[r5 % m15863a.length] ^ (i + 7 >= bytes.length ? (byte) 0 : bytes[r5])) ^ ((j5 >> 56) & 255)));
                i += 8;
                c2 = c4;
                c3 = c5;
                c = c6;
                b = 0;
            }
            String m15870c = m15870c(byteArrayOutputStream.toByteArray());
            return ("1:" + m15856a(f26411a, c2782l) + ":" + substring + ":" + m15870c).getBytes(Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            m15859a(str, "encode", e, c2782l);
            return null;
        }
    }

    /* renamed from: b */
    public static String m15868b(byte[] bArr, C2782l c2782l) {
        String m14692k0 = c2782l.m14692k0();
        if (m14692k0 != null) {
            if (m14692k0.length() < 86) {
                throw new IllegalArgumentException("SDK key is too short");
            }
            if (bArr == null) {
                return null;
            }
            if (bArr.length == 0) {
                return "";
            }
            a m15866b = m15866b(bArr);
            if (a.NONE == m15866b) {
                return new String(bArr);
            }
            if (m15866b == a.V2) {
                return m15857a(bArr, m14692k0, c2782l);
            }
            return m15854a(new String(bArr), m14692k0, c2782l);
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    /* renamed from: b */
    public static a m15866b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            char c = (char) bArr[0];
            if (c == '2') {
                return a.V2;
            }
            if (c == '{') {
                return a.NONE;
            }
            return a.DEFAULT;
        }
        return a.NONE;
    }

    /* renamed from: b */
    private static int m15865b(byte[] bArr, String str, C2782l c2782l) {
        int m15852a;
        int i;
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str) || (m15852a = m15852a(bArr, (byte) 58)) < 0) {
            return 0;
        }
        byte[] bytes = m15856a(f26412b, c2782l).getBytes();
        int i2 = m15852a + 1;
        int length = bytes.length + i2;
        if (bArr.length <= length || bArr[length] != 58 || bArr.length <= (i = length + 55) || bArr[i] != 58 || !Arrays.equals(Arrays.copyOfRange(bArr, i2, bytes.length + i2), bytes)) {
            return 0;
        }
        int i3 = length + 56;
        if (length + 64 > bArr.length) {
            return 0;
        }
        return i3;
    }

    /* renamed from: b */
    private static byte[] m15869b(String str) {
        return Base64.decode(m15853a(str), 0);
    }

    /* renamed from: a */
    private static byte[] m15862a(String str, long j, boolean z, String str2, C2782l c2782l) {
        ByteBuffer allocate;
        try {
            byte[] bytes = str.getBytes(Constants.ENCODING);
            int length = bytes.length;
            String substring = str2.substring(32);
            String substring2 = str2.substring(0, 32);
            byte[] bArr = f26412b;
            byte[] m15863a = m15863a(substring2, bArr, c2782l);
            long m15209c = AbstractC2817t7.m15209c(m15863a) ^ j;
            byte[] bytes2 = ("2:" + m15856a(bArr, c2782l) + ":" + substring + ":").getBytes();
            ByteBuffer allocate2 = ByteBuffer.allocate(16);
            allocate2.order(ByteOrder.LITTLE_ENDIAN);
            allocate2.putLong((long) length);
            allocate2.putLong(m15209c);
            allocate2.flip();
            byte[] m15864a = m15864a(AbstractC2817t7.m15192a(bytes), j, m15863a);
            if (z) {
                byte[] bytes3 = m15870c(allocate2.array()).getBytes();
                byte[] bytes4 = m15870c(m15864a).getBytes();
                allocate = ByteBuffer.allocate(bytes2.length + bytes3.length + bytes4.length);
                allocate.put(bytes2);
                allocate.put(bytes3);
                allocate.put(bytes4);
            } else {
                allocate = ByteBuffer.allocate(bytes2.length + allocate2.remaining() + m15864a.length);
                allocate.put(bytes2);
                allocate.put(allocate2);
                allocate.put(m15864a);
            }
            allocate.flip();
            return allocate.array();
        } catch (UnsupportedEncodingException e) {
            m15859a(str, "encode2", e, c2782l);
            throw new RuntimeException("UTF-8 encoding not found", e);
        } catch (IOException e2) {
            m15859a(str, "encode2", e2, c2782l);
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m15864a(byte[] bArr, long j, byte[] bArr2) {
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        long j2 = j;
        for (int i = 0; i < bArr.length; i++) {
            if (i % 8 == 0) {
                long j3 = i + j;
                long j4 = (j3 ^ (j3 >>> 33)) * (-4417276706812531889L);
                long j5 = (j4 ^ (j4 >>> 29)) * (-8796714831421723037L);
                j2 = j5 ^ (j5 >>> 32);
            }
            byte b = copyOf[i];
            copyOf[i] = (byte) (b ^ (((j2 >> (r4 * 8)) & 255) ^ bArr2[i % bArr2.length]));
        }
        return copyOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static String m15854a(String str, String str2, C2782l c2782l) {
        String[] split = str.split(":");
        try {
            try {
                try {
                    if ("1".equals(split[0])) {
                        if (split.length != 4) {
                            m15858a(str, "v1", "Invalid response format", c2782l);
                            return null;
                        }
                        String str3 = split[1];
                        char c = 2;
                        String str4 = split[2];
                        char c2 = 3;
                        byte[] m15869b = m15869b(split[3]);
                        if (!str2.endsWith(str4)) {
                            m15858a(str, "v1", "Invalid SDK key", c2782l);
                            return null;
                        }
                        byte[] bArr = f26411a;
                        if (m15856a(bArr, c2782l).equals(str3)) {
                            byte[] m15863a = m15863a(str2.substring(0, 32), bArr, c2782l);
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m15869b);
                            Object[] objArr = false;
                            char c3 = '(';
                            char c4 = 7;
                            long read = (((byteArrayInputStream.read() ^ m15863a[1]) & 255) << 8) | ((byteArrayInputStream.read() ^ m15863a[0]) & 255) | (((byteArrayInputStream.read() ^ m15863a[2]) & 255) << 16) | (((byteArrayInputStream.read() ^ m15863a[3]) & 255) << 24) | (((byteArrayInputStream.read() ^ m15863a[4]) & 255) << 32) | (((byteArrayInputStream.read() ^ m15863a[5]) & 255) << 40) | (((byteArrayInputStream.read() ^ m15863a[6]) & 255) << 48) | (((byteArrayInputStream.read() ^ m15863a[7]) & 255) << 56);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[8];
                            int read2 = byteArrayInputStream.read(bArr2);
                            int i = 0;
                            while (read2 >= 0) {
                                char c5 = c;
                                Object[] objArr2 = objArr;
                                long j = i + read;
                                long j2 = (j ^ (j >> 33)) * (-4417276706812531889L);
                                long j3 = (j2 ^ (j2 >> 29)) * (-8796714831421723037L);
                                long j4 = j3 ^ (j3 >> 32);
                                char c6 = c4;
                                byteArrayOutputStream.write((byte) ((bArr2[objArr2 == true ? 1 : 0] ^ m15863a[i % m15863a.length]) ^ (j4 & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[1] ^ m15863a[(i + 1) % m15863a.length]) ^ ((j4 >> 8) & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[c5] ^ m15863a[(i + 2) % m15863a.length]) ^ ((j4 >> 16) & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[r27] ^ m15863a[(i + 3) % m15863a.length]) ^ ((j4 >> 24) & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[4] ^ m15863a[(i + 4) % m15863a.length]) ^ ((j4 >> 32) & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[5] ^ m15863a[(i + 5) % m15863a.length]) ^ ((j4 >> r29) & 255)));
                                byteArrayOutputStream.write((byte) ((bArr2[6] ^ m15863a[(i + 6) % m15863a.length]) ^ ((j4 >> 48) & 255)));
                                byteArrayOutputStream.write((byte) (((j4 >> 56) & 255) ^ (bArr2[c6] ^ m15863a[(i + 7) % m15863a.length])));
                                int read3 = byteArrayInputStream.read(bArr2);
                                i += 8;
                                c = c5;
                                objArr = objArr2 == true ? 1 : 0;
                                c2 = c2;
                                c3 = c3;
                                read2 = read3;
                                c4 = c6;
                            }
                            return AppLovinNetworkBridge.stringInit(byteArrayOutputStream.toByteArray(), Constants.ENCODING).trim();
                        }
                        m15858a(str, "v1", "Invalid salt signature", c2782l);
                        return null;
                    }
                    m15858a(str, "v1", "Invalid encoding version", c2782l);
                    return null;
                } catch (IOException e) {
                    e = e;
                    C2803p.m15041b("AppLovinSdk", "Failed to read bytes", e);
                    m15859a(str, "decode", e, c2782l);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (UnsupportedEncodingException e3) {
            m15859a(str, "decode", e3, c2782l);
            throw new RuntimeException("UTF-8 encoding not found", e3);
        }
    }

    /* renamed from: a */
    private static String m15857a(byte[] bArr, String str, C2782l c2782l) {
        try {
            int m15865b = m15865b(bArr, str, c2782l);
            if (m15865b == 0) {
                m15858a(new String(bArr), "v2", "Invalid payload format", c2782l);
                return null;
            }
            byte[] copyOfRange = Arrays.copyOfRange(bArr, m15865b, bArr.length);
            if (copyOfRange.length < 16) {
                m15858a(new String(bArr), "v2", "Payload too small", c2782l);
                return null;
            }
            long m15142a = AbstractC2817t7.m15142a(copyOfRange, 8);
            byte[] m15863a = m15863a(str.substring(0, 32), f26412b, c2782l);
            return AppLovinNetworkBridge.stringInit(AbstractC2817t7.m15221d(m15864a(Arrays.copyOfRange(copyOfRange, 16, copyOfRange.length), m15142a ^ AbstractC2817t7.m15209c(m15863a), m15863a)), Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            m15859a(new String(bArr), "decode2", e, c2782l);
            throw new RuntimeException("UTF-8 encoding not found", e);
        } catch (IOException e2) {
            C2803p.m15041b("AppLovinSdk", "Failed to ungzip decode", e2);
            m15859a(new String(bArr), "decode2", e2, c2782l);
            return null;
        }
    }

    /* renamed from: a */
    private static int m15852a(byte[] bArr, byte b) {
        if (bArr != null && bArr.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                if (bArr[i] == b) {
                    return i;
                }
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static void m15858a(String str, String str2, String str3, C2782l c2782l) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", str3);
        if (((Boolean) c2782l.m14652a(C2548c5.f23580T5)).booleanValue()) {
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str, hashMap);
        }
        c2782l.m14617E().m12564a(C2595h2.f24328o1, str2, hashMap);
    }

    /* renamed from: a */
    private static void m15859a(String str, String str2, Throwable th, C2782l c2782l) {
        HashMap hashMap = new HashMap(1);
        if (((Boolean) c2782l.m14652a(C2548c5.f23580T5)).booleanValue()) {
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str, hashMap);
        }
        c2782l.m14617E().m14053a("AppLovinSdk", str2, th, hashMap);
    }

    /* renamed from: a */
    private static byte[] m15863a(String str, byte[] bArr, C2782l c2782l) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
            messageDigest.update(bArr);
            messageDigest.update(str.getBytes(Constants.ENCODING));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            c2782l.m14617E().m14049a("AppLovinSdk", "SHA256", e);
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }

    /* renamed from: a */
    private static String m15856a(byte[] bArr, C2782l c2782l) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bArr);
            return StringUtils.toHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            c2782l.m14617E().m14049a("AppLovinSdk", "SHA1", e);
            throw new RuntimeException("SHA-1 algorithm not found", e);
        }
    }

    /* renamed from: a */
    private static String m15853a(String str) {
        return str.replace('-', '+').replace('_', IOUtils.DIR_SEPARATOR_UNIX).replace('*', C3597R5.f29677U);
    }

    /* renamed from: a */
    private static String m15855a(byte[] bArr) {
        return AppLovinNetworkBridge.stringInit(bArr, Constants.ENCODING).replace('+', '-').replace(IOUtils.DIR_SEPARATOR_UNIX, '_').replace(C3597R5.f29677U, '*');
    }
}
