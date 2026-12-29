package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.NativeAdViewHolder;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.zb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5460zb extends FrameLayout implements NativeAdViewBinderInterface {

    /* renamed from: a */
    private final NativeAdViewHolder f38385a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5460zb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC10379bz0.m10865q(context, "context");
        this.f38385a = new NativeAdViewHolder();
    }

    /* renamed from: a */
    public final void m24959a(C5405wb c5405wb) {
        AbstractC10379bz0.m10865q(c5405wb, "nativeAd");
        List<View> m24957a = m24957a(this);
        removeAllViews();
        FrameLayout frameLayout = new FrameLayout(getContext());
        m24958a(frameLayout, m24957a);
        AdapterNativeAdViewBinder m24598f = c5405wb.m24598f();
        if (m24598f != null) {
            m24598f.setBodyView(this.f38385a.getBodyView());
            m24598f.setMediaView(this.f38385a.getMediaView());
            m24598f.setCallToActionView(this.f38385a.getCallToActionView());
            m24598f.setTitleView(this.f38385a.getTitleView());
            m24598f.setIconView(this.f38385a.getIconView());
            m24598f.setAdvertiserView(this.f38385a.getAdvertiserView());
            m24598f.setNativeAdView(frameLayout);
            addView(m24598f.getNetworkNativeAdView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setAdvertiserView(View view) {
        this.f38385a.setAdvertiserView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setBodyView(View view) {
        this.f38385a.setBodyView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setCallToActionView(View view) {
        this.f38385a.setCallToActionView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setIconView(View view) {
        this.f38385a.setIconView(view);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setMediaView(LevelPlayMediaView levelPlayMediaView) {
        this.f38385a.setMediaView(levelPlayMediaView);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdViewBinderInterface
    public void setTitleView(View view) {
        this.f38385a.setTitleView(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5460zb(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f38385a = new NativeAdViewHolder();
    }

    /* renamed from: a */
    private final void m24958a(ViewGroup viewGroup, List<? extends View> list) {
        Iterator<? extends View> it = list.iterator();
        while (it.hasNext()) {
            viewGroup.addView(it.next());
        }
    }

    /* renamed from: a */
    private final List<View> m24957a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            AbstractC10379bz0.m10862n(childAt);
            arrayList.add(childAt);
        }
        return arrayList;
    }
}
