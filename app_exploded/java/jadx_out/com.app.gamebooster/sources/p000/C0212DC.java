package p000;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.SurfaceInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoGraph;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: DC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0212DC implements VideoGraph.Listener {

    /* renamed from: o */
    public static final ExecutorC0308Eh f2508o = new ExecutorC0308Eh(1);

    /* renamed from: a */
    public final Context f2509a;

    /* renamed from: b */
    public final C0145CC f2510b;

    /* renamed from: c */
    public final Vm2 f2511c;

    /* renamed from: d */
    public final C10182an2 f2512d;

    /* renamed from: e */
    public final PreviewingVideoGraph.Factory f2513e;

    /* renamed from: f */
    public final Clock f2514f;

    /* renamed from: g */
    public final CopyOnWriteArraySet f2515g;

    /* renamed from: h */
    public Format f2516h;

    /* renamed from: i */
    public Um2 f2517i;

    /* renamed from: j */
    public HandlerWrapper f2518j;

    /* renamed from: k */
    public PreviewingVideoGraph f2519k;

    /* renamed from: l */
    public Pair f2520l;

    /* renamed from: m */
    public int f2521m;

    /* renamed from: n */
    public int f2522n;

    public C0212DC(C8287vC c8287vC) {
        Context context = c8287vC.f58890a;
        this.f2509a = context;
        C0145CC c0145cc = new C0145CC(this, context);
        this.f2510b = c0145cc;
        Clock clock = c8287vC.f58894e;
        this.f2514f = clock;
        Vm2 vm2 = c8287vC.f58891b;
        this.f2511c = vm2;
        vm2.f16483k = clock;
        this.f2512d = new C10182an2(new C8353wC(this), vm2);
        this.f2513e = (PreviewingVideoGraph.Factory) Assertions.checkStateNotNull(c8287vC.f58893d);
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f2515g = copyOnWriteArraySet;
        this.f2522n = 0;
        copyOnWriteArraySet.add(c0145cc);
    }

    /* renamed from: a */
    public final void m1478a(Surface surface, int i, int i2) {
        if (this.f2519k != null) {
            this.f2519k.setOutputSurfaceInfo(surface != null ? new SurfaceInfo(surface, i, i2) : null);
            this.f2511c.m7752g(surface);
        }
    }

    /* renamed from: b */
    public final void m1479b(long j, long j2) {
        if (this.f2521m == 0) {
            C10182an2 c10182an2 = this.f2512d;
            C8353wC c8353wC = c10182an2.f20333a;
            C0098BU c0098bu = c10182an2.f20335c;
            C0212DC c0212dc = c8353wC.f59585a;
            Vm2 vm2 = c10182an2.f20334b;
            LongArrayQueue longArrayQueue = c10182an2.f20338f;
            while (!longArrayQueue.isEmpty()) {
                long element = longArrayQueue.element();
                Long l = (Long) c10182an2.f20337e.pollFloor(element);
                if (l != null && l.longValue() != c10182an2.f20341i) {
                    c10182an2.f20341i = l.longValue();
                    vm2.m7748c(2);
                }
                int m7746a = c10182an2.f20334b.m7746a(element, j, j2, c10182an2.f20341i, false, c0098bu);
                if (m7746a == 0 || m7746a == 1) {
                    c10182an2.f20342j = element;
                    boolean z = m7746a == 0;
                    long longValue = ((Long) Assertions.checkStateNotNull(Long.valueOf(longArrayQueue.remove()))).longValue();
                    VideoSize videoSize = (VideoSize) c10182an2.f20336d.pollFloor(longValue);
                    if (videoSize != null && !videoSize.equals(VideoSize.UNKNOWN) && !videoSize.equals(c10182an2.f20340h)) {
                        c10182an2.f20340h = videoSize;
                        c0212dc.f2516h = new Format.Builder().setWidth(videoSize.width).setHeight(videoSize.height).setSampleMimeType(MimeTypes.VIDEO_RAW).build();
                        Iterator it = c0212dc.f2515g.iterator();
                        while (it.hasNext()) {
                            C0145CC c0145cc = (C0145CC) ((InterfaceC8422xC) it.next());
                            c0145cc.f1721o.execute(new RunnableC0080BC(c0145cc, c0145cc.f1720n, videoSize));
                        }
                    }
                    long j3 = z ? -1L : c0098bu.f1088b;
                    boolean z2 = vm2.f16476d != 3;
                    vm2.f16476d = 3;
                    vm2.f16478f = Util.msToUs(vm2.f16483k.elapsedRealtime());
                    if (z2 && c0212dc.f2520l != null) {
                        Iterator it2 = c0212dc.f2515g.iterator();
                        while (it2.hasNext()) {
                            C0145CC c0145cc2 = (C0145CC) ((InterfaceC8422xC) it2.next());
                            c0145cc2.f1721o.execute(new RunnableC0080BC(c0145cc2, c0145cc2.f1720n));
                        }
                    }
                    if (c0212dc.f2517i != null) {
                        Format format = c0212dc.f2516h;
                        if (format == null) {
                            format = new Format.Builder().build();
                        }
                        c0212dc.f2517i.onVideoFrameAboutToBeRendered(longValue, c0212dc.f2514f.nanoTime(), format, null);
                    }
                    ((PreviewingVideoGraph) Assertions.checkStateNotNull(c0212dc.f2519k)).renderOutputFrame(j3);
                } else {
                    if (m7746a != 2 && m7746a != 3 && m7746a != 4) {
                        if (m7746a != 5) {
                            throw new IllegalStateException(String.valueOf(m7746a));
                        }
                        return;
                    }
                    c10182an2.f20342j = element;
                    Assertions.checkStateNotNull(Long.valueOf(longArrayQueue.remove()));
                    Iterator it3 = c0212dc.f2515g.iterator();
                    while (it3.hasNext()) {
                        C0145CC c0145cc3 = (C0145CC) ((InterfaceC8422xC) it3.next());
                        c0145cc3.f1721o.execute(new RunnableC7579l(23, c0145cc3, c0145cc3.f1720n));
                    }
                    ((PreviewingVideoGraph) Assertions.checkStateNotNull(c0212dc.f2519k)).renderOutputFrame(-2L);
                }
            }
        }
    }

    @Override // androidx.media3.common.VideoGraph.Listener
    public final void onEnded(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.common.VideoGraph.Listener
    public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
        Iterator it = this.f2515g.iterator();
        while (it.hasNext()) {
            C0145CC c0145cc = (C0145CC) ((InterfaceC8422xC) it.next());
            c0145cc.f1721o.execute(new RunnableC0400G7(c0145cc, c0145cc.f1720n, videoFrameProcessingException, 8));
        }
    }

    @Override // androidx.media3.common.VideoGraph.Listener
    public final void onOutputFrameAvailableForRendering(long j) {
        if (this.f2521m > 0) {
            return;
        }
        C10182an2 c10182an2 = this.f2512d;
        VideoSize videoSize = c10182an2.f20339g;
        if (videoSize != null) {
            c10182an2.f20336d.add(j, videoSize);
            c10182an2.f20339g = null;
        }
        c10182an2.f20338f.add(j);
    }

    @Override // androidx.media3.common.VideoGraph.Listener
    public final void onOutputSizeChanged(int i, int i2) {
        C10182an2 c10182an2 = this.f2512d;
        c10182an2.getClass();
        VideoSize videoSize = new VideoSize(i, i2);
        if (Util.areEqual(c10182an2.f20339g, videoSize)) {
            return;
        }
        c10182an2.f20339g = videoSize;
    }
}
