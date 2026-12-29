package p000;

/* renamed from: xD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13848xD0 extends AbstractC9096If0 implements InterfaceC10057a01 {

    /* renamed from: b */
    public int f60229b;

    /* renamed from: c */
    public C13522vD0 f60230c;

    /* renamed from: d */
    public C13685wD0 f60231d;

    /* renamed from: e */
    public C13685wD0 f60232e;

    /* renamed from: f */
    public C13685wD0 f60233f;

    /* renamed from: g */
    public C13685wD0 f60234g;

    /* renamed from: e */
    public static C13848xD0 m35703e() {
        C13848xD0 c13848xD0 = new C13848xD0();
        c13848xD0.f60230c = C13522vD0.f58907g;
        C13685wD0 c13685wD0 = C13685wD0.f59600g;
        c13848xD0.f60231d = c13685wD0;
        c13848xD0.f60232e = c13685wD0;
        c13848xD0.f60233f = c13685wD0;
        c13848xD0.f60234g = c13685wD0;
        return c13848xD0;
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: a */
    public final AbstractC0200D1 mo123a() {
        C14010yD0 m35704d = m35704d();
        m35704d.isInitialized();
        return m35704d;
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
            tD0 r1 = p000.C14010yD0.f60971k     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            yD0 r1 = new yD0     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
            r2.m35705f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            D1 r4 = r3.f51159a     // Catch: java.lang.Throwable -> Lf
            yD0 r4 = (p000.C14010yD0) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.m35705f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13848xD0.mo124b(ez, X40):If0");
    }

    @Override // p000.AbstractC9096If0
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC9096If0 mo125c(AbstractC9744Uf0 abstractC9744Uf0) {
        m35705f((C14010yD0) abstractC9744Uf0);
        return this;
    }

    public final Object clone() {
        C13848xD0 m35703e = m35703e();
        m35703e.m35705f(m35704d());
        return m35703e;
    }

    /* renamed from: d */
    public final C14010yD0 m35704d() {
        C14010yD0 c14010yD0 = new C14010yD0(this);
        int i = this.f60229b;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c14010yD0.f60974c = this.f60230c;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c14010yD0.f60975d = this.f60231d;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c14010yD0.f60976e = this.f60232e;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c14010yD0.f60977f = this.f60233f;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c14010yD0.f60978g = this.f60234g;
        c14010yD0.f60973b = i2;
        return c14010yD0;
    }

    /* renamed from: f */
    public final void m35705f(C14010yD0 c14010yD0) {
        C13685wD0 c13685wD0;
        C13685wD0 c13685wD02;
        C13685wD0 c13685wD03;
        C13685wD0 c13685wD04;
        C13522vD0 c13522vD0;
        if (c14010yD0 == C14010yD0.f60970j) {
            return;
        }
        if ((c14010yD0.f60973b & 1) == 1) {
            C13522vD0 c13522vD02 = c14010yD0.f60974c;
            if ((this.f60229b & 1) != 1 || (c13522vD0 = this.f60230c) == C13522vD0.f58907g) {
                this.f60230c = c13522vD02;
            } else {
                C13359uD0 c13359uD0 = new C13359uD0(0);
                c13359uD0.m34861f(c13522vD0);
                c13359uD0.m34861f(c13522vD02);
                this.f60230c = c13359uD0.m34859d();
            }
            this.f60229b |= 1;
        }
        if ((c14010yD0.f60973b & 2) == 2) {
            C13685wD0 c13685wD05 = c14010yD0.f60975d;
            if ((this.f60229b & 2) != 2 || (c13685wD04 = this.f60231d) == C13685wD0.f59600g) {
                this.f60231d = c13685wD05;
            } else {
                C13359uD0 m35341g = C13685wD0.m35341g(c13685wD04);
                m35341g.m34862g(c13685wD05);
                this.f60231d = m35341g.m34860e();
            }
            this.f60229b |= 2;
        }
        if (c14010yD0.m36050g()) {
            C13685wD0 c13685wD06 = c14010yD0.f60976e;
            if ((this.f60229b & 4) != 4 || (c13685wD03 = this.f60232e) == C13685wD0.f59600g) {
                this.f60232e = c13685wD06;
            } else {
                C13359uD0 m35341g2 = C13685wD0.m35341g(c13685wD03);
                m35341g2.m34862g(c13685wD06);
                this.f60232e = m35341g2.m34860e();
            }
            this.f60229b |= 4;
        }
        if ((c14010yD0.f60973b & 8) == 8) {
            C13685wD0 c13685wD07 = c14010yD0.f60977f;
            if ((this.f60229b & 8) != 8 || (c13685wD02 = this.f60233f) == C13685wD0.f59600g) {
                this.f60233f = c13685wD07;
            } else {
                C13359uD0 m35341g3 = C13685wD0.m35341g(c13685wD02);
                m35341g3.m34862g(c13685wD07);
                this.f60233f = m35341g3.m34860e();
            }
            this.f60229b |= 8;
        }
        if ((c14010yD0.f60973b & 16) == 16) {
            C13685wD0 c13685wD08 = c14010yD0.f60978g;
            if ((this.f60229b & 16) != 16 || (c13685wD0 = this.f60234g) == C13685wD0.f59600g) {
                this.f60234g = c13685wD08;
            } else {
                C13359uD0 m35341g4 = C13685wD0.m35341g(c13685wD0);
                m35341g4.m34862g(c13685wD08);
                this.f60234g = m35341g4.m34860e();
            }
            this.f60229b |= 16;
        }
        this.f6518a = this.f6518a.m35228b(c14010yD0.f60972a);
    }
}
