package p000;

import androidx.glance.appwidget.protobuf.AbstractC1838e;
import androidx.glance.appwidget.protobuf.C1835b;
import androidx.glance.appwidget.protobuf.C1836c;
import androidx.glance.appwidget.protobuf.C1837d;
import androidx.glance.appwidget.protobuf.InvalidProtocolBufferException;
import androidx.glance.appwidget.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NJ0 extends AbstractC1838e {
    private static final NJ0 DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile InterfaceC9811Vl1 PARSER;
    private InterfaceC11681jy0 layout_ = C10205av1.f21577d;
    private int nextIndex_;

    static {
        NJ0 nj0 = new NJ0();
        DEFAULT_INSTANCE = nj0;
        AbstractC1838e.m9956i(NJ0.class, nj0);
    }

    /* renamed from: k */
    public static void m4921k(NJ0 nj0, PJ0 pj0) {
        nj0.getClass();
        InterfaceC11681jy0 interfaceC11681jy0 = nj0.layout_;
        if (!((AbstractC0871N1) interfaceC11681jy0).f9832a) {
            int size = interfaceC11681jy0.size();
            nj0.layout_ = interfaceC11681jy0.mo3533g(size == 0 ? 10 : size * 2);
        }
        nj0.layout_.add(pj0);
    }

    /* renamed from: l */
    public static void m4922l(NJ0 nj0) {
        nj0.getClass();
        nj0.layout_ = C10205av1.f21577d;
    }

    /* renamed from: m */
    public static void m4923m(NJ0 nj0, int i) {
        nj0.nextIndex_ = i;
    }

    /* renamed from: n */
    public static NJ0 m4924n() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: q */
    public static NJ0 m4925q(InputStream inputStream) {
        AbstractC6401cz c1836c;
        NJ0 nj0 = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = AbstractC12170my0.f52844b;
            int length = bArr.length;
            c1836c = new C1835b(bArr, 0, length, false);
            try {
                c1836c.mo9626e(length);
            } catch (InvalidProtocolBufferException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            c1836c = new C1836c(inputStream);
        }
        V40 m7567a = V40.m7567a();
        AbstractC1838e m9959h = nj0.m9959h();
        try {
            C9937Xu1 c9937Xu1 = C9937Xu1.f18102c;
            c9937Xu1.getClass();
            InterfaceC12234nM1 m8303a = c9937Xu1.m8303a(m9959h.getClass());
            C1837d c1837d = (C1837d) c1836c.f42959b;
            if (c1837d == null) {
                c1837d = new C1837d(c1836c);
            }
            m8303a.mo9990g(m9959h, c1837d, m7567a);
            m8303a.mo9986c(m9959h);
            if (AbstractC1838e.m9955e(m9959h, true)) {
                return (NJ0) m9959h;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e2) {
            if (e2.f21095a) {
                throw new InvalidProtocolBufferException(e2.getMessage(), e2);
            }
            throw e2;
        } catch (UninitializedMessageException e3) {
            throw new InvalidProtocolBufferException(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw new InvalidProtocolBufferException(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e5.getCause());
            }
            throw e5;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC1838e
    /* renamed from: b */
    public final Object mo4926b(int i) {
        InterfaceC9811Vl1 interfaceC9811Vl1;
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C11519iy1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", PJ0.class, "nextIndex_"});
            case 3:
                return new NJ0();
            case 4:
                return new MJ0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9811Vl1 interfaceC9811Vl12 = PARSER;
                if (interfaceC9811Vl12 != null) {
                    return interfaceC9811Vl12;
                }
                synchronized (NJ0.class) {
                    try {
                        interfaceC9811Vl1 = PARSER;
                        if (interfaceC9811Vl1 == null) {
                            interfaceC9811Vl1 = new C9204Kf0();
                            PARSER = interfaceC9811Vl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9811Vl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: o */
    public final InterfaceC11681jy0 m4927o() {
        return this.layout_;
    }

    /* renamed from: p */
    public final int m4928p() {
        return this.nextIndex_;
    }
}
