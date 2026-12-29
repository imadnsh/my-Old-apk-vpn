package p000;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: ys */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8532ys implements E00 {

    /* renamed from: c */
    public static final String f61453c;

    /* renamed from: d */
    public static final Set f61454d;

    /* renamed from: e */
    public static final C8532ys f61455e;

    /* renamed from: f */
    public static final C8532ys f61456f;

    /* renamed from: a */
    public final String f61457a;

    /* renamed from: b */
    public final String f61458b;

    static {
        String m10764A = AbstractC10369bv2.m10764A("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f61453c = m10764A;
        String m10764A2 = AbstractC10369bv2.m10764A("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String m10764A3 = AbstractC10369bv2.m10764A("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f61454d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new L00("proto"), new L00("json"))));
        f61455e = new C8532ys(m10764A, null);
        f61456f = new C8532ys(m10764A2, m10764A3);
    }

    public C8532ys(String str, String str2) {
        this.f61457a = str;
        this.f61458b = str2;
    }

    /* renamed from: a */
    public static C8532ys m36221a(byte[] bArr) {
        String str = new String(bArr, Charset.forName(Constants.ENCODING));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C8532ys(str2, str3);
    }
}
