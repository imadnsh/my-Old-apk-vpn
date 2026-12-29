package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: LM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0762LM {

    /* renamed from: a */
    public final String f8650a;

    /* renamed from: b */
    public final Format f8651b;

    /* renamed from: c */
    public final Format f8652c;

    /* renamed from: d */
    public final int f8653d;

    /* renamed from: e */
    public final int f8654e;

    public C0762LM(String str, Format format, Format format2, int i, int i2) {
        Assertions.checkArgument(i == 0 || i2 == 0);
        this.f8650a = Assertions.checkNotEmpty(str);
        this.f8651b = (Format) Assertions.checkNotNull(format);
        this.f8652c = (Format) Assertions.checkNotNull(format2);
        this.f8653d = i;
        this.f8654e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0762LM.class == obj.getClass()) {
            C0762LM c0762lm = (C0762LM) obj;
            if (this.f8653d == c0762lm.f8653d && this.f8654e == c0762lm.f8654e && this.f8650a.equals(c0762lm.f8650a) && this.f8651b.equals(c0762lm.f8651b) && this.f8652c.equals(c0762lm.f8652c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8652c.hashCode() + ((this.f8651b.hashCode() + AbstractC13186t92.m34585c((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f8653d) * 31) + this.f8654e) * 31, 31, this.f8650a)) * 31);
    }
}
