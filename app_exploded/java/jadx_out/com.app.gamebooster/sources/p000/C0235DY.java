package p000;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: DY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C0235DY implements InterfaceC12463om0 {

    /* renamed from: a */
    public final C13139su0 f2718a;

    /* renamed from: b */
    public final InterfaceC10349bp0 f2719b;

    /* renamed from: c */
    public final F20 f2720c;

    /* renamed from: d */
    public final ArrayList f2721d;

    /* renamed from: DY$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C0235DY(C13139su0 c13139su0, InterfaceC10349bp0 interfaceC10349bp0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(c13139su0, "_state");
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_session");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f2718a = c13139su0;
        this.f2719b = interfaceC10349bp0;
        this.f2720c = new F20();
        this.f2721d = new ArrayList();
    }

    /* renamed from: a */
    public static boolean m1524a(double d, double d2) {
        return Math.abs(d - d2) < 0.3d;
    }
}
