package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: nT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7740nT extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int AD_FORMAT_FIELD_NUMBER = 13;
    public static final int AD_TYPE_FIELD_NUMBER = 10;
    public static final int CUSTOM_EVENT_TYPE_FIELD_NUMBER = 2;
    private static final C7740nT DEFAULT_INSTANCE;
    public static final int ERROR_TOKEN_FIELD_NUMBER = 16;
    public static final int EVENT_ID_FIELD_NUMBER = 7;
    public static final int EVENT_TYPE_FIELD_NUMBER = 1;
    public static final int HEADER_BIDDING_TOKEN_NUMBER_FIELD_NUMBER = 12;
    public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 8;
    public static final int INT_TAGS_FIELD_NUMBER = 6;
    public static final int IS_HEADER_BIDDING_FIELD_NUMBER = 11;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PLACEMENT_ID_FIELD_NUMBER = 9;
    public static final int REASON_DEBUG_FIELD_NUMBER = 15;
    public static final int REASON_FIELD_NUMBER = 14;
    public static final int STRING_TAGS_FIELD_NUMBER = 5;
    public static final int TAGS_FIELD_NUMBER = 17;
    public static final int TIMESTAMPS_FIELD_NUMBER = 3;
    public static final int TIME_VALUE_FIELD_NUMBER = 4;
    private int adFormat_;
    private int adType_;
    private int bitField0_;
    private String customEventType_;
    private AbstractC8264us errorToken_;
    private int eventId_;
    private int eventType_;
    private int headerBiddingTokenNumber_;
    private AbstractC8264us impressionOpportunityId_;
    private QV0 intTags_;
    private boolean isHeaderBidding_;
    private String placementId_;
    private String reasonDebug_;
    private String reason_;
    private QV0 stringTags_;
    private InterfaceC11844ky0 tags_;
    private double timeValue_;
    private C9737Ub2 timestamps_;

    static {
        C7740nT c7740nT = new C7740nT();
        DEFAULT_INSTANCE = c7740nT;
        AbstractC3086e.registerDefaultInstance(C7740nT.class, c7740nT);
    }

    public C7740nT() {
        QV0 qv0 = QV0.f12502b;
        this.stringTags_ = qv0;
        this.intTags_ = qv0;
        this.customEventType_ = "";
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this.impressionOpportunityId_ = c8065rs;
        this.placementId_ = "";
        this.reason_ = "";
        this.reasonDebug_ = "";
        this.errorToken_ = c8065rs;
        this.tags_ = AbstractC3086e.emptyProtobufList();
    }

    /* renamed from: e */
    public static void m32705e(C7740nT c7740nT, EnumC7960qT enumC7960qT) {
        c7740nT.getClass();
        c7740nT.eventType_ = enumC7960qT.getNumber();
    }

    /* renamed from: f */
    public static void m32706f(C7740nT c7740nT, String str) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 1;
        c7740nT.customEventType_ = str;
    }

    /* renamed from: g */
    public static void m32707g(C7740nT c7740nT, C9737Ub2 c9737Ub2) {
        c7740nT.getClass();
        c7740nT.timestamps_ = c9737Ub2;
        c7740nT.bitField0_ |= 2;
    }

    /* renamed from: h */
    public static void m32708h(C7740nT c7740nT, double d) {
        c7740nT.bitField0_ |= 4;
        c7740nT.timeValue_ = d;
    }

    /* renamed from: i */
    public static QV0 m32709i(C7740nT c7740nT) {
        QV0 qv0 = c7740nT.stringTags_;
        if (!qv0.f12503a) {
            c7740nT.stringTags_ = qv0.m6048c();
        }
        return c7740nT.stringTags_;
    }

    /* renamed from: j */
    public static void m32710j(C7740nT c7740nT, int i) {
        c7740nT.eventId_ = i;
    }

    /* renamed from: k */
    public static void m32711k(C7740nT c7740nT, AbstractC8264us abstractC8264us) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 8;
        c7740nT.impressionOpportunityId_ = abstractC8264us;
    }

    /* renamed from: l */
    public static void m32712l(C7740nT c7740nT, String str) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 16;
        c7740nT.placementId_ = str;
    }

    /* renamed from: m */
    public static void m32713m(C7740nT c7740nT, EnumC7472jT enumC7472jT) {
        c7740nT.getClass();
        c7740nT.adType_ = enumC7472jT.getNumber();
        c7740nT.bitField0_ |= 32;
    }

    /* renamed from: n */
    public static void m32714n(C7740nT c7740nT, boolean z) {
        c7740nT.bitField0_ |= 64;
        c7740nT.isHeaderBidding_ = z;
    }

    /* renamed from: o */
    public static void m32715o(C7740nT c7740nT, int i) {
        c7740nT.bitField0_ |= 128;
        c7740nT.headerBiddingTokenNumber_ = i;
    }

    /* renamed from: p */
    public static void m32716p(C7740nT c7740nT, String str) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 512;
        c7740nT.reason_ = str;
    }

    /* renamed from: q */
    public static void m32717q(C7740nT c7740nT, String str) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 1024;
        c7740nT.reasonDebug_ = str;
    }

    /* renamed from: r */
    public static void m32718r(C7740nT c7740nT, AbstractC8264us abstractC8264us) {
        c7740nT.getClass();
        c7740nT.bitField0_ |= 2048;
        c7740nT.errorToken_ = abstractC8264us;
    }

    /* renamed from: s */
    public static void m32719s(C7740nT c7740nT, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c7740nT.tags_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c7740nT.tags_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c7740nT.tags_);
    }

    /* renamed from: x */
    public static C7537kT m32720x() {
        return (C7537kT) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0001\u0001\u0011\u0011\u0002\u0001\u0000\u0001\f\u0002ለ\u0000\u0003ဉ\u0001\u0004က\u0002\u00052\u00062\u0007\u0004\bည\u0003\tለ\u0004\nဌ\u0005\u000bဇ\u0006\fင\u0007\rဌ\b\u000eለ\t\u000fለ\n\u0010ည\u000b\u0011\u001b", new Object[]{"bitField0_", "eventType_", "customEventType_", "timestamps_", "timeValue_", "stringTags_", AbstractC7677mT.f52481a, "intTags_", AbstractC7610lT.f51582a, "eventId_", "impressionOpportunityId_", "placementId_", "adType_", "isHeaderBidding_", "headerBiddingTokenNumber_", "adFormat_", "reason_", "reasonDebug_", "errorToken_", "tags_", C8103sT.class});
            case 3:
                return new C7740nT();
            case 4:
                return new C7537kT(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C7740nT.class) {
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

    /* renamed from: t */
    public final EnumC7960qT m32721t() {
        EnumC7960qT m33536a = EnumC7960qT.m33536a(this.eventType_);
        return m33536a == null ? EnumC7960qT.UNRECOGNIZED : m33536a;
    }

    /* renamed from: u */
    public final String m32722u() {
        return this.placementId_;
    }

    /* renamed from: v */
    public final Map m32723v() {
        return Collections.unmodifiableMap(this.stringTags_);
    }

    /* renamed from: w */
    public final List m32724w() {
        return this.tags_;
    }
}
