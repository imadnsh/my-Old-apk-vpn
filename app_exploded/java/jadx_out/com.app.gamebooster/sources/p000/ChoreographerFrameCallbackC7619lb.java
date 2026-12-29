package p000;

import android.view.Choreographer;
import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;
import kotlin.jvm.functions.Function1;

/* renamed from: lb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ChoreographerFrameCallbackC7619lb implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final /* synthetic */ int f51657a = 1;

    /* renamed from: b */
    public Object f51658b;

    /* renamed from: c */
    public final /* synthetic */ Object f51659c;

    public ChoreographerFrameCallbackC7619lb(C7770nu c7770nu, C7685mb c7685mb, Function1 function1) {
        this.f51658b = c7770nu;
        this.f51659c = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object m34972o;
        HA0 ha0;
        switch (this.f51657a) {
            case 0:
                C7770nu c7770nu = (C7770nu) this.f51658b;
                try {
                    m34972o = ((Function1) this.f51659c).invoke(Long.valueOf(j));
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                c7770nu.resumeWith(m34972o);
                return;
            default:
                if (!((JavaTimerManager) this.f51659c).f26793h.get() || ((JavaTimerManager) this.f51659c).f26794i.get()) {
                    long j2 = j / PlaybackException.CUSTOM_ERROR_CODE_BASE;
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.f51659c;
                    synchronized (javaTimerManager.f26790e) {
                        while (!javaTimerManager.f26801p.isEmpty()) {
                            try {
                                Object peek = javaTimerManager.f26801p.peek();
                                AbstractC10379bz0.m10862n(peek);
                                if (((HA0) peek).f5541b < j2 && (ha0 = (HA0) javaTimerManager.f26801p.poll()) != null) {
                                    if (((WritableArray) this.f51658b) == null) {
                                        this.f51658b = Arguments.createArray();
                                    }
                                    WritableArray writableArray = (WritableArray) this.f51658b;
                                    if (writableArray != null) {
                                        writableArray.pushInt(ha0.f5540a);
                                    }
                                    if (ha0.f5543d) {
                                        ha0.f5541b = ha0.f5542c + j2;
                                        javaTimerManager.f26801p.add(ha0);
                                    } else {
                                        javaTimerManager.f26792g.remove(ha0.f5540a);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    WritableArray writableArray2 = (WritableArray) this.f51658b;
                    if (writableArray2 != null) {
                        ((JavaTimerManager) this.f51659c).f26787b.callTimers(writableArray2);
                        this.f51658b = null;
                    }
                    ((JavaTimerManager) this.f51659c).f26788c.m8776b(EnumC9945Xy1.f18157d, this);
                    return;
                }
                return;
        }
    }

    public ChoreographerFrameCallbackC7619lb(JavaTimerManager javaTimerManager) {
        this.f51659c = javaTimerManager;
    }
}
