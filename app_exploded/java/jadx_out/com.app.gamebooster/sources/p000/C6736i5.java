package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.Collections;
import java.util.Map;

/* renamed from: i5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6736i5 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_FORMAT_FIELD_NUMBER = 5;
    public static final int CONFIGURATION_TOKEN_FIELD_NUMBER = 1;
    private static final C6736i5 DEFAULT_INSTANCE;
    public static final int EXTRAS_FIELD_NUMBER = 7;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 4;
    public static final int MEDIATION_AD_UNIT_ID_FIELD_NUMBER = 6;
    public static final int MEDIATION_INFO_FIELD_NUMBER = 8;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 2;
    public static final int WEBVIEW_VERSION_FIELD_NUMBER = 9;
    private int adFormat_;
    private int bitField0_;
    private AbstractC8264us configurationToken_;
    private QV0 extras_ = QV0.f12502b;
    private AbstractC8264us impressionOpportunityId_;
    private String mediationAdUnitId_;
    private MY0 mediationInfo_;
    private String placementId_;
    private int webviewVersion_;

    static {
        C6736i5 c6736i5 = new C6736i5();
        DEFAULT_INSTANCE = c6736i5;
        AbstractC3086e.registerDefaultInstance(C6736i5.class, c6736i5);
    }

    public C6736i5() {
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.configurationToken_ = c8065rs;
        this.placementId_ = "";
        this.impressionOpportunityId_ = c8065rs;
        this.mediationAdUnitId_ = "";
    }

    /* renamed from: e */
    public static void m30180e(C6736i5 c6736i5, AbstractC8264us abstractC8264us) {
        c6736i5.getClass();
        c6736i5.configurationToken_ = abstractC8264us;
    }

    /* renamed from: f */
    public static void m30181f(C6736i5 c6736i5, EnumC6473e5 enumC6473e5) {
        c6736i5.getClass();
        c6736i5.adFormat_ = enumC6473e5.getNumber();
        c6736i5.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static void m30182g(C6736i5 c6736i5, String str) {
        c6736i5.getClass();
        str.getClass();
        c6736i5.bitField0_ |= 4;
        c6736i5.mediationAdUnitId_ = str;
    }

    /* renamed from: h */
    public static QV0 m30183h(C6736i5 c6736i5) {
        QV0 qv0 = c6736i5.extras_;
        if (!qv0.f12503a) {
            c6736i5.extras_ = qv0.m6048c();
        }
        return c6736i5.extras_;
    }

    /* renamed from: i */
    public static void m30184i(C6736i5 c6736i5, MY0 my0) {
        c6736i5.getClass();
        c6736i5.mediationInfo_ = my0;
        c6736i5.bitField0_ |= 8;
    }

    /* renamed from: j */
    public static void m30185j(C6736i5 c6736i5, String str) {
        c6736i5.getClass();
        c6736i5.placementId_ = str;
    }

    /* renamed from: k */
    public static void m30186k(C6736i5 c6736i5, AbstractC8264us abstractC8264us) {
        c6736i5.getClass();
        c6736i5.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: n */
    public static C6605g5 m30187n() {
        return (C6605g5) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\t\b\u0001\u0000\u0000\u0001\n\u0002Ȉ\u0004\n\u0005ဌ\u0001\u0006ለ\u0002\u00072\bဉ\u0003\tင\u0000", new Object[]{"bitField0_", "configurationToken_", "placementId_", "impressionOpportunityId_", "adFormat_", "mediationAdUnitId_", "extras_", AbstractC6671h5.f46036a, "mediationInfo_", "webviewVersion_"});
            case 3:
                return new C6736i5();
            case 4:
                return new C6605g5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C6736i5.class) {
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

    /* renamed from: l */
    public final Map m30188l() {
        return Collections.unmodifiableMap(this.extras_);
    }

    /* renamed from: m */
    public final String m30189m() {
        return this.mediationAdUnitId_;
    }
}
