package com.ironsource;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

/* renamed from: com.ironsource.xd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5426xd extends Drawable {

    /* renamed from: a */
    private final View f38208a;

    /* renamed from: b */
    private final Paint f38209b;

    public C5426xd(View view, int i) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f38208a = view;
        Paint paint = new Paint();
        paint.setColor(i);
        this.f38209b = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        float width = getBounds().width();
        float height = getBounds().height();
        float paddingLeft = this.f38208a.getPaddingLeft();
        float paddingTop = this.f38208a.getPaddingTop();
        float paddingRight = width - this.f38208a.getPaddingRight();
        float paddingBottom = height - this.f38208a.getPaddingBottom();
        if (paddingTop > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            canvas2 = canvas;
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, paddingTop, this.f38209b);
            f = 0.0f;
            f2 = paddingTop;
        } else {
            canvas2 = canvas;
            f = 0.0f;
            f2 = paddingTop;
        }
        if (paddingBottom < height) {
            f3 = paddingBottom;
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, width, height, this.f38209b);
        } else {
            f3 = paddingBottom;
        }
        if (paddingLeft > f) {
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, paddingLeft, f3, this.f38209b);
        }
        float f4 = f2;
        if (paddingRight < width) {
            canvas2.drawRect(paddingRight, f4, width, f3, this.f38209b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC7607lR
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f38209b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f38209b.setColorFilter(colorFilter);
    }
}
