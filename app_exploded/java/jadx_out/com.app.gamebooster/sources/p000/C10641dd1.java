package p000;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: dd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10641dd1 implements InterfaceC9814Vn0 {

    /* renamed from: j */
    public static final /* synthetic */ int f43481j = 0;

    /* renamed from: a */
    public final InterfaceC12626pm0 f43482a;

    /* renamed from: b */
    public final InterfaceC11811kn0 f43483b;

    /* renamed from: c */
    public final int f43484c;

    /* renamed from: d */
    public final int f43485d;

    /* renamed from: e */
    public final InterfaceC1218SG f43486e;

    /* renamed from: f */
    public final C13611vo1 f43487f;

    /* renamed from: g */
    public InterfaceC11322hn0 f43488g;

    /* renamed from: h */
    public final ArrayList f43489h;

    /* renamed from: i */
    public int f43490i;

    /* renamed from: dd1$a */
    public static final class C6445a {
        public /* synthetic */ C6445a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6445a() {
        }
    }

    static {
        new C6445a(null);
    }

    public C10641dd1(InterfaceC12626pm0 interfaceC12626pm0, InterfaceC11811kn0 interfaceC11811kn0, int i, int i2, InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(interfaceC12626pm0, HandleInvocationsFromAdViewer.KEY_FLAGS);
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        this.f43482a = interfaceC12626pm0;
        this.f43483b = interfaceC11811kn0;
        this.f43484c = i;
        this.f43485d = i2;
        this.f43486e = interfaceC1218SG;
        this.f43487f = new C13611vo1();
        this.f43489h = new ArrayList();
    }

    /* renamed from: a */
    public final void m28841a(InterfaceC11322hn0 interfaceC11322hn0) {
        Object invoke;
        AbstractC10379bz0.m10865q(interfaceC11322hn0, "telemetry");
        try {
            C13611vo1 c13611vo1 = this.f43487f;
            C10804ed1 c10804ed1 = new C10804ed1(this, interfaceC11322hn0);
            synchronized (c13611vo1) {
                invoke = c10804ed1.invoke();
            }
            List list = (List) invoke;
            m28842b("remote telemetry attached, flushing " + list.size() + " queued event(s)");
            if (list.isEmpty()) {
                return;
            }
            AbstractC13263th0.m34687G(this.f43486e, null, null, new C11130gd1(list, interfaceC11322hn0, this, null), 3);
        } catch (Throwable th) {
            m28844d("failed to attach remote telemetry: " + th.getMessage());
        }
    }

    /* renamed from: b */
    public final void m28842b(String str) {
        try {
            ((C1338U9) this.f43483b).m7279a("ObservabilityEventRecorder: " + str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public final void m28843c(InterfaceC11322hn0 interfaceC11322hn0) {
        AbstractC10379bz0.m10865q(interfaceC11322hn0, "telemetry");
        m28842b(((Boolean) this.f43487f.m35223a(new C10967fd1(this, interfaceC11322hn0))).booleanValue() ? "remote telemetry detached" : "ignored a detach of telemetry that is not attached");
    }

    /* renamed from: d */
    public final void m28844d(String str) {
        try {
            ((C1338U9) this.f43483b).m7282d("ObservabilityEventRecorder: " + str);
        } catch (Throwable unused) {
        }
    }

    public C10641dd1(InterfaceC12626pm0 interfaceC12626pm0, InterfaceC11811kn0 interfaceC11811kn0, int i, int i2, InterfaceC1218SG interfaceC1218SG, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC12626pm0, interfaceC11811kn0, (i3 & 4) != 0 ? 20 : i, (i3 & 8) != 0 ? 20 : i2, (i3 & 16) != 0 ? AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), AbstractC0624JU.f7176a)) : interfaceC1218SG);
    }
}
