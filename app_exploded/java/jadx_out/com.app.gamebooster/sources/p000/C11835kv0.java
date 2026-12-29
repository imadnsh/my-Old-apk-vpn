package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: kv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11835kv0 extends Q01 {

    /* renamed from: kv0$a */
    public static final class C7567a {
        public /* synthetic */ C7567a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7567a() {
        }
    }

    /* renamed from: kv0$b */
    public static final class C7568b extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7568b f51237i = new C7568b();

        public C7568b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 10;
        }
    }

    /* renamed from: kv0$c */
    public static final class C7569c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7569c f51238i = new C7569c();

        public C7569c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 1440;
        }
    }

    /* renamed from: kv0$d */
    public static final class C7570d extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7570d f51239i = new C7570d();

        public C7570d() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 1440;
        }
    }

    /* renamed from: kv0$e */
    public static final class C7571e extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7571e f51240i = new C7571e();

        public C7571e() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: kv0$f */
    public static final class C7572f extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7572f f51241i = new C7572f();

        public C7572f() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: kv0$g */
    public static final class C7573g extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7573g f51242i = new C7573g();

        public C7573g() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: kv0$h */
    public static final class C7574h extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C7574h f51243i = new C7574h();

        public C7574h() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return 10;
        }
    }

    static {
        new C7567a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11835kv0(Q01 q01, String str) {
        super(q01, str);
        AbstractC10379bz0.m10865q(q01, "parentModel");
        AbstractC10379bz0.m10865q(str, "parentProperty");
    }

    public final int getIamLimit() {
        return m5834g("iamLimit", C7568b.f51237i);
    }

    public final int getIndirectIAMAttributionWindow() {
        return m5834g("indirectIAMAttributionWindow", C7569c.f51238i);
    }

    public final int getIndirectNotificationAttributionWindow() {
        return m5834g("indirectNotificationAttributionWindow", C7570d.f51239i);
    }

    public final int getNotificationLimit() {
        return m5834g("notificationLimit", C7574h.f51243i);
    }

    public final boolean isDirectEnabled() {
        return m5833f("isDirectEnabled", C7571e.f51240i);
    }

    public final boolean isIndirectEnabled() {
        return m5833f("isIndirectEnabled", C7572f.f51241i);
    }

    public final boolean isUnattributedEnabled() {
        return m5833f("isUnattributedEnabled", C7573g.f51242i);
    }
}
