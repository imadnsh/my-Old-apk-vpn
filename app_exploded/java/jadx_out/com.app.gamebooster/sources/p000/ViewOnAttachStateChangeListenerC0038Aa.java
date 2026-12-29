package p000;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: Aa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnAttachStateChangeListenerC0038Aa implements InterfaceC12968rr1, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* renamed from: h */
    public static long f290h;

    /* renamed from: a */
    public final View f291a;

    /* renamed from: c */
    public boolean f293c;

    /* renamed from: f */
    public boolean f296f;

    /* renamed from: g */
    public long f297g;

    /* renamed from: b */
    public final PriorityQueue f292b = new PriorityQueue(11, new C8579za(0));

    /* renamed from: d */
    public final Choreographer f294d = Choreographer.getInstance();

    /* renamed from: e */
    public final W22 f295e = new W22();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r0 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ViewOnAttachStateChangeListenerC0038Aa(android.view.View r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.f291a = r5
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            za r1 = new za
            r2 = 0
            r1.<init>(r2)
            r2 = 11
            r0.<init>(r2, r1)
            r4.f292b = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.f294d = r0
            W22 r0 = new W22
            r0.<init>()
            r4.f295e = r0
            long r0 = p000.ViewOnAttachStateChangeListenerC0038Aa.f290h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4a
            android.view.Display r0 = r5.getDisplay()
            boolean r1 = r5.isInEditMode()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L40
            float r0 = r0.getRefreshRate()
            r1 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L40
            goto L42
        L40:
            r0 = 1114636288(0x42700000, float:60.0)
        L42:
            r1 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r1 = (float) r1
            float r1 = r1 / r0
            long r0 = (long) r1
            p000.ViewOnAttachStateChangeListenerC0038Aa.f290h = r0
        L4a:
            r5.addOnAttachStateChangeListener(r4)
            boolean r5 = r5.isAttachedToWindow()
            if (r5 == 0) goto L56
            r5 = 1
            r4.f296f = r5
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0038Aa.<init>(android.view.View):void");
    }

    @Override // p000.InterfaceC12968rr1
    /* renamed from: a */
    public void mo221a(C12805qr1 c12805qr1) {
        this.f292b.add(new C10849es1(1, c12805qr1));
        if (this.f293c) {
            return;
        }
        this.f293c = true;
        this.f291a.post(this);
    }

    /* renamed from: b */
    public final boolean m222b() {
        W22 w22 = this.f295e;
        long m7821a = w22.m7821a();
        AbstractC11188gw2.m29897d0("compose:lazy:prefetch:available_time_nanos", m7821a);
        boolean z = true;
        if (m7821a > 0) {
            PriorityQueue priorityQueue = this.f292b;
            Object peek = priorityQueue.peek();
            AbstractC10379bz0.m10862n(peek);
            if (!((C10849es1) peek).f44440b.m33695c(w22)) {
                priorityQueue.poll();
                z = false;
            }
            w22.f16679a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.f296f) {
            this.f297g = j;
            this.f291a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f296f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f296f = false;
        this.f291a.removeCallbacks(this);
        this.f294d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.f292b;
        if (!priorityQueue.isEmpty() && this.f293c && this.f296f) {
            View view = this.f291a;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (((long) 2) * f290h) + nanos;
                W22 w22 = this.f295e;
                w22.f16679a = z;
                w22.f16680b = Math.max(this.f297g, nanos) + f290h;
                boolean z2 = false;
                while (!priorityQueue.isEmpty() && !z2) {
                    if (w22.f16679a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            z2 = m222b();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        z2 = m222b();
                    }
                }
                if (z2) {
                    this.f294d.postFrameCallback(this);
                } else {
                    this.f293c = false;
                }
                AbstractC11188gw2.m29897d0("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.f293c = false;
    }
}
