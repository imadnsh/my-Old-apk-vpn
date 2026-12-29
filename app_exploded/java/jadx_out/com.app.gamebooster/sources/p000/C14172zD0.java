package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: zD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14172zD0 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f61716b;

    /* renamed from: c */
    public List f61717c;

    /* renamed from: d */
    public List f61718d;

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        DD0 m36298d = m36298d();
        m36298d.isInitialized();
        return m36298d;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r3, p000.X40 r4) {
        /*
            r2 = this;
            r0 = 0
            tD0 r1 = p000.DD0.f2526h     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            DD0 r1 = new DD0     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m36299e(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            DD0 r4 = (p000.DD0) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m36299e(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14172zD0.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m36299e((DD0) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C14172zD0 c14172zD0 = new C14172zD0();
        List list = Collections.EMPTY_LIST;
        c14172zD0.f61717c = list;
        c14172zD0.f61718d = list;
        c14172zD0.m36299e(m36298d());
        return c14172zD0;
    }

    /* renamed from: d */
    public final DD0 m36298d() {
        DD0 dd0 = new DD0(this);
        if ((this.f61716b & 1) == 1) {
            this.f61717c = Collections.unmodifiableList(this.f61717c);
            this.f61716b &= -2;
        }
        dd0.f2528b = this.f61717c;
        if ((this.f61716b & 2) == 2) {
            this.f61718d = Collections.unmodifiableList(this.f61718d);
            this.f61716b &= -3;
        }
        dd0.f2529c = this.f61718d;
        return dd0;
    }

    /* renamed from: e */
    public final void m36299e(DD0 dd0) {
        if (dd0 == DD0.f2525g) {
            return;
        }
        if (!dd0.f2528b.isEmpty()) {
            if (this.f61717c.isEmpty()) {
                this.f61717c = dd0.f2528b;
                this.f61716b &= -2;
            } else {
                if ((this.f61716b & 1) != 1) {
                    this.f61717c = new ArrayList(this.f61717c);
                    this.f61716b |= 1;
                }
                this.f61717c.addAll(dd0.f2528b);
            }
        }
        if (!dd0.f2529c.isEmpty()) {
            if (this.f61718d.isEmpty()) {
                this.f61718d = dd0.f2529c;
                this.f61716b &= -3;
            } else {
                if ((this.f61716b & 2) != 2) {
                    this.f61718d = new ArrayList(this.f61718d);
                    this.f61716b |= 2;
                }
                this.f61718d.addAll(dd0.f2529c);
            }
        }
        this.f6518a = this.f6518a.m35228b(dd0.f2527a);
    }
}
