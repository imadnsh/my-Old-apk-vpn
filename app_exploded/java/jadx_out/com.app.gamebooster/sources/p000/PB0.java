package p000;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class PB0 {
    /* renamed from: a */
    public BigDecimal mo5553a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: b */
    public boolean mo5554b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public int mo5555d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: f */
    public final C14167zB0 m5556f() {
        if (this instanceof C14167zB0) {
            return (C14167zB0) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: j */
    public final C11071gC0 m5557j() {
        if (this instanceof C11071gC0) {
            return (C11071gC0) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: k */
    public final C11886lC0 m5558k() {
        if (this instanceof C11886lC0) {
            return (C11886lC0) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: l */
    public long mo5559l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: m */
    public Number mo5560m() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: n */
    public String mo5561n() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            HC0 hc0 = new HC0(stringWriter);
            hc0.f5561h = EnumC12510p12.f54528a;
            Xf2.f17865z.getClass();
            Kf2.m4159b(hc0, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
