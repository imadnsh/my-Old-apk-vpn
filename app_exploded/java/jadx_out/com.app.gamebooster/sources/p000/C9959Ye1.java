package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ye1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9959Ye1 implements InterfaceC11159gn0 {

    /* renamed from: a */
    public final InterfaceC11811kn0 f18737a;

    /* renamed from: b */
    public final InterfaceC13254te0 f18738b;

    /* renamed from: Ye1$a */
    public static final class C1632a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C1632a f18739i = new C1632a();

        public C1632a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.FALSE;
        }
    }

    /* renamed from: Ye1$b */
    public static final class C1633b {
        public /* synthetic */ C1633b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1633b() {
        }
    }

    static {
        new C1633b(null);
    }

    public C9959Ye1(InterfaceC11811kn0 interfaceC11811kn0, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "isDiagnosticsEnabled");
        this.f18737a = interfaceC11811kn0;
        this.f18738b = interfaceC13254te0;
    }

    public /* synthetic */ C9959Ye1(InterfaceC11811kn0 interfaceC11811kn0, InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC11811kn0, (i & 2) != 0 ? C1632a.f18739i : interfaceC13254te0);
    }
}
