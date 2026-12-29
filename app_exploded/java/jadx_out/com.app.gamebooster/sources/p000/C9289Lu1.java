package p000;

/* renamed from: Lu1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9289Lu1 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f9008b;

    /* renamed from: c */
    public int f9009c;

    /* renamed from: d */
    public int f9010d;

    /* renamed from: e */
    public EnumC9343Mu1 f9011e;

    /* renamed from: f */
    public int f9012f;

    /* renamed from: g */
    public int f9013g;

    /* renamed from: h */
    public EnumC9397Nu1 f9014h;

    /* renamed from: e */
    public static C9289Lu1 m4575e() {
        C9289Lu1 c9289Lu1 = new C9289Lu1();
        c9289Lu1.f9011e = EnumC9343Mu1.ERROR;
        c9289Lu1.f9014h = EnumC9397Nu1.LANGUAGE_VERSION;
        return c9289Lu1;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C9451Ou1 m4576d = m4576d();
        m4576d.isInitialized();
        return m4576d;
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
            tD0 r0 = p000.C9451Ou1.f11242l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            Ou1 r0 = new Ou1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.m4577f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            D1 r0 = r2.f51159a     // Catch: java.lang.Throwable -> Lf
            Ou1 r0 = (p000.C9451Ou1) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.m4577f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9289Lu1.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m4577f((C9451Ou1) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C9289Lu1 m4575e = m4575e();
        m4575e.m4577f(m4576d());
        return m4575e;
    }

    /* renamed from: d */
    public final C9451Ou1 m4576d() {
        C9451Ou1 c9451Ou1 = new C9451Ou1(this);
        int i = this.f9008b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c9451Ou1.f11245c = this.f9009c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c9451Ou1.f11246d = this.f9010d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c9451Ou1.f11247e = this.f9011e;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c9451Ou1.f11248f = this.f9012f;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c9451Ou1.f11249g = this.f9013g;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        c9451Ou1.f11250h = this.f9014h;
        c9451Ou1.f11244b = i2;
        return c9451Ou1;
    }

    /* renamed from: f */
    public final void m4577f(C9451Ou1 c9451Ou1) {
        if (c9451Ou1 == C9451Ou1.f11241k) {
            return;
        }
        int i = c9451Ou1.f11244b;
        if ((i & 1) == 1) {
            int i2 = c9451Ou1.f11245c;
            this.f9008b = 1 | this.f9008b;
            this.f9009c = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c9451Ou1.f11246d;
            this.f9008b = 2 | this.f9008b;
            this.f9010d = i3;
        }
        if ((i & 4) == 4) {
            EnumC9343Mu1 enumC9343Mu1 = c9451Ou1.f11247e;
            enumC9343Mu1.getClass();
            this.f9008b = 4 | this.f9008b;
            this.f9011e = enumC9343Mu1;
        }
        int i4 = c9451Ou1.f11244b;
        if ((i4 & 8) == 8) {
            int i5 = c9451Ou1.f11248f;
            this.f9008b = 8 | this.f9008b;
            this.f9012f = i5;
        }
        if ((i4 & 16) == 16) {
            int i6 = c9451Ou1.f11249g;
            this.f9008b = 16 | this.f9008b;
            this.f9013g = i6;
        }
        if ((i4 & 32) == 32) {
            EnumC9397Nu1 enumC9397Nu1 = c9451Ou1.f11250h;
            enumC9397Nu1.getClass();
            this.f9008b = 32 | this.f9008b;
            this.f9014h = enumC9397Nu1;
        }
        this.f6518a = this.f6518a.m35228b(c9451Ou1.f11243a);
    }
}
