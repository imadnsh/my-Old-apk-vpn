package p000;

/* renamed from: uD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13359uD0 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public final /* synthetic */ int f58298b;

    /* renamed from: c */
    public int f58299c;

    /* renamed from: d */
    public int f58300d;

    /* renamed from: e */
    public int f58301e;

    public /* synthetic */ C13359uD0(int i) {
        this.f58298b = i;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        switch (this.f58298b) {
            case 0:
                C13522vD0 m34859d = m34859d();
                m34859d.isInitialized();
                return m34859d;
            default:
                C13685wD0 m34860e = m34860e();
                m34860e.isInitialized();
                return m34860e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    @Override // p000.AbstractC9096If0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC9096If0 mo124b(p000.C6534ez r2, p000.X40 r3) {
        /*
            r1 = this;
            int r3 = r1.f58298b
            switch(r3) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r3 = 0
            tD0 r0 = p000.C13685wD0.f59601h     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            wD0 r0 = new wD0     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L14 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L16
            r1.m34862g(r0)
            return r1
        L14:
            r2 = move-exception
            goto L1e
        L16:
            r2 = move-exception
            D1 r0 = r2.f51159a     // Catch: java.lang.Throwable -> L14
            wD0 r0 = (p000.C13685wD0) r0     // Catch: java.lang.Throwable -> L14
            throw r2     // Catch: java.lang.Throwable -> L1c
        L1c:
            r2 = move-exception
            r3 = r0
        L1e:
            if (r3 == 0) goto L23
            r1.m34862g(r3)
        L23:
            throw r2
        L24:
            r3 = 0
            tD0 r0 = p000.C13522vD0.f58908h     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r0.getClass()     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            vD0 r0 = new vD0     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L33 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L35
            r1.m34861f(r0)
            return r1
        L33:
            r2 = move-exception
            goto L3d
        L35:
            r2 = move-exception
            D1 r0 = r2.f51159a     // Catch: java.lang.Throwable -> L33
            vD0 r0 = (p000.C13522vD0) r0     // Catch: java.lang.Throwable -> L33
            throw r2     // Catch: java.lang.Throwable -> L3b
        L3b:
            r2 = move-exception
            r3 = r0
        L3d:
            if (r3 == 0) goto L42
            r1.m34861f(r3)
        L42:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13359uD0.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        switch (this.f58298b) {
            case 0:
                m34861f((C13522vD0) abstractC9744Uf0);
                break;
            default:
                m34862g((C13685wD0) abstractC9744Uf0);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f58298b) {
            case 0:
                C13359uD0 c13359uD0 = new C13359uD0(0);
                c13359uD0.m34861f(m34859d());
                return c13359uD0;
            default:
                C13359uD0 c13359uD02 = new C13359uD0(1);
                c13359uD02.m34862g(m34860e());
                return c13359uD02;
        }
    }

    /* renamed from: d */
    public C13522vD0 m34859d() {
        C13522vD0 c13522vD0 = new C13522vD0(this);
        int i = this.f58299c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c13522vD0.f58911c = this.f58300d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c13522vD0.f58912d = this.f58301e;
        c13522vD0.f58910b = i2;
        return c13522vD0;
    }

    /* renamed from: e */
    public C13685wD0 m34860e() {
        C13685wD0 c13685wD0 = new C13685wD0(this);
        int i = this.f58299c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c13685wD0.f59604c = this.f58300d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c13685wD0.f59605d = this.f58301e;
        c13685wD0.f59603b = i2;
        return c13685wD0;
    }

    /* renamed from: f */
    public void m34861f(C13522vD0 c13522vD0) {
        if (c13522vD0 == C13522vD0.f58907g) {
            return;
        }
        int i = c13522vD0.f58910b;
        if ((i & 1) == 1) {
            int i2 = c13522vD0.f58911c;
            this.f58299c = 1 | this.f58299c;
            this.f58300d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c13522vD0.f58912d;
            this.f58299c = 2 | this.f58299c;
            this.f58301e = i3;
        }
        this.f6518a = this.f6518a.m35228b(c13522vD0.f58909a);
    }

    /* renamed from: g */
    public void m34862g(C13685wD0 c13685wD0) {
        if (c13685wD0 == C13685wD0.f59600g) {
            return;
        }
        int i = c13685wD0.f59603b;
        if ((i & 1) == 1) {
            int i2 = c13685wD0.f59604c;
            this.f58299c = 1 | this.f58299c;
            this.f58300d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c13685wD0.f59605d;
            this.f58299c = 2 | this.f58299c;
            this.f58301e = i3;
        }
        this.f6518a = this.f6518a.m35228b(c13685wD0.f59602a);
    }
}
