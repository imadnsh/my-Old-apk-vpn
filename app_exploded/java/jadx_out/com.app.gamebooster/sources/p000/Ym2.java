package p000;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ym2 implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: e */
    public static final Ym2 f18812e = new Ym2();

    /* renamed from: a */
    public volatile long f18813a = C1848C.TIME_UNSET;

    /* renamed from: b */
    public final Handler f18814b;

    /* renamed from: c */
    public Choreographer f18815c;

    /* renamed from: d */
    public int f18816d;

    public Ym2() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Handler createHandler = Util.createHandler(handlerThread.getLooper(), this);
        this.f18814b = createHandler;
        createHandler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f18813a = j;
        ((Choreographer) Assertions.checkNotNull(this.f18815c)).postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            try {
                this.f18815c = Choreographer.getInstance();
            } catch (RuntimeException e) {
                Log.m10133w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
            return true;
        }
        if (i == 2) {
            Choreographer choreographer = this.f18815c;
            if (choreographer != null) {
                int i2 = this.f18816d + 1;
                this.f18816d = i2;
                if (i2 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        Choreographer choreographer2 = this.f18815c;
        if (choreographer2 != null) {
            int i3 = this.f18816d - 1;
            this.f18816d = i3;
            if (i3 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f18813a = C1848C.TIME_UNSET;
            }
        }
        return true;
    }
}
