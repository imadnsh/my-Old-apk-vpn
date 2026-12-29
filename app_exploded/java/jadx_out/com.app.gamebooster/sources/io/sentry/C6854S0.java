package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7049c;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7364c;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7368g;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import org.apache.commons.p027io.IOUtils;

/* renamed from: io.sentry.S0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6854S0 implements InterfaceC6846Q, InterfaceC6869W, InterfaceC6877Y, InterfaceC6784A1, InterfaceC7354s0, InterfaceC7359t0, InterfaceC7253n2, ILogger {

    /* renamed from: a */
    public static final C6854S0 f47527a = new C6854S0();

    /* renamed from: b */
    public static final C6854S0 f47528b = new C6854S0();

    /* renamed from: c */
    public static final C6854S0 f47529c = new C6854S0();

    /* renamed from: d */
    public static final C6854S0 f47530d = new C6854S0();

    /* renamed from: e */
    public static final C6854S0 f47531e = new C6854S0();

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: A */
    public void mo30428A() {
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: C */
    public C7307w mo30429C(Boolean bool) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: D */
    public void mo30430D(C7307w c7307w) {
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: H */
    public void mo30431H(String str) {
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: I */
    public InterfaceC7428z1 getF48340m() {
        return C6887a1.f47626a;
    }

    @Override // io.sentry.InterfaceC7354s0
    /* renamed from: a */
    public void mo30594a(InterfaceC7317r0 interfaceC7317r0) {
    }

    @Override // io.sentry.InterfaceC7354s0
    /* renamed from: b */
    public C7420x1 mo30595b(C7161d3 c7161d3, List list, C6864U2 c6864u2) {
        return null;
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: c */
    public void mo30433c(boolean z) {
    }

    @Override // io.sentry.InterfaceC7354s0
    public void close() {
    }

    @Override // io.sentry.ILogger
    /* renamed from: d */
    public void mo30503d(EnumC7361t2 enumC7361t2, Throwable th, String str, Object... objArr) {
        PrintStream printStream = System.out;
        String format = String.format(str, objArr);
        String th2 = th.toString();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(enumC7361t2 + ": " + format + " \n " + th2 + IOUtils.LINE_SEPARATOR_UNIX + stringWriter.toString());
    }

    @Override // io.sentry.InterfaceC7253n2
    /* renamed from: e */
    public boolean mo30596e() {
        return false;
    }

    @Override // io.sentry.ILogger
    /* renamed from: f */
    public void mo30504f(EnumC7361t2 enumC7361t2, String str, Throwable th) {
        if (th == null) {
            mo30505i(enumC7361t2, str, new Object[0]);
            return;
        }
        PrintStream printStream = System.out;
        String format = String.format(str, th.toString());
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        printStream.println(enumC7361t2 + ": " + format + IOUtils.LINE_SEPARATOR_UNIX + stringWriter.toString());
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: g */
    public void mo30434g() {
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: h */
    public void mo30435h(C7049c c7049c) {
    }

    @Override // io.sentry.ILogger
    /* renamed from: i */
    public void mo30505i(EnumC7361t2 enumC7361t2, String str, Object... objArr) {
        System.out.println(enumC7361t2 + ": " + String.format(str, objArr));
    }

    @Override // io.sentry.InterfaceC7354s0
    public boolean isRunning() {
        return false;
    }

    @Override // io.sentry.InterfaceC6877Y
    /* renamed from: j */
    public C7307w mo30502j(C7292k c7292k, C6826L c6826l) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.ILogger
    /* renamed from: k */
    public boolean mo30506k(EnumC7361t2 enumC7361t2) {
        return true;
    }

    @Override // io.sentry.InterfaceC7359t0
    /* renamed from: l */
    public InterfaceC7368g mo30597l(SentryAndroidOptions sentryAndroidOptions, C7213c c7213c) {
        return new C7364c(sentryAndroidOptions, new C7377p(sentryAndroidOptions), sentryAndroidOptions.getTransportGate(), c7213c);
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: p */
    public C7307w mo30436p() {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7354s0
    public void start() {
    }

    @Override // io.sentry.InterfaceC6784A1
    public void stop() {
    }
}
