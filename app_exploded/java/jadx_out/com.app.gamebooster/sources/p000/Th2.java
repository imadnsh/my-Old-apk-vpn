package p000;

import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.common.C1848C;
import com.facebook.react.bridge.ReactApplicationContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Th2 extends AbstractChoreographerFrameCallbackC9804Vi0 {

    /* renamed from: a */
    public final int f14923a;

    /* renamed from: b */
    public final /* synthetic */ C10820ei2 f14924b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Th2(C10820ei2 c10820ei2, ReactApplicationContext reactApplicationContext, int i) {
        super(reactApplicationContext);
        this.f14924b = c10820ei2;
        this.f14923a = i;
    }

    /* renamed from: a */
    public final void m7069a(long j) {
        InterfaceC10167ai2 interfaceC10167ai2;
        while (16 - ((System.nanoTime() - j) / C1848C.MICROS_PER_SECOND) >= this.f14923a) {
            synchronized (this.f14924b.f44315d) {
                try {
                    if (this.f14924b.f44321j.isEmpty()) {
                        return;
                    } else {
                        interfaceC10167ai2 = (InterfaceC10167ai2) this.f14924b.f44321j.pollFirst();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                long uptimeMillis = SystemClock.uptimeMillis();
                interfaceC10167ai2.execute();
                C10820ei2 c10820ei2 = this.f14924b;
                c10820ei2.f44326o = (SystemClock.uptimeMillis() - uptimeMillis) + c10820ei2.f44326o;
            } catch (Exception e) {
                this.f14924b.f44324m = true;
                throw e;
            }
        }
    }

    @Override // p000.AbstractChoreographerFrameCallbackC9804Vi0
    public final void doFrameGuarded(long j) {
        C10820ei2 c10820ei2 = this.f14924b;
        if (c10820ei2.f44324m) {
            AbstractC13498v50.m35073s("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        AbstractC13263th0.m34717h("dispatchNonBatchedUIOperations");
        try {
            m7069a(j);
            Trace.endSection();
            c10820ei2.m29180c();
            C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
            if (c9999Yy1 == null) {
                throw new IllegalStateException("ReactChoreographer needs to be initialized.");
            }
            c9999Yy1.m8776b(EnumC9945Xy1.f18155b, this);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
