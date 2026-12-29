package p000;

import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LR0 implements InterfaceC10833en0 {

    /* renamed from: a */
    public final InterfaceC11485in0 f8685a;

    /* renamed from: b */
    public final InterfaceC11811kn0 f8686b;

    /* renamed from: LR0$a */
    public static final class C0767a {
        public /* synthetic */ C0767a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0767a() {
        }
    }

    static {
        new C0767a(null);
    }

    public LR0(InterfaceC11485in0 interfaceC11485in0, InterfaceC11811kn0 interfaceC11811kn0) {
        AbstractC10379bz0.m10865q(interfaceC11485in0, "crashTelemetry");
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        this.f8685a = interfaceC11485in0;
        this.f8686b = interfaceC11811kn0;
    }

    /* renamed from: a */
    public final void m4342a(C6553fH c6553fH, EnumC11756kS0 enumC11756kS0, boolean z) {
        String str = z ? "crash report" : "non-fatal report";
        StringBuilder m4597n = AbstractC0804Lz.m4597n("LogCrashReporter: saving ", str, " for ");
        String str2 = c6553fH.f44859b;
        String str3 = c6553fH.f44860c;
        m4597n.append(str2);
        String sb = m4597n.toString();
        InterfaceC11811kn0 interfaceC11811kn0 = this.f8686b;
        C1338U9 c1338u9 = (C1338U9) interfaceC11811kn0;
        c1338u9.m7281c(sb);
        try {
            AbstractC13263th0.m34699T(C12505p00.f54523a, new MR0(this, new C11430iS0(enumC11756kS0, AbstractC13814x12.m35599K0(str3) ? str2 : str3, AbstractC10949fW0.m29437j0(new Pair("exception.message", str3), new Pair("exception.stacktrace", c6553fH.f44861d), new Pair("exception.type", str2), new Pair("ossdk.exception.thread.name", c6553fH.f44858a)), AbstractC11112gW0.m29787f0(new Pair("ossdk.crash.fatal", Boolean.valueOf(z))), null, 16, null), null));
            ((C1338U9) interfaceC11811kn0).m7281c("LogCrashReporter: " + str + " saved and flushed");
        } catch (Exception e) {
            StringBuilder m4597n2 = AbstractC0804Lz.m4597n("LogCrashReporter: failed to save ", str, ": ");
            m4597n2.append(e.getMessage());
            c1338u9.m7280b(m4597n2.toString());
            throw e;
        }
    }
}
