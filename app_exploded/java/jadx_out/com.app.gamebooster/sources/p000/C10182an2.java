package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimedValueQueue;

/* renamed from: an2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10182an2 {

    /* renamed from: a */
    public final C8353wC f20333a;

    /* renamed from: b */
    public final Vm2 f20334b;

    /* renamed from: g */
    public VideoSize f20339g;

    /* renamed from: i */
    public long f20341i;

    /* renamed from: c */
    public final C0098BU f20335c = new C0098BU();

    /* renamed from: d */
    public final TimedValueQueue f20336d = new TimedValueQueue();

    /* renamed from: e */
    public final TimedValueQueue f20337e = new TimedValueQueue();

    /* renamed from: f */
    public final LongArrayQueue f20338f = new LongArrayQueue();

    /* renamed from: h */
    public VideoSize f20340h = VideoSize.UNKNOWN;

    /* renamed from: j */
    public long f20342j = C1848C.TIME_UNSET;

    public C10182an2(C8353wC c8353wC, Vm2 vm2) {
        this.f20333a = c8353wC;
        this.f20334b = vm2;
    }

    /* renamed from: a */
    public final void m9367a() {
        this.f20338f.clear();
        this.f20342j = C1848C.TIME_UNSET;
        TimedValueQueue timedValueQueue = this.f20337e;
        if (timedValueQueue.size() > 0) {
            Assertions.checkArgument(timedValueQueue.size() > 0);
            while (timedValueQueue.size() > 1) {
                timedValueQueue.pollFirst();
            }
            Long l = (Long) Assertions.checkNotNull(timedValueQueue.pollFirst());
            l.getClass();
            timedValueQueue.add(0L, l);
        }
        VideoSize videoSize = this.f20339g;
        TimedValueQueue timedValueQueue2 = this.f20336d;
        if (videoSize != null) {
            timedValueQueue2.clear();
        } else if (timedValueQueue2.size() > 0) {
            Assertions.checkArgument(timedValueQueue2.size() > 0);
            while (timedValueQueue2.size() > 1) {
                timedValueQueue2.pollFirst();
            }
            this.f20339g = (VideoSize) Assertions.checkNotNull(timedValueQueue2.pollFirst());
        }
    }
}
