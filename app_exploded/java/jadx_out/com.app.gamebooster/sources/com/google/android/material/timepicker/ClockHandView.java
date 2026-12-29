package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC7547kd;
import p000.AbstractC8978Ga2;
import p000.AbstractC9615Rv1;
import p000.C0933Ny;
import p000.InterfaceC0999Oy;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class ClockHandView extends View {

    /* renamed from: n */
    public static final /* synthetic */ int f27271n = 0;

    /* renamed from: a */
    public final ValueAnimator f27272a;

    /* renamed from: b */
    public boolean f27273b;

    /* renamed from: c */
    public final ArrayList f27274c;

    /* renamed from: d */
    public final int f27275d;

    /* renamed from: e */
    public final float f27276e;

    /* renamed from: f */
    public final Paint f27277f;

    /* renamed from: g */
    public final RectF f27278g;

    /* renamed from: h */
    public final int f27279h;

    /* renamed from: i */
    public float f27280i;

    /* renamed from: j */
    public boolean f27281j;

    /* renamed from: k */
    public double f27282k;

    /* renamed from: l */
    public int f27283l;

    /* renamed from: m */
    public int f27284m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969528);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f27272a = valueAnimator;
        this.f27274c = new ArrayList();
        Paint paint = new Paint();
        this.f27277f = paint;
        this.f27278g = new RectF();
        this.f27284m = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13488i, 2130969528, 2132018707);
        AbstractC8978Ga2.m2691d0(context, 2130969590, 200);
        AbstractC8978Ga2.m2693e0(context, 2130969606, AbstractC7547kd.f51028b);
        this.f27283l = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f27275d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f27279h = getResources().getDimensionPixelSize(2131166041);
        this.f27276e = r5.getDimensionPixelSize(2131166039);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m16487b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i = ClockHandView.f27271n;
                ClockHandView.this.m16488c(((Float) valueAnimator2.getAnimatedValue()).floatValue());
            }
        });
        valueAnimator.addListener(new C0933Ny());
    }

    /* renamed from: a */
    public final int m16486a(int i) {
        return i == 2 ? Math.round(this.f27283l * 0.66f) : this.f27283l;
    }

    /* renamed from: b */
    public final void m16487b(float f) {
        this.f27272a.cancel();
        m16488c(f);
    }

    /* renamed from: c */
    public final void m16488c(float f) {
        float f2 = f % 360.0f;
        this.f27280i = f2;
        this.f27282k = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float m16486a = m16486a(this.f27284m);
        float cos = (((float) Math.cos(this.f27282k)) * m16486a) + width;
        float sin = (m16486a * ((float) Math.sin(this.f27282k))) + height;
        float f3 = this.f27275d;
        this.f27278g.set(cos - f3, sin - f3, cos + f3, sin + f3);
        Iterator it = this.f27274c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((InterfaceC0999Oy) it.next());
            if (Math.abs(clockFaceView.f27261G - f2) > 0.001f) {
                clockFaceView.f27261G = f2;
                clockFaceView.m16485n();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float m16486a = m16486a(this.f27284m);
        float cos = (((float) Math.cos(this.f27282k)) * m16486a) + f;
        float f2 = height;
        float sin = (m16486a * ((float) Math.sin(this.f27282k))) + f2;
        Paint paint = this.f27277f;
        paint.setStrokeWidth(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawCircle(cos, sin, this.f27275d, paint);
        double sin2 = Math.sin(this.f27282k);
        paint.setStrokeWidth(this.f27279h);
        canvas.drawLine(f, f2, width + ((int) (Math.cos(this.f27282k) * r2)), height + ((int) (r2 * sin2)), paint);
        canvas.drawCircle(f, f2, this.f27276e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f27272a.isRunning()) {
            return;
        }
        m16487b(this.f27280i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.f27281j = false;
            z = true;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z2 = this.f27281j;
            if (this.f27273b) {
                this.f27284m = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) <= ((float) m16486a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.f27281j;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.f27280i != f;
        if (!z || !z5) {
            if (z5 || z2) {
                m16487b(f);
            }
            this.f27281j = z4 | z3;
            return true;
        }
        z3 = true;
        this.f27281j = z4 | z3;
        return true;
    }
}
