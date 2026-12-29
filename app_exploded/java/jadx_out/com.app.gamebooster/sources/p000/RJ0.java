package p000;

import androidx.glance.appwidget.protobuf.AbstractC1838e;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RJ0 extends AbstractC1838e {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final RJ0 DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile InterfaceC9811Vl1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private InterfaceC11681jy0 children_ = C10205av1.f21577d;
    private boolean hasAction_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    static {
        RJ0 rj0 = new RJ0();
        DEFAULT_INSTANCE = rj0;
        AbstractC1838e.m9956i(RJ0.class, rj0);
    }

    /* renamed from: k */
    public static void m6326k(RJ0 rj0, SJ0 sj0) {
        rj0.getClass();
        if (sj0 == SJ0.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        rj0.type_ = sj0.f13801a;
    }

    /* renamed from: l */
    public static void m6327l(RJ0 rj0, KJ0 kj0) {
        rj0.getClass();
        rj0.width_ = kj0.m4102a();
    }

    /* renamed from: m */
    public static void m6328m(RJ0 rj0, KJ0 kj0) {
        rj0.getClass();
        rj0.height_ = kj0.m4102a();
    }

    /* renamed from: n */
    public static void m6329n(RJ0 rj0, LJ0 lj0) {
        rj0.getClass();
        if (lj0 == LJ0.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        rj0.horizontalAlignment_ = lj0.f8621a;
    }

    /* renamed from: o */
    public static void m6330o(RJ0 rj0, TJ0 tj0) {
        rj0.getClass();
        if (tj0 == TJ0.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        rj0.verticalAlignment_ = tj0.f14626a;
    }

    /* renamed from: p */
    public static void m6331p(RJ0 rj0, JJ0 jj0) {
        rj0.getClass();
        if (jj0 == JJ0.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        rj0.imageScale_ = jj0.f7023a;
    }

    /* renamed from: q */
    public static void m6332q(RJ0 rj0) {
        rj0.getClass();
        rj0.identity_ = 1;
    }

    /* renamed from: r */
    public static void m6333r(RJ0 rj0, boolean z) {
        rj0.hasAction_ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static void m6334s(RJ0 rj0, ArrayList arrayList) {
        InterfaceC11681jy0 interfaceC11681jy0 = rj0.children_;
        if (!((AbstractC0871N1) interfaceC11681jy0).f9832a) {
            int size = interfaceC11681jy0.size();
            rj0.children_ = interfaceC11681jy0.mo3533g(size == 0 ? 10 : size * 2);
        }
        List list = rj0.children_;
        Charset charset = AbstractC12170my0.f52843a;
        if (!(arrayList instanceof JM0)) {
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(arrayList.size() + list.size());
            }
            int size2 = list.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next == null) {
                    String str = "Element at index " + (list.size() - size2) + " is null.";
                    for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                        list.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                list.add(next);
            }
            return;
        }
        List mo3531c = ((JM0) arrayList).mo3531c();
        JM0 jm0 = (JM0) list;
        int size4 = list.size();
        for (Object obj : mo3531c) {
            if (obj == null) {
                String str2 = "Element at index " + (jm0.size() - size4) + " is null.";
                for (int size5 = jm0.size() - 1; size5 >= size4; size5--) {
                    jm0.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            if (obj instanceof C7985qs) {
                jm0.mo3530I((C7985qs) obj);
            } else {
                jm0.add((String) obj);
            }
        }
    }

    /* renamed from: t */
    public static void m6335t(RJ0 rj0, boolean z) {
        rj0.hasImageDescription_ = z;
    }

    /* renamed from: u */
    public static void m6336u(RJ0 rj0, boolean z) {
        rj0.hasImageColorFilter_ = z;
    }

    /* renamed from: v */
    public static RJ0 m6337v() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: w */
    public static QJ0 m6338w() {
        return (QJ0) ((AbstractC8988Gf0) DEFAULT_INSTANCE.mo4926b(5));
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
                return new C11519iy1(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", RJ0.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_"});
            case 3:
                return new RJ0();
            case 4:
                return new QJ0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9811Vl1 interfaceC9811Vl12 = PARSER;
                if (interfaceC9811Vl12 != null) {
                    return interfaceC9811Vl12;
                }
                synchronized (RJ0.class) {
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
}
