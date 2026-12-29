package com.applovin.impl.adview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {

    /* renamed from: a */
    private final long f23194a;

    /* renamed from: b */
    private final int f23195b;

    /* renamed from: c */
    private final int f23196c;

    /* renamed from: d */
    private final ClickRecognitionState f23197d;

    /* renamed from: e */
    private long f23198e;

    /* renamed from: f */
    private PointF f23199f;

    /* renamed from: g */
    private boolean f23200g;

    /* renamed from: h */
    private final Context f23201h;

    /* renamed from: i */
    private final OnClickListener f23202i;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(C2782l c2782l, C2548c5 c2548c5, Context context, OnClickListener onClickListener) {
        this.f23194a = ((Long) c2782l.m14652a(C2548c5.f23647c0)).longValue();
        this.f23195b = ((Integer) c2782l.m14652a(C2548c5.f23656d0)).intValue();
        this.f23196c = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23692h0)).intValue());
        this.f23197d = ClickRecognitionState.values()[((Integer) c2782l.m14652a(c2548c5)).intValue()];
        this.f23201h = context;
        this.f23202i = onClickListener;
    }

    /* renamed from: a */
    private void m11586a(View view, MotionEvent motionEvent) {
        this.f23202i.onClick(view, motionEvent);
        this.f23200g = true;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.f23200g && this.f23197d == ClickRecognitionState.ACTION_POINTER_UP) {
                    m11586a(view, motionEvent);
                }
            } else if (!this.f23200g && this.f23197d == ClickRecognitionState.ACTION_UP) {
                m11586a(view, motionEvent);
            } else if (this.f23197d == ClickRecognitionState.DISABLED) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.f23198e;
                float m11585a = m11585a(this.f23199f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.f23200g) {
                    long j = this.f23194a;
                    if ((j < 0 || elapsedRealtime < j) && ((i = this.f23195b) < 0 || m11585a < i)) {
                        m11586a(view, motionEvent);
                    }
                }
            }
        } else if (this.f23197d != ClickRecognitionState.ACTION_DOWN) {
            this.f23198e = SystemClock.elapsedRealtime();
            this.f23199f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f23200g = false;
        } else if (m11587a(motionEvent)) {
            m11586a(view, motionEvent);
        }
        return true;
    }

    /* renamed from: a */
    private float m11585a(PointF pointF, PointF pointF2) {
        float f = pointF.x - pointF2.x;
        float f2 = pointF.y - pointF2.y;
        return m11584a((float) Math.sqrt((f2 * f2) + (f * f)));
    }

    /* renamed from: a */
    private float m11584a(float f) {
        return f / this.f23201h.getResources().getDisplayMetrics().density;
    }

    /* renamed from: a */
    private boolean m11587a(MotionEvent motionEvent) {
        if (this.f23196c <= 0) {
            return true;
        }
        Point m13652b = AbstractC2710p0.m13652b(this.f23201h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = this.f23196c;
        float f = i;
        return rawX >= f && rawY >= f && rawX <= ((float) (m13652b.x - i)) && rawY <= ((float) (m13652b.y - i));
    }
}
