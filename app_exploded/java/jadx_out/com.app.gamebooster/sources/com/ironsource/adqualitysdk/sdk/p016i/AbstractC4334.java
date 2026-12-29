package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4334 {
    /* renamed from: ｋ */
    public static String m20736(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance(StringFog.decrypt("2ZXTM+RRKw==\n", "it2SHtZkHSw=\n")).digest(str.getBytes(StringFog.decrypt("qZB7EbY=\n", "/MQ9PI4strI=\n")));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format(StringFog.decrypt("XmcQVg==\n", "e1ciLmH1Jp0=\n"), Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(StringFog.decrypt("d1fTm7Iht1hKcOaW4WLgEUh+8Nrl\n", "JB+StoAUgXg=\n"), e2);
        }
    }

    /* renamed from: ﾇ */
    public static ArrayList m20737(String str, String str2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        loop0: while (matcher.find()) {
            if (matcher.groupCount() == 0) {
                arrayList.add(matcher.group());
                if (z) {
                    break;
                }
            } else {
                for (int i = 1; i <= matcher.groupCount(); i++) {
                    arrayList.add(matcher.group(i));
                    if (z) {
                        break loop0;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ﾒ */
    public static int m20739(String str, String str2) {
        String[] split = str.replaceAll(StringFog.decrypt("gDs4IScQmA==\n", "22UIDB4+xRQ=\n"), "").split(StringFog.decrypt("yN8=\n", "lPFfAW/40K8=\n"));
        String[] split2 = str2.replaceAll(StringFog.decrypt("REEv8rD76Q==\n", "Hx8f34nVtMk=\n"), "").split(StringFog.decrypt("rME=\n", "8O9dkBUMSts=\n"));
        int i = 0;
        while (i < split.length && i < split2.length && split[i].equals(split2[i])) {
            i++;
        }
        return (i >= split.length || i >= split2.length) ? Integer.signum(split.length - split2.length) : Integer.signum(Integer.valueOf(split[i]).compareTo(Integer.valueOf(split2[i])));
    }

    /* renamed from: ﾇ */
    public static boolean m20738(String str) {
        Handler handler = AbstractC3865n.f30858;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return false;
        }
        try {
            new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0))).close();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ﾒ */
    public static boolean m20742(String str, int i) {
        return !TextUtils.isEmpty(str) && str.length() >= 1 && str.length() <= i;
    }

    /* renamed from: ﾒ */
    public static String m20741(String str, String str2, boolean z) {
        if (z && !TextUtils.isEmpty(str2)) {
            if (!str2.startsWith(StringFog.decrypt("3Q==\n", "gyrnTIX+ELE=\n"))) {
                str2 = MA2.m4662k("3KF7NDYcjzY=\n", "gvonR2pP0hw=\n", str2);
            }
            if (!str2.endsWith(StringFog.decrypt("tg==\n", "kljOPeIpB4g=\n"))) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                str2 = AbstractC4697.m20998("URFjDuXsGA==\n", "Ck0QUraxMkw=\n", sb);
            }
        }
        ArrayList m20737 = m20737(str, str2, true);
        if (m20737.size() > 0) {
            return (String) m20737.get(0);
        }
        return null;
    }

    /* renamed from: ﾒ */
    public static String m20740(String str) {
        if (str != null) {
            Handler handler = AbstractC3865n.f30858;
            if (Looper.myLooper() != Looper.getMainLooper() && m20738(str)) {
                int i = 0;
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = gZIPInputStream.read(bArr, i, 8192 - i);
                        if (read == -1) {
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return new String(bArr, StringFog.decrypt("6HWiNvg=\n", "vSHkG8BZP8k=\n"));
                        }
                        i += read;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
