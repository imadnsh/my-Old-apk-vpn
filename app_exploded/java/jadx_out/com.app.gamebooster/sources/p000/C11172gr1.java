package p000;

import androidx.datastore.preferences.protobuf.AbstractC1794e;
import androidx.datastore.preferences.protobuf.C1791b;
import androidx.datastore.preferences.protobuf.C1792c;
import androidx.datastore.preferences.protobuf.C1793d;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* renamed from: gr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11172gr1 extends AbstractC1794e {
    private static final C11172gr1 DEFAULT_INSTANCE;
    private static volatile InterfaceC9973Yl1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private RV0 preferences_ = RV0.f13159b;

    static {
        C11172gr1 c11172gr1 = new C11172gr1();
        DEFAULT_INSTANCE = c11172gr1;
        AbstractC1794e.m9687j(C11172gr1.class, c11172gr1);
    }

    /* renamed from: l */
    public static RV0 m29846l(C11172gr1 c11172gr1) {
        RV0 rv0 = c11172gr1.preferences_;
        if (!rv0.f13160a) {
            c11172gr1.preferences_ = rv0.m6399b();
        }
        return c11172gr1.preferences_;
    }

    /* renamed from: n */
    public static C10846er1 m29847n() {
        return (C10846er1) ((AbstractC9150Jf0) DEFAULT_INSTANCE.mo9688c(5));
    }

    /* renamed from: o */
    public static C11172gr1 m29848o(InputStream inputStream) {
        AbstractC6401cz c1792c;
        C11172gr1 c11172gr1 = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = AbstractC12662py0.f55238b;
            int length = bArr.length;
            c1792c = new C1791b(bArr, 0, length, false);
            try {
                c1792c.mo9626e(length);
            } catch (InvalidProtocolBufferException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            c1792c = new C1792c(inputStream);
        }
        Y40 m8390a = Y40.m8390a();
        AbstractC1794e m9691i = c11172gr1.m9691i();
        try {
            C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
            c10045Zu1.getClass();
            InterfaceC12563pM1 m9091a = c10045Zu1.m9091a(m9691i.getClass());
            C1793d c1793d = (C1793d) c1792c.f42959b;
            if (c1793d == null) {
                c1793d = new C1793d(c1792c);
            }
            m9091a.mo9718e(m9691i, c1793d, m8390a);
            m9091a.mo9716c(m9691i);
            if (AbstractC1794e.m9686f(m9691i, true)) {
                return (C11172gr1) m9691i;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e2) {
            if (e2.f20883a) {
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

    @Override // androidx.datastore.preferences.protobuf.AbstractC1794e
    /* renamed from: c */
    public final Object mo9688c(int i) {
        InterfaceC9973Yl1 interfaceC9973Yl1;
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C11845ky1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC11009fr1.f45241a});
            case 3:
                return new C11172gr1();
            case 4:
                return new C10846er1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9973Yl1 interfaceC9973Yl12 = PARSER;
                if (interfaceC9973Yl12 != null) {
                    return interfaceC9973Yl12;
                }
                synchronized (C11172gr1.class) {
                    try {
                        interfaceC9973Yl1 = PARSER;
                        if (interfaceC9973Yl1 == null) {
                            interfaceC9973Yl1 = new C9312Mf0();
                            PARSER = interfaceC9973Yl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9973Yl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: m */
    public final Map m29849m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
