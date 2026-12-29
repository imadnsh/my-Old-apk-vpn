package p000;

import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: Hc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractViewOnTouchListenerC9036Hc0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final float f5868a;

    /* renamed from: b */
    public final int f5869b;

    /* renamed from: c */
    public final int f5870c;

    /* renamed from: d */
    public final View f5871d;

    /* renamed from: e */
    public RunnableC8982Gc0 f5872e;

    /* renamed from: f */
    public RunnableC8982Gc0 f5873f;

    /* renamed from: g */
    public boolean f5874g;

    /* renamed from: h */
    public int f5875h;

    /* renamed from: i */
    public final int[] f5876i = new int[2];

    public AbstractViewOnTouchListenerC9036Hc0(View view) {
        this.f5871d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f5868a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f5869b = tapTimeout;
        this.f5870c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* renamed from: a */
    public final void m3240a() {
        RunnableC8982Gc0 runnableC8982Gc0 = this.f5873f;
        View view = this.f5871d;
        if (runnableC8982Gc0 != null) {
            view.removeCallbacks(runnableC8982Gc0);
        }
        RunnableC8982Gc0 runnableC8982Gc02 = this.f5872e;
        if (runnableC8982Gc02 != null) {
            view.removeCallbacks(runnableC8982Gc02);
        }
    }

    /* renamed from: b */
    public abstract UT1 mo1459b();

    /* renamed from: c */
    public abstract boolean mo1460c();

    /* renamed from: d */
    public boolean mo1461d() {
        UT1 mo1459b = mo1459b();
        if (mo1459b == null || !mo1459b.mo1908a()) {
            return true;
        }
        mo1459b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractViewOnTouchListenerC9036Hc0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f5874g = false;
        this.f5875h = -1;
        RunnableC8982Gc0 runnableC8982Gc0 = this.f5872e;
        if (runnableC8982Gc0 != null) {
            this.f5871d.removeCallbacks(runnableC8982Gc0);
        }
    }
}
