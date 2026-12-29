package com.vungle.ads.internal.p022ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.nativead.NativeVideoListener;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

/* renamed from: com.vungle.ads.internal.ui.view.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C6325e extends RelativeLayout {

    /* renamed from: a */
    public final C6252r1 f42692a;

    /* renamed from: b */
    public ImageView f42693b;

    /* renamed from: c */
    public NativeVideoListener f42694c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6325e(Context context, C6252r1 c6252r1) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6252r1, RedirectEvent.f40731i);
        this.f42692a = c6252r1;
        ImageView imageView = new ImageView(context);
        this.f42693b = imageView;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        imageView.setLayoutParams(layoutParams);
        imageView.setAdjustViewBounds(true);
        addView(imageView);
    }

    /* renamed from: a */
    public void mo28443a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        ImageView imageView = this.f42693b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.f42692a.m28305c(this.f42693b);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final ImageView getImageView$vungle_ads_release() {
        return this.f42693b;
    }

    public final C6252r1 getInternal() {
        return this.f42692a;
    }

    public final NativeVideoListener getNativeVideoListener() {
        return this.f42694c;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setImageView$vungle_ads_release(ImageView imageView) {
        this.f42693b = imageView;
    }

    public final void setNativeVideoListener(NativeVideoListener nativeVideoListener) {
        this.f42694c = nativeVideoListener;
    }

    /* renamed from: a */
    public void mo28442a() {
        removeAllViews();
        try {
            ImageView imageView = this.f42693b;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        ImageView imageView2 = this.f42693b;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
    }
}
