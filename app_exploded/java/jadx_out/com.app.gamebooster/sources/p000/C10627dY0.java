package p000;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;

/* renamed from: dY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10627dY0 implements Handler.Callback {

    /* renamed from: a */
    public final Handler f43428a;

    /* renamed from: b */
    public final /* synthetic */ C10790eY0 f43429b;

    public C10627dY0(C10790eY0 c10790eY0, JX0 jx0) {
        this.f43429b = c10790eY0;
        Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
        this.f43428a = createHandlerForCurrentLooper;
        jx0.mo3810f(this, createHandlerForCurrentLooper);
    }

    /* renamed from: a */
    public final void m28826a(long j) {
        Surface surface;
        C10790eY0 c10790eY0 = this.f43429b;
        if (this != c10790eY0.f44214i1 || c10790eY0.f15497K == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            c10790eY0.f15543x0 = true;
            return;
        }
        try {
            c10790eY0.m7352t0(j);
            c10790eY0.m29147z0(c10790eY0.f44209d1);
            c10790eY0.f15547z0.f6334e++;
            Vm2 vm2 = c10790eY0.f44189J0;
            boolean z = vm2.f16476d != 3;
            vm2.f16476d = 3;
            vm2.f16478f = Util.msToUs(vm2.f16483k.elapsedRealtime());
            if (z && (surface = c10790eY0.f44197R0) != null) {
                C11250hJ1 c11250hJ1 = c10790eY0.f44186G0;
                Handler handler = (Handler) c11250hJ1.f46215a;
                if (handler != null) {
                    handler.post(new RunnableC10508cn2(c11250hJ1, surface, SystemClock.elapsedRealtime(), 0));
                }
                c10790eY0.f44200U0 = true;
            }
            c10790eY0.mo7339b0(j);
        } catch (ExoPlaybackException e) {
            c10790eY0.f15545y0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        m28826a(Util.toLong(message.arg1, message.arg2));
        return true;
    }
}
