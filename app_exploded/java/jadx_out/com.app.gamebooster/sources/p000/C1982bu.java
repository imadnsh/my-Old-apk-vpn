package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: bu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1982bu extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C1982bu DEFAULT_INSTANCE;
    public static final int LOADED_CAMPAIGNS_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int SHOWN_CAMPAIGNS_FIELD_NUMBER = 2;
    private InterfaceC11844ky0 loadedCampaigns_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11844ky0 shownCampaigns_ = AbstractC3086e.emptyProtobufList();

    static {
        C1982bu c1982bu = new C1982bu();
        DEFAULT_INSTANCE = c1982bu;
        AbstractC3086e.registerDefaultInstance(C1982bu.class, c1982bu);
    }

    /* renamed from: e */
    public static void m10758e(C1982bu c1982bu, ArrayList arrayList) {
        InterfaceC11844ky0 interfaceC11844ky0 = c1982bu.loadedCampaigns_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c1982bu.loadedCampaigns_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll((Iterable) arrayList, (List) c1982bu.loadedCampaigns_);
    }

    /* renamed from: f */
    public static void m10759f(C1982bu c1982bu, ArrayList arrayList) {
        InterfaceC11844ky0 interfaceC11844ky0 = c1982bu.shownCampaigns_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c1982bu.shownCampaigns_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll((Iterable) arrayList, (List) c1982bu.shownCampaigns_);
    }

    /* renamed from: i */
    public static C1917au m10760i() {
        return (C1917au) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"loadedCampaigns_", C1715Zt.class, "shownCampaigns_", C1715Zt.class});
            case 3:
                return new C1982bu();
            case 4:
                return new C1917au(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C1982bu.class) {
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

    /* renamed from: g */
    public final List m10761g() {
        return this.loadedCampaigns_;
    }

    /* renamed from: h */
    public final List m10762h() {
        return this.shownCampaigns_;
    }
}
