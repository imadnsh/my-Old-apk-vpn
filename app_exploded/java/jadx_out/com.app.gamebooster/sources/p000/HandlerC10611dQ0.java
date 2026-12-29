package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: dQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HandlerC10611dQ0 extends Handler implements Runnable {

    /* renamed from: a */
    public final int f43352a;

    /* renamed from: b */
    public final InterfaceC10774eQ0 f43353b;

    /* renamed from: c */
    public final long f43354c;

    /* renamed from: d */
    public InterfaceC10447cQ0 f43355d;

    /* renamed from: e */
    public IOException f43356e;

    /* renamed from: f */
    public int f43357f;

    /* renamed from: g */
    public Thread f43358g;

    /* renamed from: h */
    public boolean f43359h;

    /* renamed from: i */
    public volatile boolean f43360i;

    /* renamed from: j */
    public final /* synthetic */ C0495HS f43361j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC10611dQ0(C0495HS c0495hs, Looper looper, InterfaceC10774eQ0 interfaceC10774eQ0, InterfaceC10447cQ0 interfaceC10447cQ0, int i, long j) {
        super(looper);
        this.f43361j = c0495hs;
        this.f43353b = interfaceC10774eQ0;
        this.f43355d = interfaceC10447cQ0;
        this.f43352a = i;
        this.f43354c = j;
    }

    /* renamed from: a */
    public final void m28818a(boolean z) {
        this.f43360i = z;
        this.f43356e = null;
        if (hasMessages(1)) {
            this.f43359h = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f43359h = true;
                    this.f43353b.mo8282a();
                    Thread thread = this.f43358g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.f43361j.f5794b = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ((InterfaceC10447cQ0) Assertions.checkNotNull(this.f43355d)).mo4484a(this.f43353b, elapsedRealtime, elapsedRealtime - this.f43354c, true);
            this.f43355d = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f43360i) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            this.f43356e = null;
            C0495HS c0495hs = this.f43361j;
            ((ExecutorService) c0495hs.f5793a).execute((Runnable) Assertions.checkNotNull((HandlerC10611dQ0) c0495hs.f5794b));
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.f43361j.f5794b = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.f43354c;
        InterfaceC10447cQ0 interfaceC10447cQ0 = (InterfaceC10447cQ0) Assertions.checkNotNull(this.f43355d);
        if (this.f43359h) {
            interfaceC10447cQ0.mo4484a(this.f43353b, elapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                interfaceC10447cQ0.mo4486e(this.f43353b, elapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                Log.m10129e("LoadTask", "Unexpected exception handling load completed", e);
                this.f43361j.f5795c = new Loader$UnexpectedLoaderException(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f43356e = iOException;
        int i3 = this.f43357f + 1;
        this.f43357f = i3;
        XP0 mo4494s = interfaceC10447cQ0.mo4494s(this.f43353b, elapsedRealtime, j, iOException, i3);
        int i4 = mo4494s.f17643a;
        if (i4 == 3) {
            this.f43361j.f5795c = this.f43356e;
            return;
        }
        if (i4 != 2) {
            if (i4 == 1) {
                this.f43357f = 1;
            }
            long j2 = mo4494s.f17644b;
            if (j2 == C1848C.TIME_UNSET) {
                j2 = Math.min((this.f43357f - 1) * 1000, 5000);
            }
            C0495HS c0495hs2 = this.f43361j;
            Assertions.checkState(((HandlerC10611dQ0) c0495hs2.f5794b) == null);
            c0495hs2.f5794b = this;
            if (j2 > 0) {
                sendEmptyMessageDelayed(1, j2);
            } else {
                this.f43356e = null;
                ((ExecutorService) c0495hs2.f5793a).execute((Runnable) Assertions.checkNotNull(this));
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.f43359h;
                this.f43358g = Thread.currentThread();
            }
            if (!z) {
                TraceUtil.beginSection("load:".concat(this.f43353b.getClass().getSimpleName()));
                try {
                    this.f43353b.load();
                    TraceUtil.endSection();
                } catch (Throwable th) {
                    TraceUtil.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f43358g = null;
                Thread.interrupted();
            }
            if (this.f43360i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.f43360i) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.f43360i) {
                return;
            }
            Log.m10129e("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new Loader$UnexpectedLoaderException(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.f43360i) {
                return;
            }
            Log.m10129e("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new Loader$UnexpectedLoaderException(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.f43360i) {
                Log.m10129e("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
