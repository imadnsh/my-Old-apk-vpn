package p000;

import com.ironsource.C3629T1;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* renamed from: T9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1274T9 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final InterfaceC10833en0 f14501a;

    /* renamed from: b */
    public final InterfaceC11811kn0 f14502b;

    /* renamed from: c */
    public Thread.UncaughtExceptionHandler f14503c;

    /* renamed from: d */
    public final ArrayList f14504d;

    /* renamed from: e */
    public volatile boolean f14505e;

    public C1274T9(InterfaceC10833en0 interfaceC10833en0, InterfaceC11811kn0 interfaceC11811kn0) {
        AbstractC10379bz0.m10865q(interfaceC10833en0, C3629T1.f29870h);
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        this.f14501a = interfaceC10833en0;
        this.f14502b = interfaceC11811kn0;
        this.f14504d = new ArrayList();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String message;
        AbstractC10379bz0.m10865q(thread, "thread");
        AbstractC10379bz0.m10865q(th, "throwable");
        synchronized (this.f14504d) {
            if (this.f14504d.contains(th)) {
                ((C1338U9) this.f14502b).m7282d("AndroidLogCrashHandler: ignoring duplicate throwable instance");
                return;
            }
            this.f14504d.add(th);
            if (!AbstractC13814x12.m35631y0(th.getClass().getSimpleName(), "ApplicationNotResponding", true) && ((message = th.getMessage()) == null || !AbstractC13814x12.m35631y0(message, "Application Not Responding", true))) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                C1181Rh c1181Rh = new C1181Rh();
                c1181Rh.addLast(th);
                while (!c1181Rh.isEmpty()) {
                    Throwable th2 = (Throwable) c1181Rh.removeFirst();
                    if (newSetFromMap.add(th2)) {
                        StackTraceElement[] stackTrace = th2.getStackTrace();
                        AbstractC10379bz0.m10864p(stackTrace, "getStackTrace(...)");
                        if (!R81.m6212J(stackTrace)) {
                            Throwable cause = th2.getCause();
                            if (cause != null) {
                                c1181Rh.addLast(cause);
                            }
                            Throwable[] suppressed = th2.getSuppressed();
                            AbstractC10379bz0.m10864p(suppressed, "getSuppressed(...)");
                            for (Throwable th3 : suppressed) {
                                AbstractC10379bz0.m10862n(th3);
                                c1181Rh.addLast(th3);
                            }
                        }
                    }
                }
                ((C1338U9) this.f14502b).m7279a("AndroidLogCrashHandler: crash not OneSignal-related, delegating");
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f14503c;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
            }
            ((C1338U9) this.f14502b).m7281c("AndroidLogCrashHandler: OneSignal-related crash detected, saving report");
            try {
                InterfaceC10833en0 interfaceC10833en0 = this.f14501a;
                String name = thread.getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                String name2 = th.getClass().getName();
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                ((LR0) interfaceC10833en0).m4342a(new C6553fH(name, name2, message2, C90.m1082d0(th)), EnumC11756kS0.FATAL, true);
            } catch (Throwable th4) {
                ((C1338U9) this.f14502b).m7280b("AndroidLogCrashHandler: failed to save crash report: " + th4.getMessage());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f14503c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        }
    }
}
