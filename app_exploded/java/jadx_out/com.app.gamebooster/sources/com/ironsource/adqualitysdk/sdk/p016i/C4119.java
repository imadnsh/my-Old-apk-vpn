package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ҭ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4119 {

    /* renamed from: ﺙ */
    public static final String f31861;

    /* renamed from: ﻏ */
    public static final byte[] f31862;

    /* renamed from: ﻐ */
    public static final String f31863;

    /* renamed from: ﻛ */
    public static final String f31864;

    /* renamed from: ｋ */
    public final SecretKeySpec f31865;

    /* renamed from: ﾇ */
    public Cipher f31866;

    /* renamed from: ﾒ */
    public Cipher f31867;

    static {
        StringFog.decrypt("3Dw6vVGtLN/WK3WYR4cP7JUHBpJHkRbP0zsmsGO2Nt8=\n", "tU5V0wLCWa0=\n");
        f31864 = StringFog.decrypt("+NhLdIo=\n", "rYwNWbIeOlM=\n");
        StringFog.decrypt("wqGw9+Oni4raorTu7sH279CqoeHvoO6a0KDY4uk=\n", "kuP1oKrzw9k=\n");
        f31863 = StringFog.decrypt("hj6n/2zrJ4mXMLeDGvkFwqMSmrc=\n", "x3v00C+pZKY=\n");
        f31861 = StringFog.decrypt("yVje0YJrpjbGVp2dmGilMsRQnYqFbaV163LgsJNivCjJVseQgyn4Jw==\n", "qjez//EEyVs=\n");
        f31862 = new byte[]{16, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
    }

    public C4119(byte[] bArr, String str, String str2, String str3) {
        byte[] digest;
        try {
            digest = SecretKeyFactory.getInstance(StringFog.decrypt("Qgxrlv62uztaD2+P89DGXlAHeoDysd4rUA0Dg/Q=\n", "Ek4uwbfi82g=\n")).generateSecret(new PBEKeySpec((str + str2 + str3).toCharArray(), bArr, 1024, 256)).getEncoded();
        } catch (GeneralSecurityException unused) {
            String decrypt = StringFog.decrypt("flf86BUTwidmXdvYIUDgA0F9yw==\n", "NRK5vlQzg2I=\n");
            String decrypt2 = StringFog.decrypt("pd0CHryWNi7VzgNctJo5OJjfDAi0ljYy1csICrSXP3nV+x8FtJo9d5HGCxq4hj85gY8MDK2GNTaW\nx0M=\n", "9a9tfN30Wlc=\n");
            String str4 = AbstractC3994.f31366;
            AbstractC4050.m20619(decrypt, decrypt2);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(StringFog.decrypt("HoWB\n", "U8G0It1gckk=\n"));
                char[] charArray = (str + str2 + str3).toCharArray();
                for (char c : charArray) {
                    messageDigest.update((byte) c);
                }
                digest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(StringFog.decrypt("RXKWeupzB9FpcpZy9HUNnGlylA==\n", "DBzgG4YaY/E=\n"), e);
            }
        }
        this.f31865 = new SecretKeySpec(digest, StringFog.decrypt("OqNH\n", "e+YUY3APVbw=\n"));
        m20656();
    }

    /* renamed from: ﾇ */
    public final synchronized String m20654(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                try {
                    String str2 = new String(this.f31866.doFinal(AbstractC4116.m20653(str)), f31864);
                    String str3 = f31861;
                    if (str2.indexOf(str3) == 0) {
                        return str2.substring(str3.length(), str2.length());
                    }
                    throw new C4120(StringFog.decrypt("lPP61GxgIcmz4rvWZmdvw/y+8t5/c23OuLb/0X1zIciutvDVcDs7\n", "3JabsAkSAac=\n") + str);
                } catch (BadPaddingException e) {
                    m20656();
                    StringBuilder sb = new StringBuilder();
                    sb.append(e.getMessage());
                    throw new C4120(AbstractC4070.m20645("yA==\n", "8lilAS7wnPs=\n", sb, str));
                }
            } catch (IllegalBlockSizeException e2) {
                m20656();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(e2.getMessage());
                throw new C4120(AbstractC4070.m20645("+A==\n", "wh0+yi7Jsi0=\n", sb2, str));
            }
        } catch (C4113 e3) {
            m20656();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e3.getMessage());
            throw new C4120(AbstractC4070.m20645("GA==\n", "ImXNY5HTsEk=\n", sb3, str));
        } catch (UnsupportedEncodingException e4) {
            throw new RuntimeException(StringFog.decrypt("KApaRvB2Qy0EClpO7nBJYAQKWA==\n", "YWQsJ5wfJw0=\n"), e4);
        }
    }

    /* renamed from: ﾒ */
    public final void m20656() {
        try {
            String str = f31863;
            Cipher cipher = Cipher.getInstance(str);
            this.f31867 = cipher;
            SecretKeySpec secretKeySpec = this.f31865;
            byte[] bArr = f31862;
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
            Cipher cipher2 = Cipher.getInstance(str);
            this.f31866 = cipher2;
            cipher2.init(2, this.f31865, new IvParameterSpec(bArr));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(StringFog.decrypt("jJJWBi1raDCgklYOM21ifaCSVEdz\n", "xfwgZ0ECDBA=\n"), e);
        }
    }

    /* renamed from: ﾒ */
    public final synchronized String m20655(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return AbstractC4116.m20652(this.f31867.doFinal((f31861 + str).getBytes(f31864)));
        } catch (UnsupportedEncodingException e) {
            m20656();
            throw new RuntimeException(StringFog.decrypt("mVwD/f9EbdS1XAP14UJnmbVcAQ==\n", "0DJ1nJMtCfQ=\n"), e);
        } catch (GeneralSecurityException e2) {
            m20656();
            throw new RuntimeException(StringFog.decrypt("oh99pAYoFAqOH32sGC4eR44ffw==\n", "63ELxWpBcCo=\n"), e2);
        }
    }
}
