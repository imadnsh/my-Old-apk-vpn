package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import com.applovin.impl.adview.AbstractC2516e;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.adview.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2521j extends AbstractC2516e {

    /* renamed from: e */
    private static final Paint f23309e = new Paint(1);

    /* renamed from: f */
    private static final Paint f23310f = new Paint(1);

    /* renamed from: c */
    private final float[] f23311c;

    /* renamed from: d */
    private Path f23312d;

    public C2521j(Context context) {
        super(context);
        this.f23311c = new float[]{30.0f, 30.0f, 50.0f, 50.0f, 30.0f, 70.0f, 55.0f, 30.0f, 75.0f, 50.0f, 55.0f, 70.0f};
        f23309e.setARGB(80, 0, 0, 0);
        Paint paint = f23310f;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // com.applovin.impl.adview.AbstractC2516e
    /* renamed from: a */
    public void mo11754a(int i) {
        setViewScale(i / 30.0f);
        m11776a();
    }

    @Override // com.applovin.impl.adview.AbstractC2516e, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public float getCenter() {
        return getSize() / 2.0f;
    }

    public float getStrokeWidth() {
        return this.f23289a * 2.0f;
    }

    @Override // com.applovin.impl.adview.AbstractC2516e
    public AbstractC2516e.a getStyle() {
        return AbstractC2516e.a.TRANSPARENT_SKIP;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float center = getCenter();
        canvas.drawCircle(center, center, center, f23309e);
        Paint paint = f23310f;
        paint.setStrokeWidth(getStrokeWidth());
        canvas.drawPath(this.f23312d, paint);
    }

    @Override // com.applovin.impl.adview.AbstractC2516e, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* renamed from: a */
    private void m11776a() {
        int i = 0;
        while (true) {
            float[] fArr = this.f23311c;
            if (i < fArr.length) {
                fArr[i] = fArr[i] * 0.3f * this.f23289a;
                i++;
            } else {
                Path path = new Path();
                this.f23312d = path;
                float[] fArr2 = this.f23311c;
                path.moveTo(fArr2[0], fArr2[1]);
                Path path2 = this.f23312d;
                float[] fArr3 = this.f23311c;
                path2.lineTo(fArr3[2], fArr3[3]);
                Path path3 = this.f23312d;
                float[] fArr4 = this.f23311c;
                path3.lineTo(fArr4[4], fArr4[5]);
                Path path4 = this.f23312d;
                float[] fArr5 = this.f23311c;
                path4.moveTo(fArr5[6], fArr5[7]);
                Path path5 = this.f23312d;
                float[] fArr6 = this.f23311c;
                path5.lineTo(fArr6[8], fArr6[9]);
                Path path6 = this.f23312d;
                float[] fArr7 = this.f23311c;
                path6.lineTo(fArr7[10], fArr7[11]);
                return;
            }
        }
    }
}
