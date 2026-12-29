package p000;

import android.os.Looper;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import java.util.concurrent.TimeoutException;

/* renamed from: xp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13940xp1 {

    /* renamed from: a */
    public final InterfaceC13777wp1 f60646a;

    /* renamed from: b */
    public final InterfaceC13614vp1 f60647b;

    /* renamed from: c */
    public final Clock f60648c;

    /* renamed from: d */
    public final Timeline f60649d;

    /* renamed from: e */
    public int f60650e;

    /* renamed from: f */
    public Object f60651f;

    /* renamed from: g */
    public final Looper f60652g;

    /* renamed from: h */
    public final int f60653h;

    /* renamed from: i */
    public boolean f60654i;

    /* renamed from: j */
    public boolean f60655j;

    /* renamed from: k */
    public boolean f60656k;

    public C13940xp1(InterfaceC13614vp1 interfaceC13614vp1, InterfaceC13777wp1 interfaceC13777wp1, Timeline timeline, int i, Clock clock, Looper looper) {
        this.f60647b = interfaceC13614vp1;
        this.f60646a = interfaceC13777wp1;
        this.f60649d = timeline;
        this.f60652g = looper;
        this.f60648c = clock;
        this.f60653h = i;
    }

    /* renamed from: a */
    public final synchronized void m35870a(long j) {
        boolean z;
        Assertions.checkState(this.f60654i);
        Assertions.checkState(this.f60652g.getThread() != Thread.currentThread());
        long elapsedRealtime = this.f60648c.elapsedRealtime() + j;
        while (true) {
            z = this.f60656k;
            if (z || j <= 0) {
                break;
            }
            this.f60648c.onThreadBlocked();
            wait(j);
            j = elapsedRealtime - this.f60648c.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    /* renamed from: b */
    public final synchronized void m35871b(boolean z) {
        this.f60655j = z | this.f60655j;
        this.f60656k = true;
        notifyAll();
    }

    /* renamed from: c */
    public final void m35872c() {
        Assertions.checkState(!this.f60654i);
        Assertions.checkArgument(true);
        this.f60654i = true;
        this.f60647b.sendMessage(this);
    }

    /* renamed from: d */
    public final void m35873d(Object obj) {
        Assertions.checkState(!this.f60654i);
        this.f60651f = obj;
    }

    /* renamed from: e */
    public final void m35874e(int i) {
        Assertions.checkState(!this.f60654i);
        this.f60650e = i;
    }
}
