package com.applovin.impl.adview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.adview.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2516e extends View {

    /* renamed from: a */
    protected float f23289a;

    /* renamed from: b */
    protected final Context f23290b;

    /* renamed from: com.applovin.impl.adview.e$a */
    public enum a {
        WHITE_ON_BLACK(0),
        WHITE_ON_TRANSPARENT(1),
        INVISIBLE(2),
        TRANSPARENT_SKIP(3);


        /* renamed from: a */
        private final int f23296a;

        a(int i) {
            this.f23296a = i;
        }

        /* renamed from: b */
        public int m11756b() {
            return this.f23296a;
        }
    }

    public AbstractC2516e(Context context) {
        super(context);
        this.f23289a = 1.0f;
        this.f23290b = context;
    }

    /* renamed from: a */
    public void mo11754a(int i) {
        setViewScale(i / 30.0f);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) getSize();
            layoutParams.height = (int) getSize();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public float getSize() {
        return this.f23289a * 30.0f;
    }

    public abstract a getStyle();

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setViewScale(float f) {
        this.f23289a = f;
    }

    /* renamed from: a */
    public static AbstractC2516e m11753a(a aVar, Context context) {
        if (aVar.equals(a.INVISIBLE)) {
            return new C2519h(context);
        }
        if (aVar.equals(a.WHITE_ON_TRANSPARENT)) {
            return new C2520i(context);
        }
        if (aVar.equals(a.TRANSPARENT_SKIP)) {
            return new C2521j(context);
        }
        return new C2524m(context);
    }
}
