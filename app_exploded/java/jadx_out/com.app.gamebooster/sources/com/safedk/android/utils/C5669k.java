package com.safedk.android.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.safedk.android.utils.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5669k {

    /* renamed from: a */
    private static final String f41212a = "StringUtils";

    /* renamed from: a */
    public static boolean m26911a(String str, String str2) {
        return str.contains(str2) && str.indexOf(str2) != str.lastIndexOf(str2);
    }

    /* renamed from: b */
    public static int m26912b(String str, String str2) {
        if (!str.contains(str2)) {
            return -1;
        }
        int indexOf = str.indexOf(str2);
        String substring = str.substring(indexOf + 1);
        if (substring.contains(str2)) {
            return indexOf + substring.indexOf(str2) + 1;
        }
        return -1;
    }

    /* renamed from: c */
    public static boolean m26919c(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        Logger.printFullVerboseLog(f41212a, "stringSimilarity: s1 is: ", str);
        Logger.printFullVerboseLog(f41212a, "stringSimilarity: s2 is: ", str2);
        if (str.length() != str2.length()) {
            Logger.m26788d(f41212a, "stringSimilarity: they don't have the same length s1=", Integer.valueOf(str.length()), " s2=", Integer.valueOf(str2.length()));
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != str2.charAt(i)) {
                Logger.m26788d(f41212a, "stringSimilarity: they are not equal at char number i: s1[i]=", Character.valueOf(str.charAt(i)), " s2[i]=", Character.valueOf(str2.charAt(i)));
                return false;
            }
        }
        Logger.m26788d(f41212a, "stringSimilarity: they are equal!");
        return true;
    }

    /* renamed from: a */
    public static String m26904a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return str.replace("\\\\x21", "!").replace("\\\\x22", "\"").replace("\\\\x23", "#").replace("\\\\x24", "$").replace("\\\\x25", "%").replace("\\\\x26", C5126m4.j.f36035c).replace("\\\\x27", "'").replace("\\\\x28", "(").replace("\\\\x29", ")").replace("\\\\x2a", "*").replace("\\\\x2b", "+").replace("\\\\x2c", ",").replace("\\\\x2d", "-").replace("\\\\x2e", ".").replace("\\\\x2f", "/").replace("\\\\x3a", ":").replace("\\\\x3b", ";").replace("\\\\x3c", "<").replace("\\\\x3d", "=").replace("\\\\x3e", ">").replace("\\\\x3f", "?").replace("\\\\x40", "@").replace("\\\\x5b", C5126m4.j.f36037d).replace("\\\\x5d", C5126m4.j.f36039e).replace("\\x21", "!").replace("\\x22", "\"").replace("\\x23", "#").replace("\\x24", "$").replace("\\x25", "%").replace("\\x26", C5126m4.j.f36035c).replace("\\x27", "'").replace("\\x28", "(").replace("\\x29", ")").replace("\\x2a", "*").replace("\\x2b", "+").replace("\\x2c", ",").replace("\\x2f", "/").replace("\\x3a", ":").replace("\\x3b", ";").replace("\\x3c", "<").replace("\\x3d", "=").replace("\\x3e", ">").replace("\\x3f", "?").replace("\\x40", "@").replace("\\x5b", C5126m4.j.f36037d).replace("\\x5d", C5126m4.j.f36039e).replace("&amp;", C5126m4.j.f36035c);
        } catch (Throwable th) {
            Logger.m26790e(f41212a, "exception in unescapeUnicodeHex. input param is ", str, "' , error : ", th.getMessage());
            return str;
        }
    }

    /* renamed from: b */
    public static String m26913b(String str) {
        try {
            return new URI(m26918c(str)).getHost();
        } catch (URISyntaxException e) {
            Logger.m26790e(f41212a, "getURLDomain - exception occurred: ", e);
            return null;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m26910a(String str, boolean z) {
        try {
            if (str.contains("?")) {
                return m26916b(str.substring(str.indexOf("?") + 1), z);
            }
            return null;
        } catch (Throwable th) {
            Logger.m26790e(f41212a, "Exception in splitQuery, url = ", str, th);
            return null;
        }
    }

    /* renamed from: d */
    public static String m26921d(String str, String str2) {
        Map<String, String> m26910a;
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && (m26910a = m26910a(str, true)) != null && m26910a.containsKey(str2)) {
                return m26910a.get(str2);
            }
        } catch (Throwable th) {
            Logger.m26790e(f41212a, "Exception in getting query param decoded : ", th.getMessage(), th);
        }
        return null;
    }

    /* renamed from: e */
    public static String m26923e(String str, String str2) {
        Map<String, String> m26910a;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (m26910a = m26910a(str, true)) == null || !m26910a.containsKey(str2)) {
            return null;
        }
        Logger.m26788d(f41212a, "param ", str2, " value is ", m26910a.get(str2));
        return m26910a.get(str2);
    }

    /* renamed from: b */
    public static Map<String, String> m26916b(String str, boolean z) {
        String[] strArr;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str.contains(C5126m4.j.f36035c)) {
            strArr = str.split(C5126m4.j.f36035c);
        } else {
            strArr = new String[]{str};
        }
        try {
            for (String str3 : strArr) {
                int indexOf = str3.indexOf("=");
                if (indexOf != -1) {
                    String substring = str3.substring(0, indexOf);
                    if (z) {
                        substring = URLDecoder.decode(substring, Constants.ENCODING);
                    }
                    int i = indexOf + 1;
                    if (i < str3.length()) {
                        str2 = str3.substring(i);
                        if (z) {
                            str2 = URLDecoder.decode(str2, Constants.ENCODING);
                        }
                    } else {
                        str2 = null;
                    }
                    linkedHashMap.put(substring, str2);
                }
            }
            return linkedHashMap;
        } catch (UnsupportedEncodingException e) {
            Logger.m26790e(f41212a, "Exception in splitQuery, queryParams = ", str, e);
            return null;
        } catch (Throwable th) {
            Logger.m26790e(f41212a, "Exception in splitQuery: ", th);
            return null;
        }
    }

    /* renamed from: f */
    public static String m26925f(String str, String str2) {
        if (!str.contains("?")) {
            return str;
        }
        return str.replaceFirst("(?<=[?&])" + str2 + "=.*?(&|$)", "").replaceFirst("[?&]$", "");
    }

    /* renamed from: c */
    public static String m26918c(String str) {
        if (str != null && str.contains("?")) {
            return str.substring(0, str.indexOf("?"));
        }
        return str;
    }

    /* renamed from: a */
    public static String m26908a(String str, String[] strArr) {
        if (strArr == null) {
            return str;
        }
        int length = strArr.length;
        String str2 = str;
        int i = 0;
        while (i < length) {
            String str3 = strArr[i];
            String m26925f = m26925f(str2, str3);
            if (!m26925f.equals(str2)) {
                Logger.m26788d(f41212a, "remove query param from Url removed query param '", str3, "', url = ", str);
            }
            i++;
            str2 = m26925f;
        }
        return str2;
    }

    /* renamed from: d */
    public static String m26920d(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1, str.length());
    }

    /* renamed from: e */
    public static String m26922e(String str) {
        int lastIndexOf;
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf2 = str.lastIndexOf(35);
            if (lastIndexOf2 > 0) {
                str = str.substring(0, lastIndexOf2);
            }
            int lastIndexOf3 = str.lastIndexOf(63);
            if (lastIndexOf3 > 0) {
                str = str.substring(0, lastIndexOf3);
            }
            int lastIndexOf4 = str.lastIndexOf(47);
            if (lastIndexOf4 >= 0) {
                str = str.substring(lastIndexOf4 + 1);
            }
            if (!str.isEmpty() && (lastIndexOf = str.lastIndexOf(46)) >= 0) {
                return str.substring(lastIndexOf + 1);
            }
            return "";
        }
        return "";
    }

    /* renamed from: f */
    public static String m26924f(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            i++;
            if (charAt == '\\' && i < str.length()) {
                char charAt2 = str.charAt(i);
                i++;
                if (charAt2 == '\\' || charAt2 == '/' || charAt2 == '\"' || charAt2 == '\'') {
                    sb.append(charAt2);
                } else if (charAt2 == 'n') {
                    sb.append('\n');
                } else if (charAt2 == 'r') {
                    sb.append('\r');
                } else if (charAt2 == 't') {
                    sb.append('\t');
                } else if (charAt2 == 'b') {
                    sb.append('\b');
                } else if (charAt2 == 'f') {
                    sb.append('\f');
                } else if (charAt2 == 'u') {
                    StringBuilder sb2 = new StringBuilder();
                    int i2 = i + 4;
                    if (i2 > str.length()) {
                        throw new RuntimeException("Not enough unicode digits! ");
                    }
                    for (char c : str.substring(i, i2).toCharArray()) {
                        if (!Character.isLetterOrDigit(c)) {
                            throw new RuntimeException("Bad character in unicode escape.");
                        }
                        sb2.append(Character.toLowerCase(c));
                    }
                    sb.append((char) Integer.parseInt(sb2.toString(), 16));
                    i = i2;
                } else {
                    throw new RuntimeException("Illegal escape sequence: \\" + charAt2);
                }
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    /* renamed from: g */
    public static String m26926g(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            System.currentTimeMillis();
            String replace = m26929j(m26928i(str)).replace("&amp;", C5126m4.j.f36035c).replace("\\/", "/");
            while (replace.contains("&amp;")) {
                replace = replace.replace("&amp;", C5126m4.j.f36035c);
            }
            while (replace.contains("&apos;")) {
                replace = replace.replace("&apos;", "'");
            }
            while (replace.contains("&#39;")) {
                replace = replace.replace("&#39;", "'");
            }
            while (replace.contains("&nbsp;")) {
                replace = replace.replace("&nbsp;", " ");
            }
            if (replace.contains("[CDATA[") && replace.contains("&lt;") && replace.contains("&gt;") && replace.contains("&quot;")) {
                int indexOf = replace.indexOf(C5614g.f40092e);
                int lastIndexOf = replace.lastIndexOf("&quot;");
                if (lastIndexOf != -1 && lastIndexOf > indexOf && !replace.substring(lastIndexOf).contains("[CDATA[")) {
                    replace = replace.substring(0, lastIndexOf);
                }
            }
            return m26927h(replace);
        } catch (Throwable th) {
            Logger.m26790e(f41212a, "exception in selective decode. input param is ", str, "' , error : ", th.getMessage());
            return str;
        }
    }

    /* renamed from: h */
    public static String m26927h(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("[\\u00A0\\u1680\\u180E\\u2000-\\u200A\\u202F\\u205F\\u3000\\uFEFF]", " ").replaceAll(" +", " ");
    }

    /* renamed from: i */
    public static String m26928i(String str) {
        Matcher matcher = C5665g.m26873a("\\\\+u([0-9a-f]{4})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, String.valueOf((char) Integer.parseInt(matcher.group(1), 16)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public static String m26929j(String str) {
        Matcher matcher = C5665g.m26873a("\\\\+x([0-9a-f]{2})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, String.valueOf((char) Integer.parseInt(matcher.group(1), 16)));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: k */
    public static boolean m26930k(String str) {
        String lowerCase = str.toLowerCase();
        return (lowerCase.contains("<html") && lowerCase.contains("</html>")) || (lowerCase.contains("<div") && lowerCase.contains("</div>")) || ((lowerCase.contains("<script") && lowerCase.contains("</script>")) || (lowerCase.contains("<span") && lowerCase.contains("</span>")));
    }

    /* renamed from: a */
    public static String m26905a(String str, int i) {
        int indexOf = str.indexOf("<div", i);
        int indexOf2 = str.indexOf("</div", i);
        int i2 = 0;
        int i3 = indexOf;
        int i4 = i;
        while (i4 < str.length()) {
            if (i3 < indexOf2) {
                i2++;
                i4 = i3 + 1;
                i3 = str.indexOf("<div", i4);
            } else {
                i2--;
                i4 = indexOf2 + 1;
                if (i2 == 0) {
                    return str.substring(i, indexOf2);
                }
                indexOf2 = str.indexOf("</div", i4);
            }
        }
        return null;
    }

    /* renamed from: l */
    public static String m26931l(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return str.replace("&nbsp;", " ").replace("&quot;", "\"").replace("&apos;", "'").replace("&#39;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", C5126m4.j.f36035c).replaceAll("<\\s*?br\\s*?/\\s*?>", IOUtils.LINE_SEPARATOR_UNIX).replaceAll("<\\s*?span\\s+?style\\s*?=\\s*?\"white-space:pre\"\\s*?>&#9;<\\s*?/\\s*?span\\s*?>", "\t");
    }

    /* renamed from: m */
    public static String m26932m(String str) {
        return m26914b(str, 0);
    }

    /* renamed from: b */
    public static String m26914b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return new String(Base64.decode(str, i));
        } catch (IllegalArgumentException e) {
            Logger.m26788d(f41212a, "base64Decoder - failed to Base64 decode buffer (decoded): ", e.getMessage());
            return str;
        }
    }

    /* renamed from: n */
    public static boolean m26933n(String str) {
        if (str.contains("{") && str.contains("}") && str.contains(":") && str.contains("\"")) {
            return C5672n.m27015n(str);
        }
        return false;
    }

    /* renamed from: o */
    public static String m26934o(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable th) {
            Logger.m26788d(f41212a, "Exception in get Sha1 : ", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: p */
    public static String m26935p(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(HashingHelper.SHA_256).digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable th) {
            Logger.m26788d(f41212a, "SHA-256 algorithm not found!", th);
            return null;
        }
    }

    /* renamed from: a */
    public static HashSet<String> m26909a(HashSet<String> hashSet, String str) {
        HashSet<String> hashSet2 = new HashSet<>();
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!next.startsWith(str)) {
                hashSet2.add(next);
            }
        }
        return hashSet2;
    }

    /* renamed from: b */
    public static HashSet<String> m26915b(HashSet<String> hashSet, String str) {
        HashSet<String> hashSet2 = new HashSet<>();
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.startsWith(str)) {
                hashSet2.add(next);
            }
        }
        return hashSet2;
    }

    /* renamed from: c */
    public static int m26917c(String str, int i) {
        int i2 = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '{') {
                i2++;
            } else if (str.charAt(i) == '}' && i2 - 1 == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: a */
    public static String m26906a(String str, String str2, String str3) {
        return m26907a(str, str2, str3, false, false);
    }

    /* renamed from: a */
    public static String m26907a(String str, String str2, String str3, boolean z, boolean z2) {
        int length;
        try {
            int indexOf = str.indexOf(str2);
            if (indexOf == -1) {
                return null;
            }
            if (!z) {
                length = str2.length() + indexOf;
            } else {
                length = indexOf;
            }
            if (str3.equals("")) {
                return str.substring(length);
            }
            int indexOf2 = str.indexOf(str3, indexOf + str2.length());
            if (indexOf2 == -1) {
                return str.substring(length);
            }
            if (z2) {
                indexOf2 += str3.length();
            }
            return str.substring(length, indexOf2);
        } catch (Throwable th) {
            Logger.m26788d(f41212a, "Caught exception in safedkCreateSubstringWithPrefix: ", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: q */
    public static String m26936q(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(HashingHelper.MD5).digest(str.getBytes(Constants.ENCODING));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("MD5 hashing failed", e);
        }
    }

    /* renamed from: r */
    public static String m26937r(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("\\\\/", "/").replaceAll("\\\\\\\\", "\\\\").replaceAll("\\\\\"", "\"").replaceAll("\\\\'", "'").replaceAll("\\\\n", IOUtils.LINE_SEPARATOR_UNIX).replaceAll("\\\\r", "\r").replaceAll("\\\\t", "\t");
    }
}
