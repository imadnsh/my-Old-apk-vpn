package p000;

import androidx.glance.appwidget.protobuf.AbstractC1838e;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PJ0 extends AbstractC1838e {
    private static final PJ0 DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile InterfaceC9811Vl1 PARSER;
    private int layoutIndex_;
    private RJ0 layout_;

    static {
        PJ0 pj0 = new PJ0();
        DEFAULT_INSTANCE = pj0;
        AbstractC1838e.m9956i(PJ0.class, pj0);
    }

    /* renamed from: k */
    public static void m5592k(PJ0 pj0, RJ0 rj0) {
        pj0.getClass();
        rj0.getClass();
        pj0.layout_ = rj0;
    }

    /* renamed from: l */
    public static void m5593l(PJ0 pj0, int i) {
        pj0.layoutIndex_ = i;
    }

    /* renamed from: o */
    public static OJ0 m5594o() {
        return (OJ0) ((AbstractC8988Gf0) DEFAULT_INSTANCE.mo4926b(5));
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
                return new C11519iy1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u0004", new Object[]{"layout_", "layoutIndex_"});
            case 3:
                return new PJ0();
            case 4:
                return new OJ0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9811Vl1 interfaceC9811Vl12 = PARSER;
                if (interfaceC9811Vl12 != null) {
                    return interfaceC9811Vl12;
                }
                synchronized (PJ0.class) {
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

    /* renamed from: m */
    public final RJ0 m5595m() {
        RJ0 rj0 = this.layout_;
        return rj0 == null ? RJ0.m6337v() : rj0;
    }

    /* renamed from: n */
    public final int m5596n() {
        return this.layoutIndex_;
    }
}
