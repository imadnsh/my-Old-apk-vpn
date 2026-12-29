package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import io.sentry.C6871W1;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.threaddump.C6972b;
import io.sentry.android.core.internal.util.PixelCopyOnPixelCopyFinishedListenerC6986j;
import io.sentry.android.replay.C7045E;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.screenshot.C7087g;
import io.sentry.android.replay.screenshot.C7088h;
import io.sentry.android.replay.screenshot.InterfaceC7089i;
import io.sentry.android.replay.screenshot.RunnableC7084d;
import io.sentry.android.replay.util.C7094b;
import io.sentry.android.replay.util.C7096d;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import io.sentry.config.AbstractC7152a;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.C0834MR;

/* renamed from: MR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0834MR implements InterfaceC7089i {

    /* renamed from: a */
    public final Object f9334a;

    /* renamed from: b */
    public final Object f9335b;

    /* renamed from: c */
    public final Object f9336c;

    /* renamed from: d */
    public final Object f9337d;

    /* renamed from: e */
    public final Object f9338e;

    /* renamed from: f */
    public final Object f9339f;

    /* renamed from: g */
    public final Object f9340g;

    /* renamed from: h */
    public final Object f9341h;

    /* renamed from: i */
    public final Object f9342i;

    /* renamed from: j */
    public final Object f9343j;

    /* renamed from: k */
    public final Object f9344k;

    /* renamed from: l */
    public final Object f9345l;

    /* renamed from: m */
    public final Object f9346m;

    /* renamed from: n */
    public final Object f9347n;

    /* renamed from: o */
    public final Object f9348o;

    /* renamed from: p */
    public final Object f9349p;

    /* renamed from: q */
    public final Object f9350q;

    /* renamed from: r */
    public final Object f9351r;

    /* renamed from: s */
    public final Object f9352s;

    /* renamed from: t */
    public final Object f9353t;

    public C0834MR(C7045E c7045e, ReplayIntegration replayIntegration, SentryAndroidOptions sentryAndroidOptions, C7115y c7115y, C7094b c7094b, Hu2 hu2) {
        AbstractC10379bz0.m10865q(c7045e, "executorProvider");
        this.f9334a = replayIntegration;
        this.f9335b = sentryAndroidOptions;
        this.f9336c = c7115y;
        this.f9337d = hu2;
        this.f9338e = c7045e.f48314e;
        this.f9339f = c7045e.f48313d;
        Bitmap createBitmap = Bitmap.createBitmap(c7115y.f48567a, c7115y.f48568b, sentryAndroidOptions.getSessionReplay().f47611q ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        AbstractC10379bz0.m10864p(createBitmap, "createBitmap(...)");
        this.f9340g = createBitmap;
        OM0 om0 = OM0.f10863c;
        this.f9341h = AbstractC13019s81.m34079V(om0, new C7088h(this, 0));
        this.f9342i = new AtomicBoolean(false);
        this.f9343j = new C7096d();
        this.f9344k = new AtomicBoolean(false);
        this.f9345l = new AtomicInteger(0);
        this.f9346m = new AtomicBoolean(false);
        this.f9347n = new AtomicBoolean(false);
        this.f9348o = AbstractC13019s81.m34079V(om0, C7087g.f48499i);
        this.f9349p = AbstractC13019s81.m34079V(om0, new C7088h(this, 1));
        this.f9350q = new Rect();
        this.f9351r = new RectF();
        this.f9352s = new int[2];
        this.f9353t = new int[2];
    }

    /* renamed from: f */
    public static final void m4720f(AtomicInteger atomicInteger, final C0834MR c0834mr, final View view, final C6972b[] c6972bArr, final AbstractC7112g abstractC7112g, final int i, final int i2, final boolean z) {
        if (atomicInteger.decrementAndGet() == 0 && ((ScheduledExecutorService) c0834mr.f9338e).submit(new RunnableC7098f(new Runnable() { // from class: io.sentry.android.replay.screenshot.f
            /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                C6972b[] c6972bArr2;
                int i4;
                C0834MR c0834mr2 = C0834MR.this;
                int i5 = i;
                int i6 = i2;
                View view2 = view;
                AbstractC7112g abstractC7112g2 = abstractC7112g;
                boolean z2 = z;
                try {
                    boolean z3 = ((AtomicBoolean) c0834mr2.f9346m).get();
                    C6972b[] c6972bArr3 = c6972bArr;
                    int i7 = 0;
                    if (z3 || ((Bitmap) c0834mr2.f9340g).isRecycled()) {
                        ((SentryAndroidOptions) c0834mr2.f9335b).getLogger().mo30505i(EnumC7361t2.DEBUG, "PixelCopyStrategy is closed, skipping compositing", new Object[0]);
                        int length = c6972bArr3.length;
                        while (i7 < length) {
                            C6972b c6972b = c6972bArr3[i7];
                            if (c6972b != null) {
                                Bitmap bitmap = (Bitmap) c6972b.f48019c;
                                if (!bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                            }
                            i7++;
                        }
                        c0834mr2.m4729j();
                        return;
                    }
                    int length2 = c6972bArr3.length;
                    while (i7 < length2) {
                        C6972b c6972b2 = c6972bArr3[i7];
                        if (c6972b2 != null) {
                            Bitmap bitmap2 = (Bitmap) c6972b2.f48019c;
                            if (!bitmap2.isRecycled()) {
                                Canvas canvas = (Canvas) c0834mr2.f9349p.getValue();
                                Paint paint = (Paint) c0834mr2.f9348o.getValue();
                                Rect rect = (Rect) c0834mr2.f9350q;
                                RectF rectF = (RectF) c0834mr2.f9351r;
                                Bitmap bitmap3 = (Bitmap) c6972b2.f48019c;
                                int i8 = c6972b2.f48017a;
                                int i9 = c6972b2.f48018b;
                                C7115y c7115y = (C7115y) c0834mr2.f9336c;
                                i4 = i7;
                                float f = c7115y.f48569c;
                                float f2 = c7115y.f48570d;
                                c6972bArr2 = c6972bArr3;
                                i3 = length2;
                                AbstractC7152a.m31035e(canvas, paint, rect, rectF, bitmap3, i8, i9, i5, i6, f, f2);
                                bitmap2.recycle();
                                i7 = i4 + 1;
                                c6972bArr3 = c6972bArr2;
                                length2 = i3;
                            }
                        }
                        i3 = length2;
                        c6972bArr2 = c6972bArr3;
                        i4 = i7;
                        i7 = i4 + 1;
                        c6972bArr3 = c6972bArr2;
                        length2 = i3;
                    }
                    c0834mr2.m4724d(view2, abstractC7112g2, z2);
                    c0834mr2.m4729j();
                } catch (Throwable th) {
                    c0834mr2.m4729j();
                    throw th;
                }
            }
        }, "screenshot_recorder.composite")) == null) {
            for (C6972b c6972b : c6972bArr) {
                if (c6972b != null) {
                    Bitmap bitmap = (Bitmap) c6972b.f48019c;
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            }
            c0834mr.m4729j();
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: a */
    public boolean mo4721a() {
        return ((AtomicBoolean) this.f9342i).get();
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: b */
    public void mo4722b() {
        if (((AtomicBoolean) this.f9347n).compareAndSet(false, true)) {
            if (!((AtomicBoolean) this.f9342i).get() || ((Bitmap) this.f9340g).isRecycled()) {
                m4729j();
            } else if (((ScheduledExecutorService) this.f9338e).submit(new RunnableC7098f(new RunnableC7084d(this, 1), "PixelCopyStrategy.emit")) == null) {
                m4729j();
            }
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: c */
    public void mo4723c(View view) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f9335b;
        Window m31015A = AbstractC7152a.m31015A(view);
        if (m31015A == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (!((AtomicBoolean) this.f9347n).compareAndSet(false, true)) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "PixelCopyStrategy capture is already in flight, skipping", new Object[0]);
            ((Hu2) this.f9337d).invoke();
            return;
        }
        if (((AtomicBoolean) this.f9346m).get()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            m4729j();
            return;
        }
        try {
            ((AtomicBoolean) this.f9344k).set(false);
            PixelCopy.request(m31015A, (Bitmap) this.f9340g, new PixelCopyOnPixelCopyFinishedListenerC6986j(1, this, view), (Handler) ((C6871W1) this.f9339f).f47566b);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to capture replay recording", th);
            ((AtomicInteger) this.f9345l).set(0);
            ((AtomicBoolean) this.f9342i).set(false);
            m4729j();
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    public void close() {
        ((AtomicBoolean) this.f9346m).set(true);
        ((AtomicInteger) this.f9345l).set(0);
        m4726g();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: d */
    public void m4724d(View view, AbstractC7112g abstractC7112g, boolean z) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f9335b;
        Bitmap bitmap = (Bitmap) this.f9340g;
        if (((AtomicBoolean) this.f9346m).get() || bitmap.isRecycled()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
            return;
        }
        ((C7096d) this.f9343j).m30947c(bitmap, abstractC7112g, (Matrix) this.f9341h.getValue());
        sentryAndroidOptions.getReplayController().getClass();
        ((ReplayIntegration) this.f9334a).m30908h0(bitmap);
        ((AtomicBoolean) this.f9342i).set(true);
        ((AtomicBoolean) this.f9344k).set(false);
        if (z) {
            ((AtomicInteger) this.f9345l).set(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m4725e(final android.view.View r19, java.util.ArrayList r20, final io.sentry.android.replay.viewhierarchy.AbstractC7112g r21, final boolean r22) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0834MR.m4725e(android.view.View, java.util.ArrayList, io.sentry.android.replay.viewhierarchy.g, boolean):void");
    }

    /* renamed from: g */
    public void m4726g() {
        if (((AtomicBoolean) this.f9347n).compareAndSet(false, true)) {
            RunnableC7098f runnableC7098f = new RunnableC7098f(new RunnableC7084d(this, 0), "PixelCopyStrategy.close");
            if (((ScheduledExecutorService) this.f9338e).submit(runnableC7098f) == null) {
                runnableC7098f.run();
            }
        }
    }

    /* renamed from: h */
    public BL0 m4727h(InterfaceC9753Uj1 interfaceC9753Uj1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, Bm2 bm2, AbstractC1188Rn abstractC1188Rn, InterfaceC1685ZR interfaceC1685ZR) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(abstractC1188Rn, "metadataVersion");
        return new BL0(this, interfaceC12681q41, interfaceC9753Uj1, qu1, bm2, abstractC1188Rn, interfaceC1685ZR, null, C12994s00.f56619a);
    }

    /* renamed from: i */
    public InterfaceC6464dx m4728i(C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        C7438ix c7438ix = (C7438ix) this.f9353t;
        Set set = C7438ix.f49649c;
        return c7438ix.m31356a(c7576kx, null);
    }

    /* renamed from: j */
    public void m4729j() {
        ((AtomicBoolean) this.f9347n).set(false);
        if (((AtomicBoolean) this.f9346m).get()) {
            m4726g();
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    public void onContentChanged() {
        ((AtomicBoolean) this.f9344k).set(true);
    }

    public C0834MR(C14038yR0 c14038yR0, InterfaceC12998s11 interfaceC12998s11, InterfaceC1920ax interfaceC1920ax, InterfaceC0107Bd interfaceC0107Bd, InterfaceC9915Xj1 interfaceC9915Xj1, O10 o10, X80 x80, Iterable iterable, C1320Ts c1320Ts, InterfaceC7654m6 interfaceC7654m6, InterfaceC12633po1 interfaceC12633po1, X40 x40, K81 k81, C9701Tk1 c9701Tk1, List list, InterfaceC13323u10 interfaceC13323u10) {
        TA1 ta1 = TA1.f14521c;
        C8364wN c8364wN = C8364wN.f59686i;
        C14046yV0 c14046yV0 = C14046yV0.f61211v;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "moduleDescriptor");
        AbstractC10379bz0.m10865q(x40, "extensionRegistryLite");
        AbstractC10379bz0.m10865q(k81, "kotlinTypeChecker");
        AbstractC10379bz0.m10865q(interfaceC13323u10, "enumEntriesDeserializationSupport");
        this.f9334a = c14038yR0;
        this.f9335b = interfaceC12998s11;
        this.f9336c = ta1;
        this.f9337d = interfaceC1920ax;
        this.f9338e = interfaceC0107Bd;
        this.f9339f = interfaceC9915Xj1;
        this.f9340g = c8364wN;
        this.f9341h = o10;
        this.f9342i = c14046yV0;
        this.f9343j = x80;
        this.f9344k = iterable;
        this.f9345l = c1320Ts;
        this.f9346m = C0480HF.f5587a;
        this.f9347n = interfaceC7654m6;
        this.f9348o = interfaceC12633po1;
        this.f9349p = x40;
        this.f9350q = k81;
        this.f9351r = list;
        this.f9352s = interfaceC13323u10;
        this.f9353t = new C7438ix(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0834MR(p000.C14038yR0 r18, p000.InterfaceC12998s11 r19, p000.C13132sr2 r20, p000.C10251bA2 r21, p000.InterfaceC9915Xj1 r22, java.lang.Iterable r23, p000.C1320Ts r24, p000.InterfaceC7654m6 r25, p000.InterfaceC12633po1 r26, p000.X40 r27, p000.K81 r28, p000.C9701Tk1 r29, int r30) {
        /*
            r17 = this;
            X81 r7 = p000.X81.f17439e
            Z81 r0 = p000.Z81.f19039h
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r30 & r1
            if (r1 == 0) goto L13
            J81 r1 = p000.K81.f7695b
            r1.getClass()
            L81 r1 = p000.J81.f6851b
            r13 = r1
            goto L15
        L13:
            r13 = r28
        L15:
            sQ r1 = p000.C8100sQ.f56984a
            java.util.List r15 = p000.Uv2.m7483R(r1)
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r30 & r1
            if (r1 == 0) goto L23
            V81 r0 = p000.V81.f16065f
        L23:
            r16 = r0
            yV0 r6 = p000.O10.f10599V8
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r14 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0834MR.<init>(yR0, s11, sr2, bA2, Xj1, java.lang.Iterable, Ts, m6, po1, X40, K81, Tk1, int):void");
    }
}
