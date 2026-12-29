package p000;

import android.util.Base64;
import com.adjust.sdk.Constants;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;

/* renamed from: qs2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC12809qs2 {
    /* renamed from: a */
    public static int m33707a(HttpURLConnection httpURLConnection) {
        try {
            int i = 0;
            for (Map.Entry<String, List<String>> entry : httpURLConnection.getRequestProperties().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    i = AbstractC0804Lz.m4608y(entry.getKey().length() + 2, it.next().length(), 2, i);
                }
            }
            return i + 2;
        } catch (Exception e) {
            EDebug.m27041l(e, "GetRequestHeadersSize");
            return -1;
        }
    }

    /* renamed from: b */
    public static String m33708b(ByteArrayOutputStream byteArrayOutputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
            gZIPOutputStream.write(byteArrayOutputStream.toByteArray());
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream2.close();
            return Base64.encodeToString(byteArray, 2);
        } catch (Exception e) {
            String str = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "compress");
            return str;
        }
    }

    /* renamed from: c */
    public static String m33709c(String str) {
        if (str == null) {
            return "";
        }
        try {
            if (str.isEmpty()) {
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(Constants.ENCODING));
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return Base64.encodeToString(byteArray, 2);
        } catch (Exception e) {
            String str2 = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "compress");
            return str2;
        }
    }

    /* renamed from: d */
    public static int m33710d(HttpURLConnection httpURLConnection) {
        try {
            int i = 0;
            for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                if (entry.getKey() != null) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        i = AbstractC0804Lz.m4608y(entry.getKey().length() + 2, it.next().length(), 2, i);
                    }
                }
            }
            return i + 2;
        } catch (Exception e) {
            EDebug.m27041l(e, "GetResponseHeadersSize");
            return -1;
        }
    }

    /* renamed from: e */
    public static String m33711e(String str) {
        if (str == null) {
            return "";
        }
        try {
            if (str.isEmpty()) {
                return "";
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 32);
            StringBuilder sb = new StringBuilder();
            byte[] bArr = new byte[32];
            while (true) {
                int read = gZIPInputStream.read(bArr);
                if (read == -1) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return sb.toString();
                }
                sb.append(new String(bArr, 0, read));
            }
        } catch (Exception e) {
            String str2 = "|ERROR=" + e.getMessage();
            EDebug.m27041l(e, "decompress");
            return str2;
        }
    }

    /* renamed from: f */
    public static boolean m33712f(String str, byte[] bArr) {
        if (bArr.length == str.length()) {
            Iterable c8754Bx0 = new C8754Bx0(0, bArr.length - 1, 1);
            if (!(c8754Bx0 instanceof Collection) || !((Collection) c8754Bx0).isEmpty()) {
                C8700Ax0 it = c8754Bx0.iterator();
                while (it.f700c) {
                    int nextInt = it.nextInt();
                    if (((byte) str.charAt(nextInt)) != bArr[nextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static String m33713g(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append((char) (b & 65535));
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: h */
    public static void m33714h(InputStream inputStream) {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    /* renamed from: i */
    public static Pair m33715i(InputStream inputStream) {
        inputStream.skip(7L);
        int read = inputStream.read() & 255;
        int read2 = inputStream.read() & 255;
        int read3 = inputStream.read() & 255;
        if (read != 157 || read2 != 1 || read3 != 42) {
            return null;
        }
        return new Pair(Integer.valueOf((inputStream.read() & 255) | ((inputStream.read() & 255) << 8)), Integer.valueOf(((inputStream.read() & 255) << 8) | (inputStream.read() & 255)));
    }

    /* renamed from: j */
    public static Pair m33716j(InputStream inputStream) {
        m33714h(inputStream);
        if ((inputStream.read() & 255) != 47) {
            return null;
        }
        int read = inputStream.read() & 255;
        int read2 = inputStream.read();
        return new Pair(Integer.valueOf((read | ((read2 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((read2 & 192) >> 6)) + 1));
    }
}
