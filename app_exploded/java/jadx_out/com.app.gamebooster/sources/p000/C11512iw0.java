package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: iw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11512iw0 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int COUNT_OF_LAST_SHOWN_CAMPAIGNS_FIELD_NUMBER = 5;
    private static final C11512iw0 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    public static final int MODULES_FIELD_NUMBER = 9;
    public static final int NATIVE_CONFIGURATION_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int REQUEST_URL_OVERRIDES_FIELD_NUMBER = 8;
    public static final int SCAR_ELIGIBLE_FORMATS_FIELD_NUMBER = 7;
    public static final int SCAR_PLACEMENTS_FIELD_NUMBER = 6;
    public static final int TRIGGER_INITIALIZATION_COMPLETED_REQUEST_FIELD_NUMBER = 4;
    public static final int UNIVERSAL_REQUEST_URL_FIELD_NUMBER = 2;
    private static final InterfaceC11192gy0 scarEligibleFormats_converter_ = new C8364wN(26);
    private int bitField0_;
    private int countOfLastShownCampaigns_;
    private L10 error_;
    private C11051g51 nativeConfiguration_;
    private int scarEligibleFormatsMemoizedSerializedSize;
    private boolean triggerInitializationCompletedRequest_;
    private QV0 scarPlacements_ = QV0.f12502b;
    private String universalRequestUrl_ = "";
    private InterfaceC11029fy0 scarEligibleFormats_ = AbstractC3086e.emptyIntList();
    private InterfaceC11844ky0 requestUrlOverrides_ = AbstractC3086e.emptyProtobufList();
    private InterfaceC11844ky0 modules_ = AbstractC3086e.emptyProtobufList();

    static {
        C11512iw0 c11512iw0 = new C11512iw0();
        DEFAULT_INSTANCE = c11512iw0;
        AbstractC3086e.registerDefaultInstance(C11512iw0.class, c11512iw0);
    }

    /* renamed from: e */
    public static C11512iw0 m31347e() {
        return DEFAULT_INSTANCE;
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0001\u0003\u0000\u0001ဉ\u0000\u0002ለ\u0001\u0003ဉ\u0002\u0004\u0007\u0005\u0004\u00062\u0007,\b\u001b\t\u001b", new Object[]{"bitField0_", "nativeConfiguration_", "universalRequestUrl_", "error_", "triggerInitializationCompletedRequest_", "countOfLastShownCampaigns_", "scarPlacements_", AbstractC11349hw0.f46709a, "scarEligibleFormats_", "requestUrlOverrides_", C12001lw0.class, "modules_", A11.class});
            case 3:
                return new C11512iw0();
            case 4:
                return new C1929b5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C11512iw0.class) {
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
    public final L10 m31348f() {
        L10 l10 = this.error_;
        return l10 == null ? L10.m4232f() : l10;
    }

    /* renamed from: g */
    public final InterfaceC11844ky0 m31349g() {
        return this.modules_;
    }

    /* renamed from: h */
    public final C11051g51 m31350h() {
        C11051g51 c11051g51 = this.nativeConfiguration_;
        return c11051g51 == null ? C11051g51.m29706u() : c11051g51;
    }

    /* renamed from: i */
    public final InterfaceC11844ky0 m31351i() {
        return this.requestUrlOverrides_;
    }

    /* renamed from: j */
    public final boolean m31352j() {
        return this.triggerInitializationCompletedRequest_;
    }

    /* renamed from: k */
    public final String m31353k() {
        return this.universalRequestUrl_;
    }

    /* renamed from: l */
    public final boolean m31354l() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: m */
    public final boolean m31355m() {
        return (this.bitField0_ & 2) != 0;
    }
}
