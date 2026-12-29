package p000;

import com.google.android.gms.ads.AdError;
import java.util.Locale;

/* renamed from: b52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10236b52 {

    /* renamed from: a */
    public final String f21651a;

    /* renamed from: b */
    public final String f21652b;

    /* renamed from: c */
    public final boolean f21653c;

    /* renamed from: d */
    public final int f21654d;

    /* renamed from: e */
    public final String f21655e;

    /* renamed from: f */
    public final int f21656f;

    /* renamed from: g */
    public final int f21657g;

    public C10236b52(int i, String str, String str2, String str3, boolean z, int i2) {
        this.f21651a = str;
        this.f21652b = str2;
        this.f21653c = z;
        this.f21654d = i;
        this.f21655e = str3;
        this.f21656f = i2;
        Locale locale = Locale.US;
        AbstractC10379bz0.m10864p(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        AbstractC10379bz0.m10864p(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f21657g = AbstractC13814x12.m35631y0(upperCase, "INT", false) ? 3 : (AbstractC13814x12.m35631y0(upperCase, "CHAR", false) || AbstractC13814x12.m35631y0(upperCase, "CLOB", false) || AbstractC13814x12.m35631y0(upperCase, "TEXT", false)) ? 2 : AbstractC13814x12.m35631y0(upperCase, "BLOB", false) ? 5 : (AbstractC13814x12.m35631y0(upperCase, "REAL", false) || AbstractC13814x12.m35631y0(upperCase, "FLOA", false) || AbstractC13814x12.m35631y0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C10236b52)) {
                return false;
            }
            C10236b52 c10236b52 = (C10236b52) obj;
            if (this.f21654d != c10236b52.f21654d) {
                return false;
            }
            String str = c10236b52.f21651a;
            int i = c10236b52.f21656f;
            String str2 = c10236b52.f21655e;
            if (!this.f21651a.equals(str) || this.f21653c != c10236b52.f21653c) {
                return false;
            }
            String str3 = this.f21655e;
            int i2 = this.f21656f;
            if (i2 == 1 && i == 2 && str3 != null && !AbstractC12602pe0.m33381t(str3, str2)) {
                return false;
            }
            if (i2 == 2 && i == 1 && str2 != null && !AbstractC12602pe0.m33381t(str2, str3)) {
                return false;
            }
            if (i2 != 0 && i2 == i) {
                if (str3 != null) {
                    if (!AbstractC12602pe0.m33381t(str3, str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            if (this.f21657g != c10236b52.f21657g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f21651a.hashCode() * 31) + this.f21657g) * 31) + (this.f21653c ? 1231 : 1237)) * 31) + this.f21654d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f21651a);
        sb.append("', type='");
        sb.append(this.f21652b);
        sb.append("', affinity='");
        sb.append(this.f21657g);
        sb.append("', notNull=");
        sb.append(this.f21653c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f21654d);
        sb.append(", defaultValue='");
        String str = this.f21655e;
        if (str == null) {
            str = AdError.UNDEFINED_DOMAIN;
        }
        return AbstractC0804Lz.m4595l(str, "'}", sb);
    }
}
