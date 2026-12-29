package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.media3.common.C1848C;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: YP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1616YP extends View implements InterfaceC9140Ja2 {

    /* renamed from: A */
    public int f18521A;

    /* renamed from: B */
    public long f18522B;

    /* renamed from: C */
    public int f18523C;

    /* renamed from: D */
    public Rect f18524D;

    /* renamed from: E */
    public final ValueAnimator f18525E;

    /* renamed from: F */
    public float f18526F;

    /* renamed from: G */
    public boolean f18527G;

    /* renamed from: H */
    public boolean f18528H;

    /* renamed from: I */
    public long f18529I;

    /* renamed from: J */
    public long f18530J;

    /* renamed from: K */
    public long f18531K;

    /* renamed from: L */
    public long f18532L;

    /* renamed from: M */
    public int f18533M;

    /* renamed from: N */
    public long[] f18534N;

    /* renamed from: O */
    public boolean[] f18535O;

    /* renamed from: a */
    public final Rect f18536a;

    /* renamed from: b */
    public final Rect f18537b;

    /* renamed from: c */
    public final Rect f18538c;

    /* renamed from: d */
    public final Rect f18539d;

    /* renamed from: e */
    public final Paint f18540e;

    /* renamed from: f */
    public final Paint f18541f;

    /* renamed from: g */
    public final Paint f18542g;

    /* renamed from: h */
    public final Paint f18543h;

    /* renamed from: i */
    public final Paint f18544i;

    /* renamed from: j */
    public final Paint f18545j;

    /* renamed from: k */
    public final Drawable f18546k;

    /* renamed from: l */
    public final int f18547l;

    /* renamed from: m */
    public final int f18548m;

    /* renamed from: n */
    public final int f18549n;

    /* renamed from: o */
    public final int f18550o;

    /* renamed from: p */
    public final int f18551p;

    /* renamed from: q */
    public final int f18552q;

    /* renamed from: r */
    public final int f18553r;

    /* renamed from: s */
    public final int f18554s;

    /* renamed from: t */
    public final int f18555t;

    /* renamed from: u */
    public final StringBuilder f18556u;

    /* renamed from: v */
    public final Formatter f18557v;

    /* renamed from: w */
    public final RunnableC1027PP f18558w;

    /* renamed from: x */
    public final CopyOnWriteArraySet f18559x;

    /* renamed from: y */
    public final Point f18560y;

    /* renamed from: z */
    public final float f18561z;

    public C1616YP(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        this.f18536a = new Rect();
        this.f18537b = new Rect();
        this.f18538c = new Rect();
        this.f18539d = new Rect();
        Paint paint = new Paint();
        this.f18540e = paint;
        Paint paint2 = new Paint();
        this.f18541f = paint2;
        Paint paint3 = new Paint();
        this.f18542g = paint3;
        Paint paint4 = new Paint();
        this.f18543h = paint4;
        Paint paint5 = new Paint();
        this.f18544i = paint5;
        Paint paint6 = new Paint();
        this.f18545j = paint6;
        paint6.setAntiAlias(true);
        this.f18559x = new CopyOnWriteArraySet();
        this.f18560y = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.f18561z = f;
        this.f18555t = m8600a(f, -50);
        int m8600a = m8600a(f, 4);
        int m8600a2 = m8600a(f, 26);
        int m8600a3 = m8600a(f, 4);
        int m8600a4 = m8600a(f, 12);
        int m8600a5 = m8600a(f, 0);
        int m8600a6 = m8600a(f, 16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC10047Zv1.f19701b, 0, 2132017502);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(10);
                this.f18546k = drawable;
                if (drawable != null) {
                    int i = Util.SDK_INT;
                    if (i >= 23) {
                        int layoutDirection = getLayoutDirection();
                        if (i < 23 || !drawable.setLayoutDirection(layoutDirection)) {
                        }
                    }
                    m8600a2 = Math.max(drawable.getMinimumHeight(), m8600a2);
                }
                this.f18547l = obtainStyledAttributes.getDimensionPixelSize(3, m8600a);
                this.f18548m = obtainStyledAttributes.getDimensionPixelSize(12, m8600a2);
                this.f18549n = obtainStyledAttributes.getInt(2, 0);
                this.f18550o = obtainStyledAttributes.getDimensionPixelSize(1, m8600a3);
                this.f18551p = obtainStyledAttributes.getDimensionPixelSize(11, m8600a4);
                this.f18552q = obtainStyledAttributes.getDimensionPixelSize(8, m8600a5);
                this.f18553r = obtainStyledAttributes.getDimensionPixelSize(9, m8600a6);
                int i2 = obtainStyledAttributes.getInt(6, -1);
                int i3 = obtainStyledAttributes.getInt(7, -1);
                int i4 = obtainStyledAttributes.getInt(4, -855638017);
                int i5 = obtainStyledAttributes.getInt(13, 872415231);
                int i6 = obtainStyledAttributes.getInt(0, -1291845888);
                int i7 = obtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i2);
                paint6.setColor(i3);
                paint2.setColor(i4);
                paint3.setColor(i5);
                paint4.setColor(i6);
                paint5.setColor(i7);
                obtainStyledAttributes.recycle();
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f18547l = m8600a;
            this.f18548m = m8600a2;
            this.f18549n = 0;
            this.f18550o = m8600a3;
            this.f18551p = m8600a4;
            this.f18552q = m8600a5;
            this.f18553r = m8600a6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f18546k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f18556u = sb;
        this.f18557v = new Formatter(sb, Locale.getDefault());
        this.f18558w = new RunnableC1027PP(this, 1);
        Drawable drawable2 = this.f18546k;
        if (drawable2 != null) {
            this.f18554s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f18554s = (Math.max(this.f18552q, Math.max(this.f18551p, this.f18553r)) + 1) / 2;
        }
        this.f18526F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f18525E = valueAnimator;
        valueAnimator.addUpdateListener(new C1551XP(this, 0));
        this.f18530J = C1848C.TIME_UNSET;
        this.f18522B = C1848C.TIME_UNSET;
        this.f18521A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: a */
    public static int m8600a(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.f18522B;
        if (j != C1848C.TIME_UNSET) {
            return j;
        }
        long j2 = this.f18530J;
        if (j2 == C1848C.TIME_UNSET) {
            return 0L;
        }
        return j2 / this.f18521A;
    }

    private String getProgressText() {
        return Util.getStringForTime(this.f18556u, this.f18557v, this.f18531K);
    }

    private long getScrubberPosition() {
        if (this.f18537b.width() <= 0 || this.f18530J == C1848C.TIME_UNSET) {
            return 0L;
        }
        return (this.f18539d.width() * this.f18530J) / r0.width();
    }

    /* renamed from: b */
    public final boolean m8601b(long j) {
        long j2 = this.f18530J;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.f18528H ? this.f18529I : this.f18531K;
        long constrainValue = Util.constrainValue(j3 + j, 0L, j2);
        if (constrainValue == j3) {
            return false;
        }
        if (this.f18528H) {
            m8605f(constrainValue);
        } else {
            m8602c(constrainValue);
        }
        m8604e();
        return true;
    }

    /* renamed from: c */
    public final void m8602c(long j) {
        this.f18529I = j;
        this.f18528H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f18559x.iterator();
        while (it.hasNext()) {
            C12307np1 c12307np1 = ((ViewOnClickListenerC10187ap1) ((InterfaceC9086Ia2) it.next())).f21538a;
            c12307np1.f53521q0 = true;
            TextView textView = c12307np1.f53468D;
            if (textView != null) {
                textView.setText(Util.getStringForTime(c12307np1.f53470F, c12307np1.f53471G, j));
            }
            c12307np1.f53488a.m34433f();
        }
    }

    /* renamed from: d */
    public final void m8603d(boolean z) {
        Player player;
        removeCallbacks(this.f18558w);
        this.f18528H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f18559x.iterator();
        while (it.hasNext()) {
            InterfaceC9086Ia2 interfaceC9086Ia2 = (InterfaceC9086Ia2) it.next();
            long j = this.f18529I;
            C12307np1 c12307np1 = ((ViewOnClickListenerC10187ap1) interfaceC9086Ia2).f21538a;
            c12307np1.f53521q0 = false;
            if (!z && (player = c12307np1.f53507j0) != null) {
                if (c12307np1.f53519p0) {
                    if (player.isCommandAvailable(17) && player.isCommandAvailable(10)) {
                        Timeline currentTimeline = player.getCurrentTimeline();
                        int windowCount = currentTimeline.getWindowCount();
                        int i = 0;
                        while (true) {
                            long durationMs = currentTimeline.getWindow(i, c12307np1.f53473I).getDurationMs();
                            if (j < durationMs) {
                                break;
                            }
                            if (i == windowCount - 1) {
                                j = durationMs;
                                break;
                            } else {
                                j -= durationMs;
                                i++;
                            }
                        }
                        player.seekTo(i, j);
                    }
                } else if (player.isCommandAvailable(5)) {
                    player.seekTo(j);
                }
                c12307np1.m32830o();
            }
            c12307np1.f53488a.m34434g();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f18546k;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m8604e() {
        Rect rect = this.f18538c;
        Rect rect2 = this.f18537b;
        rect.set(rect2);
        Rect rect3 = this.f18539d;
        rect3.set(rect2);
        long j = this.f18528H ? this.f18529I : this.f18531K;
        if (this.f18530J > 0) {
            rect.right = Math.min(rect2.left + ((int) ((rect2.width() * this.f18532L) / this.f18530J)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((rect2.width() * j) / this.f18530J)), rect2.right);
        } else {
            int i = rect2.left;
            rect.right = i;
            rect3.right = i;
        }
        invalidate(this.f18536a);
    }

    /* renamed from: f */
    public final void m8605f(long j) {
        if (this.f18529I == j) {
            return;
        }
        this.f18529I = j;
        Iterator it = this.f18559x.iterator();
        while (it.hasNext()) {
            C12307np1 c12307np1 = ((ViewOnClickListenerC10187ap1) ((InterfaceC9086Ia2) it.next())).f21538a;
            TextView textView = c12307np1.f53468D;
            if (textView != null) {
                textView.setText(Util.getStringForTime(c12307np1.f53470F, c12307np1.f53471G, j));
            }
        }
    }

    public long getPreferredUpdateDelay() {
        int width = (int) (this.f18537b.width() / this.f18561z);
        if (width == 0) {
            return Long.MAX_VALUE;
        }
        long j = this.f18530J;
        if (j == 0 || j == C1848C.TIME_UNSET) {
            return Long.MAX_VALUE;
        }
        return j / width;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f18546k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        Rect rect = this.f18537b;
        int height = rect.height();
        int centerY = rect.centerY() - (height / 2);
        int i = centerY + height;
        long j = this.f18530J;
        Paint paint = this.f18542g;
        Rect rect2 = this.f18539d;
        if (j <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, centerY, rect.right, i, paint);
        } else {
            Rect rect3 = this.f18538c;
            int i2 = rect3.left;
            int i3 = rect3.right;
            int max = Math.max(Math.max(rect.left, i3), rect2.right);
            int i4 = rect.right;
            if (max < i4) {
                canvas.drawRect(max, centerY, i4, i, paint);
            }
            int max2 = Math.max(i2, rect2.right);
            if (i3 > max2) {
                canvas.drawRect(max2, centerY, i3, i, this.f18541f);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, centerY, rect2.right, i, this.f18540e);
            }
            if (this.f18533M != 0) {
                long[] jArr = (long[]) Assertions.checkNotNull(this.f18534N);
                boolean[] zArr = (boolean[]) Assertions.checkNotNull(this.f18535O);
                int i5 = this.f18550o;
                int i6 = i5 / 2;
                int i7 = 0;
                int i8 = 0;
                while (i8 < this.f18533M) {
                    int i9 = i8;
                    canvas.drawRect(Math.min(rect.width() - i5, Math.max(i7, ((int) ((rect.width() * Util.constrainValue(jArr[i8], 0L, this.f18530J)) / this.f18530J)) - i6)) + rect.left, centerY, r3 + i5, i, zArr[i8] ? this.f18544i : this.f18543h);
                    i8 = i9 + 1;
                    i7 = i7;
                }
            }
            canvas2 = canvas;
        }
        if (this.f18530J > 0) {
            int constrainValue = Util.constrainValue(rect2.right, rect2.left, rect.right);
            int centerY2 = rect2.centerY();
            Drawable drawable = this.f18546k;
            if (drawable == null) {
                canvas2.drawCircle(constrainValue, centerY2, (int) ((((this.f18528H || isFocused()) ? this.f18553r : isEnabled() ? this.f18551p : this.f18552q) * this.f18526F) / 2.0f), this.f18545j);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f18526F)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.f18526F)) / 2;
                drawable.setBounds(constrainValue - intrinsicWidth, centerY2 - intrinsicHeight, constrainValue + intrinsicWidth, centerY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.f18528H || z) {
            return;
        }
        m8603d(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f18530J <= 0) {
            return;
        }
        if (Util.SDK_INT >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L2e
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L25
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L25;
                default: goto L12;
            }
        L12:
            goto L2e
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m8601b(r0)
            if (r0 == 0) goto L2e
            PP r5 = r4.f18558w
            r4.removeCallbacks(r5)
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L25:
            boolean r0 = r4.f18528H
            if (r0 == 0) goto L2e
            r5 = 0
            r4.m8603d(r5)
            return r3
        L2e:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1616YP.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        Rect rect;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i7 - getPaddingRight();
        int i9 = this.f18527G ? 0 : this.f18554s;
        int i10 = this.f18549n;
        int i11 = this.f18547l;
        int i12 = this.f18548m;
        if (i10 == 1) {
            i5 = (i8 - getPaddingBottom()) - i12;
            i6 = ((i8 - getPaddingBottom()) - i11) - Math.max(i9 - (i11 / 2), 0);
        } else {
            i5 = (i8 - i12) / 2;
            i6 = (i8 - i11) / 2;
        }
        Rect rect2 = this.f18536a;
        rect2.set(paddingLeft, i5, paddingRight, i12 + i5);
        this.f18537b.set(rect2.left + i9, i6, rect2.right - i9, i11 + i6);
        if (Util.SDK_INT >= 29 && ((rect = this.f18524D) == null || rect.width() != i7 || this.f18524D.height() != i8)) {
            Rect rect3 = new Rect(0, 0, i7, i8);
            this.f18524D = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        m8604e();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.f18548m;
        if (mode == 0) {
            size = i3;
        } else if (mode != 1073741824) {
            size = Math.min(i3, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        Drawable drawable = this.f18546k;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.f18546k;
        if (drawable == null || Util.SDK_INT < 23 || !drawable.setLayoutDirection(i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r3 != 3) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.isEnabled()
            r1 = 0
            if (r0 == 0) goto La2
            long r2 = r9.f18530J
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L11
            goto La2
        L11:
            float r0 = r10.getX()
            int r0 = (int) r0
            float r2 = r10.getY()
            int r2 = (int) r2
            android.graphics.Point r3 = r9.f18560y
            r3.set(r0, r2)
            int r0 = r3.x
            int r2 = r3.y
            int r3 = r10.getAction()
            android.graphics.Rect r4 = r9.f18537b
            android.graphics.Rect r5 = r9.f18539d
            r6 = 1
            if (r3 == 0) goto L7e
            r7 = 3
            if (r3 == r6) goto L6f
            r8 = 2
            if (r3 == r8) goto L38
            if (r3 == r7) goto L6f
            goto La2
        L38:
            boolean r10 = r9.f18528H
            if (r10 == 0) goto La2
            int r10 = r9.f18555t
            if (r2 >= r10) goto L53
            int r10 = r9.f18523C
            int r10 = p000.AbstractC0804Lz.m4587d(r0, r10, r7, r10)
            float r10 = (float) r10
            int r10 = (int) r10
            int r0 = r4.left
            int r1 = r4.right
            int r10 = androidx.media3.common.util.Util.constrainValue(r10, r0, r1)
            r5.right = r10
            goto L61
        L53:
            r9.f18523C = r0
            float r10 = (float) r0
            int r10 = (int) r10
            int r0 = r4.left
            int r1 = r4.right
            int r10 = androidx.media3.common.util.Util.constrainValue(r10, r0, r1)
            r5.right = r10
        L61:
            long r0 = r9.getScrubberPosition()
            r9.m8605f(r0)
            r9.m8604e()
            r9.invalidate()
            return r6
        L6f:
            boolean r0 = r9.f18528H
            if (r0 == 0) goto La2
            int r10 = r10.getAction()
            if (r10 != r7) goto L7a
            r1 = r6
        L7a:
            r9.m8603d(r1)
            return r6
        L7e:
            float r10 = (float) r0
            float r0 = (float) r2
            int r10 = (int) r10
            int r0 = (int) r0
            android.graphics.Rect r2 = r9.f18536a
            boolean r0 = r2.contains(r10, r0)
            if (r0 == 0) goto La2
            int r0 = r4.left
            int r1 = r4.right
            int r10 = androidx.media3.common.util.Util.constrainValue(r10, r0, r1)
            r5.right = r10
            long r0 = r9.getScrubberPosition()
            r9.m8602c(r0)
            r9.m8604e()
            r9.invalidate()
            return r6
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1616YP.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.f18530J <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m8601b(-getPositionIncrement())) {
                m8603d(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (m8601b(getPositionIncrement())) {
                m8603d(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i) {
        this.f18543h.setColor(i);
        invalidate(this.f18536a);
    }

    public void setBufferedColor(int i) {
        this.f18541f.setColor(i);
        invalidate(this.f18536a);
    }

    public void setBufferedPosition(long j) {
        if (this.f18532L == j) {
            return;
        }
        this.f18532L = j;
        m8604e();
    }

    public void setDuration(long j) {
        if (this.f18530J == j) {
            return;
        }
        this.f18530J = j;
        if (this.f18528H && j == C1848C.TIME_UNSET) {
            m8603d(true);
        }
        m8604e();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.f18528H || z) {
            return;
        }
        m8603d(true);
    }

    public void setKeyCountIncrement(int i) {
        Assertions.checkArgument(i > 0);
        this.f18521A = i;
        this.f18522B = C1848C.TIME_UNSET;
    }

    public void setKeyTimeIncrement(long j) {
        Assertions.checkArgument(j > 0);
        this.f18521A = -1;
        this.f18522B = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.f18544i.setColor(i);
        invalidate(this.f18536a);
    }

    public void setPlayedColor(int i) {
        this.f18540e.setColor(i);
        invalidate(this.f18536a);
    }

    public void setPosition(long j) {
        if (this.f18531K == j) {
            return;
        }
        this.f18531K = j;
        setContentDescription(getProgressText());
        m8604e();
    }

    public void setScrubberColor(int i) {
        this.f18545j.setColor(i);
        invalidate(this.f18536a);
    }

    public void setUnplayedColor(int i) {
        this.f18542g.setColor(i);
        invalidate(this.f18536a);
    }
}
