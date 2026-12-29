package p000;

import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: tu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13303tu1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f58064b;

    /* renamed from: c */
    public int f58065c;

    /* renamed from: d */
    public int f58066d;

    /* renamed from: e */
    public EnumC13466uu1 f58067e;

    /* renamed from: e */
    public static C13303tu1 m34763e() {
        C13303tu1 c13303tu1 = new C13303tu1();
        c13303tu1.f58065c = -1;
        c13303tu1.f58067e = EnumC13466uu1.PACKAGE;
        return c13303tu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C13629vu1 m34764d = m34764d();
        if (m34764d.isInitialized()) {
            return m34764d;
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
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r2, p000.X40 r3) {
        /*
            r1 = this;
            r3 = 0
            tD0 r0 = p000.C13629vu1.f59395i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            vu1 r0 = new vu1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.m34765f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            D1 r0 = r2.f51159a     // Catch: java.lang.Throwable -> Lf
            vu1 r0 = (p000.C13629vu1) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.m34765f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13303tu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m34765f((C13629vu1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C13303tu1 m34763e = m34763e();
        m34763e.m34765f(m34764d());
        return m34763e;
    }

    /* renamed from: d */
    public final C13629vu1 m34764d() {
        C13629vu1 c13629vu1 = new C13629vu1(this);
        int i = this.f58064b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c13629vu1.f59398c = this.f58065c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c13629vu1.f59399d = this.f58066d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c13629vu1.f59400e = this.f58067e;
        c13629vu1.f59397b = i2;
        return c13629vu1;
    }

    /* renamed from: f */
    public final void m34765f(C13629vu1 c13629vu1) {
        if (c13629vu1 == C13629vu1.f59394h) {
            return;
        }
        int i = c13629vu1.f59397b;
        if ((i & 1) == 1) {
            int i2 = c13629vu1.f59398c;
            this.f58064b = 1 | this.f58064b;
            this.f58065c = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c13629vu1.f59399d;
            this.f58064b = 2 | this.f58064b;
            this.f58066d = i3;
        }
        if ((i & 4) == 4) {
            EnumC13466uu1 enumC13466uu1 = c13629vu1.f59400e;
            enumC13466uu1.getClass();
            this.f58064b = 4 | this.f58064b;
            this.f58067e = enumC13466uu1;
        }
        this.f6518a = this.f6518a.m35228b(c13629vu1.f59396a);
    }
}
