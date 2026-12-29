package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import com.applovin.impl.adview.AbstractC2516e;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.adview.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2520i extends AbstractC2516e {

    /* renamed from: c */
    private static final Paint f23307c = new Paint(1);

    /* renamed from: d */
    private static final Paint f23308d = new Paint(1);

    public C2520i(Context context) {
        super(context);
        f23307c.setARGB(80, 0, 0, 0);
        Paint paint = f23308d;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // com.applovin.impl.adview.AbstractC2516e
    /* renamed from: a */
    public void mo11754a(int i) {
        setViewScale(i / 30.0f);
    }

    @Override // com.applovin.impl.adview.AbstractC2516e, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public float getCenter() {
        return getSize() / 2.0f;
    }

    public float getCrossOffset() {
        return this.f23289a * 8.0f;
    }

    public float getStrokeWidth() {
        return this.f23289a * 2.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC2516e
    public AbstractC2516e.a getStyle() {
        return AbstractC2516e.a.WHITE_ON_TRANSPARENT;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, f23307c);
        float crossOffset = getCrossOffset();
        float size = getSize() - crossOffset;
        Paint paint = f23308d;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawLine(crossOffset, crossOffset, size, size, paint);
        canvas.drawLine(crossOffset, size, size, crossOffset, paint);
    }

    @Override // com.applovin.impl.adview.AbstractC2516e, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
