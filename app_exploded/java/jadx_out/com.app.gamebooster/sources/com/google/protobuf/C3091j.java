package com.google.protobuf;

import p000.AbstractC8264us;
import p000.C9258Lf0;
import p000.C9629Sb2;
import p000.EnumC9690Tf0;
import p000.InterfaceC10220b01;
import p000.InterfaceC9865Wl1;

/* renamed from: com.google.protobuf.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3091j extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C3091j DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static {
        C3091j c3091j = new C3091j();
        DEFAULT_INSTANCE = c3091j;
        AbstractC3086e.registerDefaultInstance(C3091j.class, c3091j);
    }

    /* renamed from: e */
    public static void m16807e(C3091j c3091j, long j) {
        c3091j.seconds_ = j;
    }

    /* renamed from: f */
    public static void m16808f(C3091j c3091j, int i) {
        c3091j.nanos_ = i;
    }

    /* renamed from: g */
    public static C3091j m16809g() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: i */
    public static C9629Sb2 m16810i() {
        return (C9629Sb2) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: j */
    public static C3091j m16811j(AbstractC8264us abstractC8264us) {
        return (C3091j) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 3:
                return new C3091j();
            case 4:
                return new C9629Sb2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C3091j.class) {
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

    /* renamed from: h */
    public final long m16812h() {
        return this.seconds_;
    }
}
