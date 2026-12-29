package p000;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1848C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.FrameInfo;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: CC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0145CC implements InterfaceC11161gn2, InterfaceC8422xC {

    /* renamed from: a */
    public final Context f1707a;

    /* renamed from: b */
    public final int f1708b;

    /* renamed from: d */
    public Effect f1710d;

    /* renamed from: e */
    public VideoFrameProcessor f1711e;

    /* renamed from: f */
    public Format f1712f;

    /* renamed from: g */
    public int f1713g;

    /* renamed from: h */
    public long f1714h;

    /* renamed from: i */
    public boolean f1715i;

    /* renamed from: l */
    public boolean f1718l;

    /* renamed from: m */
    public long f1719m;

    /* renamed from: p */
    public final /* synthetic */ C0212DC f1722p;

    /* renamed from: c */
    public final ArrayList f1709c = new ArrayList();

    /* renamed from: j */
    public long f1716j = C1848C.TIME_UNSET;

    /* renamed from: k */
    public long f1717k = C1848C.TIME_UNSET;

    /* renamed from: n */
    public InterfaceC10998fn2 f1720n = InterfaceC10998fn2.f45207l9;

    /* renamed from: o */
    public Executor f1721o = C0212DC.f2508o;

    public C0145CC(C0212DC c0212dc, Context context) {
        this.f1722p = c0212dc;
        this.f1707a = context;
        this.f1708b = Util.getMaxPendingFramesCountForMediaCodecDecoders(context);
    }

    /* renamed from: a */
    public final void m1122a(boolean z) {
        if (m1124c()) {
            this.f1711e.flush();
        }
        this.f1718l = false;
        this.f1716j = C1848C.TIME_UNSET;
        this.f1717k = C1848C.TIME_UNSET;
        C0212DC c0212dc = this.f1722p;
        if (c0212dc.f2522n == 1) {
            c0212dc.f2521m++;
            c0212dc.f2512d.m9367a();
            ((HandlerWrapper) Assertions.checkStateNotNull(c0212dc.f2518j)).post(new RunnableC7512k5(c0212dc, 18));
        }
        if (z) {
            Vm2 vm2 = c0212dc.f2511c;
            Zm2 zm2 = vm2.f16474b;
            zm2.f19590m = 0L;
            zm2.f19593p = -1L;
            zm2.f19591n = -1L;
            vm2.f16479g = C1848C.TIME_UNSET;
            vm2.f16477e = C1848C.TIME_UNSET;
            vm2.m7748c(1);
            vm2.f16480h = C1848C.TIME_UNSET;
        }
    }

    /* renamed from: b */
    public final void m1123b(Format format) {
        Assertions.checkState(!m1124c());
        C0212DC c0212dc = this.f1722p;
        Assertions.checkState(c0212dc.f2522n == 0);
        ColorInfo colorInfo = format.colorInfo;
        if (colorInfo == null || !colorInfo.isDataSpaceValid()) {
            colorInfo = ColorInfo.SDR_BT709_LIMITED;
        }
        if (colorInfo.colorTransfer == 7 && Util.SDK_INT < 34) {
            colorInfo = colorInfo.buildUpon().setColorTransfer(6).build();
        }
        ColorInfo colorInfo2 = colorInfo;
        HandlerWrapper createHandler = c0212dc.f2514f.createHandler((Looper) Assertions.checkStateNotNull(Looper.myLooper()), null);
        c0212dc.f2518j = createHandler;
        try {
            PreviewingVideoGraph.Factory factory = c0212dc.f2513e;
            Context context = c0212dc.f2509a;
            DebugViewProvider debugViewProvider = DebugViewProvider.NONE;
            Objects.requireNonNull(createHandler);
            ExecutorC8221uC executorC8221uC = new ExecutorC8221uC(createHandler, 0);
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            c0212dc.f2519k = factory.create(context, colorInfo2, debugViewProvider, c0212dc, executorC8221uC, C11081gG1.f45491e, 0L);
            Pair pair = c0212dc.f2520l;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                Size size = (Size) pair.second;
                c0212dc.m1478a(surface, size.getWidth(), size.getHeight());
            }
            c0212dc.f2519k.registerInput(0);
            c0212dc.f2522n = 1;
            this.f1711e = c0212dc.f2519k.getProcessor(0);
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink$VideoSinkException(e, format);
        }
    }

    /* renamed from: c */
    public final boolean m1124c() {
        return this.f1711e != null;
    }

    /* renamed from: d */
    public final void m1125d() {
        if (this.f1712f == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Effect effect = this.f1710d;
        if (effect != null) {
            arrayList.add(effect);
        }
        arrayList.addAll(this.f1709c);
        Format format = (Format) Assertions.checkNotNull(this.f1712f);
        VideoFrameProcessor videoFrameProcessor = (VideoFrameProcessor) Assertions.checkStateNotNull(this.f1711e);
        int i = this.f1713g;
        ColorInfo colorInfo = format.colorInfo;
        if (colorInfo == null || !colorInfo.isDataSpaceValid()) {
            colorInfo = ColorInfo.SDR_BT709_LIMITED;
        }
        videoFrameProcessor.registerInputStream(i, arrayList, new FrameInfo.Builder(colorInfo, format.width, format.height).setPixelWidthHeightRatio(format.pixelWidthHeightRatio).build());
        this.f1716j = C1848C.TIME_UNSET;
    }

    /* renamed from: e */
    public final void m1126e(long j, long j2) {
        try {
            this.f1722p.m1479b(j, j2);
        } catch (ExoPlaybackException e) {
            Format format = this.f1712f;
            if (format == null) {
                format = new Format.Builder().build();
            }
            throw new VideoSink$VideoSinkException(e, format);
        }
    }

    /* renamed from: f */
    public final void m1127f(Surface surface, Size size) {
        C0212DC c0212dc = this.f1722p;
        Pair pair = c0212dc.f2520l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) c0212dc.f2520l.second).equals(size)) {
            return;
        }
        c0212dc.f2520l = Pair.create(surface, size);
        c0212dc.m1478a(surface, size.getWidth(), size.getHeight());
    }
}
