package p000;

import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: yu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14117yu1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f61493b;

    /* renamed from: c */
    public EnumC14279zu1 f61494c;

    /* renamed from: d */
    public C8803Cu1 f61495d;

    /* renamed from: e */
    public int f61496e;

    /* renamed from: e */
    public static C14117yu1 m36227e() {
        C14117yu1 c14117yu1 = new C14117yu1();
        c14117yu1.f61494c = EnumC14279zu1.INV;
        c14117yu1.f61495d = C8803Cu1.f2269t;
        return c14117yu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C8695Au1 m36228d = m36228d();
        if (m36228d.isInitialized()) {
            return m36228d;
        }
        throw new UninitializedMessageException();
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
            tD0 r1 = p000.C8695Au1.f644i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Au1 r1 = new Au1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m36229f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            Au1 r4 = (p000.C8695Au1) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m36229f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14117yu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m36229f((C8695Au1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C14117yu1 m36227e = m36227e();
        m36227e.m36229f(m36228d());
        return m36227e;
    }

    /* renamed from: d */
    public final C8695Au1 m36228d() {
        C8695Au1 c8695Au1 = new C8695Au1(this);
        int i = this.f61493b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c8695Au1.f647c = this.f61494c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c8695Au1.f648d = this.f61495d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c8695Au1.f649e = this.f61496e;
        c8695Au1.f646b = i2;
        return c8695Au1;
    }

    /* renamed from: f */
    public final void m36229f(C8695Au1 c8695Au1) {
        C8803Cu1 c8803Cu1;
        if (c8695Au1 == C8695Au1.f643h) {
            return;
        }
        if ((c8695Au1.f646b & 1) == 1) {
            EnumC14279zu1 enumC14279zu1 = c8695Au1.f647c;
            enumC14279zu1.getClass();
            this.f61493b = 1 | this.f61493b;
            this.f61494c = enumC14279zu1;
        }
        if ((c8695Au1.f646b & 2) == 2) {
            C8803Cu1 c8803Cu12 = c8695Au1.f648d;
            if ((this.f61493b & 2) != 2 || (c8803Cu1 = this.f61495d) == C8803Cu1.f2269t) {
                this.f61495d = c8803Cu12;
            } else {
                C8749Bu1 m1414p = C8803Cu1.m1414p(c8803Cu1);
                m1414p.m924g(c8803Cu12);
                this.f61495d = m1414p.m923e();
            }
            this.f61493b |= 2;
        }
        if ((c8695Au1.f646b & 4) == 4) {
            int i = c8695Au1.f649e;
            this.f61493b = 4 | this.f61493b;
            this.f61496e = i;
        }
        this.f6518a = this.f6518a.m35228b(c8695Au1.f645a);
    }
}
