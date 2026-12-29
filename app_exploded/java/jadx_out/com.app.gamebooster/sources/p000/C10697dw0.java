package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.Iterator;

/* renamed from: dw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10697dw0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    private static final C10697dw0 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER;
    private static final InterfaceC11192gy0 capabilities_converter_ = new C10381bz2(25);
    private int capabilitiesMemoizedSerializedSize;
    private InterfaceC11029fy0 capabilities_ = AbstractC3086e.emptyIntList();

    static {
        C10697dw0 c10697dw0 = new C10697dw0();
        DEFAULT_INSTANCE = c10697dw0;
        AbstractC3086e.registerDefaultInstance(C10697dw0.class, c10697dw0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static void m28946e(C10697dw0 c10697dw0, Iterable iterable) {
        InterfaceC11029fy0 interfaceC11029fy0 = c10697dw0.capabilities_;
        if (!((AbstractC0937O1) interfaceC11029fy0).f10598a) {
            c10697dw0.capabilities_ = AbstractC3086e.mutableCopy(interfaceC11029fy0);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            EnumC10534cw0 enumC10534cw0 = (EnumC10534cw0) it.next();
            ((C12659px0) c10697dw0.capabilities_).m33453b(enumC10534cw0.getNumber());
        }
    }

    /* renamed from: g */
    public static C10370bw0 m28947g() {
        return (C10370bw0) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC3086e
    public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
        InterfaceC9865Wl1 interfaceC9865Wl1;
        switch (enumC9690Tf0.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001,", new Object[]{"capabilities_"});
            case 3:
                return new C10697dw0();
            case 4:
                return new C10370bw0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C10697dw0.class) {
                    try {
                        interfaceC9865Wl1 = PARSER;
                        if (interfaceC9865Wl1 == null) {
                            interfaceC9865Wl1 = new C9258Lf0();
                            PARSER = interfaceC9865Wl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9865Wl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: f */
    public final C11355hy0 m28948f() {
        return new C11355hy0(this.capabilities_, capabilities_converter_);
    }
}
