package com.vungle.ads.internal.p022ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.ui.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6338y extends ImageView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6338y(Context context, String str) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "watermark");
        byte[] decode = Base64.decode(str, 0);
        AbstractC10379bz0.m10864p(decode, "overlayBytes");
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
        AbstractC10379bz0.m10864p(decodeByteArray, "overlayBm");
        Resources resources = context.getResources();
        AbstractC10379bz0.m10864p(resources, "context.resources");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, decodeByteArray);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        bitmapDrawable.setTargetDensity(context.getResources().getDisplayMetrics());
        setBackground(bitmapDrawable);
        setClickable(false);
        setFocusable(false);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
