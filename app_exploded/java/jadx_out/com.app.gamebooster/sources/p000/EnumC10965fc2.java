package p000;

import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class EnumC10965fc2 {

    /* renamed from: a */
    public static final C10312bc2 f45076a;

    /* renamed from: b */
    public static final C10475cc2 f45077b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC10965fc2[] f45078c;

    static {
        C10312bc2 c10312bc2 = new C10312bc2();
        f45076a = c10312bc2;
        C10475cc2 c10475cc2 = new C10475cc2();
        f45077b = c10475cc2;
        f45078c = new EnumC10965fc2[]{c10312bc2, c10475cc2, new EnumC10965fc2() { // from class: dc2
            /* renamed from: b */
            public static Double m28840b(C12541pC0 c12541pC0, String str) {
                try {
                    Double valueOf = Double.valueOf(str);
                    if (!valueOf.isInfinite()) {
                        if (valueOf.isNaN()) {
                        }
                        return valueOf;
                    }
                    if (!c12541pC0.isLenient()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + c12541pC0.getPreviousPath());
                    }
                    return valueOf;
                } catch (NumberFormatException e) {
                    StringBuilder m4597n = AbstractC0804Lz.m4597n("Cannot parse ", str, "; at path ");
                    m4597n.append(c12541pC0.getPreviousPath());
                    throw new JsonParseException(m4597n.toString(), e);
                }
            }

            @Override // p000.EnumC10965fc2
            /* renamed from: a */
            public final Number mo10675a(C12541pC0 c12541pC0) {
                String nextString = c12541pC0.nextString();
                if (nextString.indexOf(46) >= 0) {
                    return m28840b(c12541pC0, nextString);
                }
                try {
                    return Long.valueOf(Long.parseLong(nextString));
                } catch (NumberFormatException unused) {
                    return m28840b(c12541pC0, nextString);
                }
            }
        }, new EnumC10965fc2() { // from class: ec2
            @Override // p000.EnumC10965fc2
            /* renamed from: a */
            public final Number mo10675a(C12541pC0 c12541pC0) {
                String nextString = c12541pC0.nextString();
                try {
                    return AbstractC1676ZI.m8911K(nextString);
                } catch (NumberFormatException e) {
                    StringBuilder m4597n = AbstractC0804Lz.m4597n("Cannot parse ", nextString, "; at path ");
                    m4597n.append(c12541pC0.getPreviousPath());
                    throw new JsonParseException(m4597n.toString(), e);
                }
            }
        }};
    }

    public static EnumC10965fc2 valueOf(String str) {
        return (EnumC10965fc2) Enum.valueOf(EnumC10965fc2.class, str);
    }

    public static EnumC10965fc2[] values() {
        return (EnumC10965fc2[]) f45078c.clone();
    }

    /* renamed from: a */
    public abstract Number mo10675a(C12541pC0 c12541pC0);
}
