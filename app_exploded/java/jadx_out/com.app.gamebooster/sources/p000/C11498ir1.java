package p000;

import androidx.datastore.preferences.protobuf.AbstractC1794e;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: ir1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11498ir1 extends AbstractC1794e {
    private static final C11498ir1 DEFAULT_INSTANCE;
    private static volatile InterfaceC9973Yl1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC12007ly0 strings_ = C10532cv1.f42888d;

    static {
        C11498ir1 c11498ir1 = new C11498ir1();
        DEFAULT_INSTANCE = c11498ir1;
        AbstractC1794e.m9687j(C11498ir1.class, c11498ir1);
    }

    /* renamed from: l */
    public static void m31337l(C11498ir1 c11498ir1, Iterable iterable) {
        InterfaceC12007ly0 interfaceC12007ly0 = c11498ir1.strings_;
        if (!((AbstractC1003P1) interfaceC12007ly0).f11308a) {
            int size = interfaceC12007ly0.size();
            c11498ir1.strings_ = ((C10532cv1) interfaceC12007ly0).m28623d(size == 0 ? 10 : size * 2);
        }
        List list = c11498ir1.strings_;
        Charset charset = AbstractC12662py0.f55237a;
        iterable.getClass();
        if (iterable instanceof MM0) {
            List m4717c = ((MM0) iterable).m4717c();
            if (list != null) {
                throw new ClassCastException();
            }
            list.size();
            Iterator it = m4717c.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof C8129ss) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                C8129ss.m34447d(0, bArr, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof InterfaceC9769Ur1) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                throw new NullPointerException(str);
            }
            list.add(obj);
        }
    }

    /* renamed from: m */
    public static C11498ir1 m31338m() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: o */
    public static C11335hr1 m31339o() {
        return (C11335hr1) ((AbstractC9150Jf0) DEFAULT_INSTANCE.mo9688c(5));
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
                return new C11845ky1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C11498ir1();
            case 4:
                return new C11335hr1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9973Yl1 interfaceC9973Yl12 = PARSER;
                if (interfaceC9973Yl12 != null) {
                    return interfaceC9973Yl12;
                }
                synchronized (C11498ir1.class) {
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

    /* renamed from: n */
    public final InterfaceC12007ly0 m31340n() {
        return this.strings_;
    }
}
