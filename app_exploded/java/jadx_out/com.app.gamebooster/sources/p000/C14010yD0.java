package p000;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* renamed from: yD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14010yD0 extends AbstractC9744Uf0 {

    /* renamed from: j */
    public static final C14010yD0 f60970j;

    /* renamed from: k */
    public static final C13196tD0 f60971k = new C13196tD0(2);

    /* renamed from: a */
    public final AbstractC8331vs f60972a;

    /* renamed from: b */
    public int f60973b;

    /* renamed from: c */
    public C13522vD0 f60974c;

    /* renamed from: d */
    public C13685wD0 f60975d;

    /* renamed from: e */
    public C13685wD0 f60976e;

    /* renamed from: f */
    public C13685wD0 f60977f;

    /* renamed from: g */
    public C13685wD0 f60978g;

    /* renamed from: h */
    public byte f60979h;

    /* renamed from: i */
    public int f60980i;

    static {
        C14010yD0 c14010yD0 = new C14010yD0();
        f60970j = c14010yD0;
        c14010yD0.f60974c = C13522vD0.f58907g;
        C13685wD0 c13685wD0 = C13685wD0.f59600g;
        c14010yD0.f60975d = c13685wD0;
        c14010yD0.f60976e = c13685wD0;
        c14010yD0.f60977f = c13685wD0;
        c14010yD0.f60978g = c13685wD0;
    }

    public C14010yD0() {
        this.f60979h = (byte) -1;
        this.f60980i = -1;
        this.f60972a = AbstractC8331vs.f59375a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f60980i;
        if (i != -1) {
            return i;
        }
        int m9317h = (this.f60973b & 1) == 1 ? C1774aj.m9317h(1, this.f60974c) : 0;
        if ((this.f60973b & 2) == 2) {
            m9317h += C1774aj.m9317h(2, this.f60975d);
        }
        if ((this.f60973b & 4) == 4) {
            m9317h += C1774aj.m9317h(3, this.f60976e);
        }
        if ((this.f60973b & 8) == 8) {
            m9317h += C1774aj.m9317h(4, this.f60977f);
        }
        if ((this.f60973b & 16) == 16) {
            m9317h += C1774aj.m9317h(5, this.f60978g);
        }
        int size = this.f60972a.size() + m9317h;
        this.f60980i = size;
        return size;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C13848xD0.m35703e();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C13848xD0 m35703e = C13848xD0.m35703e();
        m35703e.m35705f(this);
        return m35703e;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        if ((this.f60973b & 1) == 1) {
            c1774aj.m9325C(1, this.f60974c);
        }
        if ((this.f60973b & 2) == 2) {
            c1774aj.m9325C(2, this.f60975d);
        }
        if ((this.f60973b & 4) == 4) {
            c1774aj.m9325C(3, this.f60976e);
        }
        if ((this.f60973b & 8) == 8) {
            c1774aj.m9325C(4, this.f60977f);
        }
        if ((this.f60973b & 16) == 16) {
            c1774aj.m9325C(5, this.f60978g);
        }
        c1774aj.m9328F(this.f60972a);
    }

    /* renamed from: g */
    public final boolean m36050g() {
        return (this.f60973b & 4) == 4;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        if (this.f60979h == 1) {
            return true;
        }
        this.f60979h = (byte) 1;
        return true;
    }

    public C14010yD0(C6534ez c6534ez, X40 x40) {
        this.f60979h = (byte) -1;
        this.f60980i = -1;
        this.f60974c = C13522vD0.f58907g;
        C13685wD0 c13685wD0 = C13685wD0.f59600g;
        this.f60975d = c13685wD0;
        this.f60976e = c13685wD0;
        this.f60977f = c13685wD0;
        this.f60978g = c13685wD0;
        C8200ts c8200ts = new C8200ts();
        C1774aj m9322u = C1774aj.m9322u(c8200ts, 1);
        boolean z = false;
        while (!z) {
            try {
                try {
                    int m29267n = c6534ez.m29267n();
                    if (m29267n != 0) {
                        C13359uD0 c13359uD0 = null;
                        if (m29267n == 10) {
                            if ((this.f60973b & 1) == 1) {
                                C13522vD0 c13522vD0 = this.f60974c;
                                c13522vD0.getClass();
                                c13359uD0 = new C13359uD0(0);
                                c13359uD0.m34861f(c13522vD0);
                            }
                            C13522vD0 c13522vD02 = (C13522vD0) c6534ez.m29260g(C13522vD0.f58908h, x40);
                            this.f60974c = c13522vD02;
                            if (c13359uD0 != null) {
                                c13359uD0.m34861f(c13522vD02);
                                this.f60974c = c13359uD0.m34859d();
                            }
                            this.f60973b |= 1;
                        } else if (m29267n == 18) {
                            if ((this.f60973b & 2) == 2) {
                                C13685wD0 c13685wD02 = this.f60975d;
                                c13685wD02.getClass();
                                c13359uD0 = C13685wD0.m35341g(c13685wD02);
                            }
                            C13685wD0 c13685wD03 = (C13685wD0) c6534ez.m29260g(C13685wD0.f59601h, x40);
                            this.f60975d = c13685wD03;
                            if (c13359uD0 != null) {
                                c13359uD0.m34862g(c13685wD03);
                                this.f60975d = c13359uD0.m34860e();
                            }
                            this.f60973b |= 2;
                        } else if (m29267n == 26) {
                            if ((this.f60973b & 4) == 4) {
                                C13685wD0 c13685wD04 = this.f60976e;
                                c13685wD04.getClass();
                                c13359uD0 = C13685wD0.m35341g(c13685wD04);
                            }
                            C13685wD0 c13685wD05 = (C13685wD0) c6534ez.m29260g(C13685wD0.f59601h, x40);
                            this.f60976e = c13685wD05;
                            if (c13359uD0 != null) {
                                c13359uD0.m34862g(c13685wD05);
                                this.f60976e = c13359uD0.m34860e();
                            }
                            this.f60973b |= 4;
                        } else if (m29267n == 34) {
                            if ((this.f60973b & 8) == 8) {
                                C13685wD0 c13685wD06 = this.f60977f;
                                c13685wD06.getClass();
                                c13359uD0 = C13685wD0.m35341g(c13685wD06);
                            }
                            C13685wD0 c13685wD07 = (C13685wD0) c6534ez.m29260g(C13685wD0.f59601h, x40);
                            this.f60977f = c13685wD07;
                            if (c13359uD0 != null) {
                                c13359uD0.m34862g(c13685wD07);
                                this.f60977f = c13359uD0.m34860e();
                            }
                            this.f60973b |= 8;
                        } else if (m29267n != 42) {
                            if (!c6534ez.m29270q(m29267n, m9322u)) {
                            }
                        } else {
                            if ((this.f60973b & 16) == 16) {
                                C13685wD0 c13685wD08 = this.f60978g;
                                c13685wD08.getClass();
                                c13359uD0 = C13685wD0.m35341g(c13685wD08);
                            }
                            C13685wD0 c13685wD09 = (C13685wD0) c6534ez.m29260g(C13685wD0.f59601h, x40);
                            this.f60978g = c13685wD09;
                            if (c13359uD0 != null) {
                                c13359uD0.m34862g(c13685wD09);
                                this.f60978g = c13359uD0.m34860e();
                            }
                            this.f60973b |= 16;
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    e.f51159a = this;
                    throw e;
                } catch (IOException e2) {
                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                    invalidProtocolBufferException.f51159a = this;
                    throw invalidProtocolBufferException;
                }
            } catch (Throwable th) {
                try {
                    m9322u.m9336m();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f60972a = c8200ts.m34760g();
                    throw th2;
                }
                this.f60972a = c8200ts.m34760g();
                throw th;
            }
        }
        try {
            m9322u.m9336m();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f60972a = c8200ts.m34760g();
            throw th3;
        }
        this.f60972a = c8200ts.m34760g();
    }

    public C14010yD0(C13848xD0 c13848xD0) {
        this.f60979h = (byte) -1;
        this.f60980i = -1;
        this.f60972a = c13848xD0.f6518a;
    }
}
