package com.vungle.ads.internal.model;

import android.util.Base64;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13186t92;
import p000.AbstractC13190tB0;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.IF1;
import p000.InterfaceC7592lC;
import p000.XB0;

/* renamed from: com.vungle.ads.internal.model.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6111u0 {
    public static final C6106t0 Companion = new C6106t0();

    /* renamed from: a */
    public final Integer f42191a;

    /* renamed from: b */
    public final String f42192b;

    /* renamed from: c */
    public final List f42193c;

    /* renamed from: d */
    public final AbstractC13190tB0 f42194d;

    /* renamed from: e */
    public final C6071m0 f42195e;

    public C6111u0(int i, Integer num, String str, List list, C6071m0 c6071m0) {
        String m28039b;
        C6071m0 c6071m02 = null;
        if ((i & 1) == 0) {
            this.f42191a = null;
        } else {
            this.f42191a = num;
        }
        if ((i & 2) == 0) {
            this.f42192b = null;
        } else {
            this.f42192b = str;
        }
        if ((i & 4) == 0) {
            this.f42193c = null;
        } else {
            this.f42193c = list;
        }
        XB0 m33275c = AbstractC12586pY0.m33275c(C6101s0.f42174a);
        this.f42194d = m33275c;
        if ((i & 8) != 0) {
            this.f42195e = c6071m0;
            return;
        }
        if (this.f42192b != null && (m28039b = m28039b()) != null) {
            c6071m02 = (C6071m0) m33275c.m34608b(AbstractC12586pY0.m33263F(m33275c.f57602b, IF1.m3439d(C6071m0.class)), m28039b);
        }
        this.f42195e = c6071m02;
    }

    /* renamed from: a */
    public static final void m28037a(C6111u0 c6111u0, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        C6071m0 c6071m0;
        String m28039b;
        AbstractC10379bz0.m10865q(c6111u0, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6111u0.f42191a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C8916Ex0.f3867a, c6111u0.f42191a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6111u0.f42192b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C13488v12.f58779a, c6111u0.f42192b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6111u0.f42193c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, new C1372Uh(C13488v12.f58779a, 0), c6111u0.f42193c);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1)) {
            C6071m0 c6071m02 = c6111u0.f42195e;
            if (c6111u0.f42192b == null || (m28039b = c6111u0.m28039b()) == null) {
                c6071m0 = null;
            } else {
                AbstractC13190tB0 abstractC13190tB0 = c6111u0.f42194d;
                c6071m0 = (C6071m0) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6071m0.class)), m28039b);
            }
            if (AbstractC10379bz0.m10859k(c6071m02, c6071m0)) {
                return;
            }
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 3, C6016c.f41956a, c6111u0.f42195e);
    }

    /* renamed from: b */
    public final String m28039b() {
        byte[] decode = Base64.decode(this.f42192b, 0);
        if (decode == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(decode);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = gZIPInputStream.read(bArr);
                    if (read == -1) {
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                        AbstractC10379bz0.m10864p(byteArrayOutputStream2, "result.toString()");
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: c */
    public final Integer m28040c() {
        return this.f42191a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6111u0)) {
            return false;
        }
        C6111u0 c6111u0 = (C6111u0) obj;
        return AbstractC10379bz0.m10859k(this.f42191a, c6111u0.f42191a) && AbstractC10379bz0.m10859k(this.f42192b, c6111u0.f42192b) && AbstractC10379bz0.m10859k(this.f42193c, c6111u0.f42193c);
    }

    public final int hashCode() {
        Integer num = this.f42191a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f42192b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f42193c;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("BidPayload(version=");
        m17298a.append(this.f42191a);
        m17298a.append(", adunit=");
        m17298a.append(this.f42192b);
        m17298a.append(", impression=");
        m17298a.append(this.f42193c);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final C6071m0 m28038a() {
        return this.f42195e;
    }
}
