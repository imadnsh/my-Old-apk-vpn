package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AD0 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f115b;

    /* renamed from: c */
    public int f116c;

    /* renamed from: d */
    public int f117d;

    /* renamed from: e */
    public Object f118e;

    /* renamed from: f */
    public BD0 f119f;

    /* renamed from: g */
    public List f120g;

    /* renamed from: h */
    public List f121h;

    /* renamed from: e */
    public static AD0 m122e() {
        AD0 ad0 = new AD0();
        ad0.f116c = 1;
        ad0.f118e = "";
        ad0.f119f = BD0.NONE;
        List list = Collections.EMPTY_LIST;
        ad0.f120g = list;
        ad0.f121h = list;
        return ad0;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        CD0 m126d = m126d();
        m126d.isInitialized();
        return m126d;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r2, p000.X40 r3) {
        /*
            r1 = this;
            r3 = 0
            tD0 r0 = p000.CD0.f1735n     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            CD0 r0 = new CD0     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.m127f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            D1 r0 = r2.f51159a     // Catch: java.lang.Throwable -> Lf
            CD0 r0 = (p000.CD0) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.m127f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AD0.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m127f((CD0) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        AD0 m122e = m122e();
        m122e.m127f(m126d());
        return m122e;
    }

    /* renamed from: d */
    public final CD0 m126d() {
        CD0 cd0 = new CD0(this);
        int i = this.f115b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        cd0.f1738c = this.f116c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        cd0.f1739d = this.f117d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        cd0.f1740e = this.f118e;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        cd0.f1741f = this.f119f;
        if ((i & 16) == 16) {
            this.f120g = Collections.unmodifiableList(this.f120g);
            this.f115b &= -17;
        }
        cd0.f1742g = this.f120g;
        if ((this.f115b & 32) == 32) {
            this.f121h = Collections.unmodifiableList(this.f121h);
            this.f115b &= -33;
        }
        cd0.f1744i = this.f121h;
        cd0.f1737b = i2;
        return cd0;
    }

    /* renamed from: f */
    public final void m127f(CD0 cd0) {
        if (cd0 == CD0.f1734m) {
            return;
        }
        int i = cd0.f1737b;
        if ((i & 1) == 1) {
            int i2 = cd0.f1738c;
            this.f115b = 1 | this.f115b;
            this.f116c = i2;
        }
        if ((i & 2) == 2) {
            int i3 = cd0.f1739d;
            this.f115b = 2 | this.f115b;
            this.f117d = i3;
        }
        if ((i & 4) == 4) {
            this.f115b |= 4;
            this.f118e = cd0.f1740e;
        }
        if ((i & 8) == 8) {
            BD0 bd0 = cd0.f1741f;
            bd0.getClass();
            this.f115b = 8 | this.f115b;
            this.f119f = bd0;
        }
        if (!cd0.f1742g.isEmpty()) {
            if (this.f120g.isEmpty()) {
                this.f120g = cd0.f1742g;
                this.f115b &= -17;
            } else {
                if ((this.f115b & 16) != 16) {
                    this.f120g = new ArrayList(this.f120g);
                    this.f115b |= 16;
                }
                this.f120g.addAll(cd0.f1742g);
            }
        }
        if (!cd0.f1744i.isEmpty()) {
            if (this.f121h.isEmpty()) {
                this.f121h = cd0.f1744i;
                this.f115b &= -33;
            } else {
                if ((this.f115b & 32) != 32) {
                    this.f121h = new ArrayList(this.f121h);
                    this.f115b |= 32;
                }
                this.f121h.addAll(cd0.f1744i);
            }
        }
        this.f6518a = this.f6518a.m35228b(cd0.f1736a);
    }
}
