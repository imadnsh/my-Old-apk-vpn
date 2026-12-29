package p000;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: F6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0334F6 extends AbstractC1137R0 {

    /* renamed from: c */
    public static final AbstractC11621je0 f3989c;

    /* renamed from: d */
    public static final C14190zM0 f3990d = new C14190zM0(AbstractC0334F6.class);

    /* renamed from: a */
    public volatile Set f3991a;

    /* renamed from: b */
    public volatile int f3992b;

    static {
        Throwable th;
        AbstractC11621je0 c0270e6;
        try {
            c0270e6 = new C0206D6(AtomicReferenceFieldUpdater.newUpdater(AbstractC0334F6.class, Set.class, "a"), AtomicIntegerFieldUpdater.newUpdater(AbstractC0334F6.class, FutureC5932b.f41786b));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c0270e6 = new C0270E6();
        }
        f3989c = c0270e6;
        if (th != null) {
            f3990d.m36307a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
