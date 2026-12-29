package com.ironsource;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.ironsource.mediationsdk.logger.IronLog;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ironsource.ca */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4936ca {
    /* renamed from: a */
    public static synchronized String m21300a(String str) {
        String m21301a;
        synchronized (C4936ca.class) {
            m21301a = m21301a(C3292A5.m17585b().m17587c(), str);
        }
        return m21301a;
    }

    /* renamed from: b */
    public static synchronized String m21303b(String str) {
        String m21307d;
        synchronized (C4936ca.class) {
            m21307d = m21307d(C3292A5.m17585b().m17587c(), str);
        }
        return m21307d;
    }

    /* renamed from: c */
    public static synchronized String m21305c(String str) {
        String m21309e;
        synchronized (C4936ca.class) {
            m21309e = m21309e(C3292A5.m17585b().m17587c(), str);
        }
        return m21309e;
    }

    /* renamed from: d */
    public static synchronized String m21307d(String str, String str2) {
        synchronized (C4936ca.class) {
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            try {
                byte[] m21306c = m21306c(str, str2);
                if (m21306c != null) {
                    return C5091ka.m22202a(m21306c);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            return "";
        }
    }

    /* renamed from: e */
    public static synchronized String m21309e(String str, String str2) {
        synchronized (C4936ca.class) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            try {
                return m21302a(str, str2.getBytes("UTF8"));
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
                return "";
            }
        }
    }

    /* renamed from: a */
    public static synchronized String m21301a(String str, String str2) {
        synchronized (C4936ca.class) {
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            try {
                byte[] m22203a = C5091ka.m22203a(str2);
                if (m22203a != null) {
                    return m21302a(str, m22203a);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            return "";
        }
    }

    /* renamed from: b */
    public static synchronized String m21304b(String str, String str2) {
        synchronized (C4936ca.class) {
            byte[] m21306c = m21306c(str, str2);
            if (m21306c == null) {
                return "";
            }
            return new String(m21306c);
        }
    }

    /* renamed from: c */
    public static synchronized byte[] m21306c(String str, String str2) {
        synchronized (C4936ca.class) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            try {
                SecretKeySpec m21308d = m21308d(str);
                byte[] bArr = new byte[16];
                Arrays.fill(bArr, (byte) 0);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                byte[] decode = Base64.decode(str2, 0);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(2, m21308d, ivParameterSpec);
                return cipher.doFinal(decode);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("exception on decryption error: " + e.getMessage());
                return null;
            }
        }
    }

    /* renamed from: d */
    private static SecretKeySpec m21308d(String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[32];
        Arrays.fill(bArr, (byte) 0);
        byte[] bytes = str.getBytes(Constants.ENCODING);
        System.arraycopy(bytes, 0, bArr, 0, bytes.length < 32 ? bytes.length : 32);
        return new SecretKeySpec(bArr, "AES");
    }

    @SuppressLint({"TrulyRandom"})
    /* renamed from: a */
    public static synchronized String m21302a(String str, byte[] bArr) {
        synchronized (C4936ca.class) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (bArr == null) {
                return "";
            }
            try {
                SecretKeySpec m21308d = m21308d(str);
                byte[] bArr2 = new byte[16];
                Arrays.fill(bArr2, (byte) 0);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(1, m21308d, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(bArr), 0).replaceAll(System.getProperty("line.separator"), "");
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
                return "";
            }
        }
    }
}
