package com.vungle.ads.internal.p022ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.nativead.InterfaceC6388a;
import com.vungle.ads.nativead.NativeVideoListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m32050d2 = {"Lcom/vungle/ads/internal/ui/view/MediaView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/vungle/ads/nativead/a;", "getVideoControl", "()Lcom/vungle/ads/nativead/a;", "Lcom/vungle/ads/nativead/NativeVideoListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LTi2;", "setNativeVideoListener", "(Lcom/vungle/ads/nativead/NativeVideoListener;)V", "getDuration", "()I", "getCurrentTime", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MediaView extends RelativeLayout {

    /* renamed from: a */
    public NativeVideoListener f42663a;

    /* renamed from: b */
    public C6325e f42664b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    private final InterfaceC6388a getVideoControl() {
        ViewParent viewParent = this.f42664b;
        if (viewParent instanceof InterfaceC6388a) {
            return (InterfaceC6388a) viewParent;
        }
        return null;
    }

    /* renamed from: a */
    public final void m28421a(C6252r1 c6252r1) {
        AbstractC10379bz0.m10865q(c6252r1, RedirectEvent.f40731i);
        if (c6252r1.m28315r()) {
            if (this.f42664b == null) {
                Context context = getContext();
                AbstractC10379bz0.m10864p(context, "context");
                C6333m c6333m = new C6333m(context, c6252r1);
                c6333m.setNativeVideoListener(this.f42663a);
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
                c6003m2.m27871a((Long) 1L);
                AnalyticsClient.m27563a(analyticsClient, c6003m2, c6252r1.m28400e(), 4);
                this.f42664b = c6333m;
            }
        } else if (this.f42664b == null) {
            Context context2 = getContext();
            AbstractC10379bz0.m10864p(context2, "context");
            C6325e c6325e = new C6325e(context2, c6252r1);
            AnalyticsClient analyticsClient2 = AnalyticsClient.INSTANCE;
            C6003m2 c6003m22 = new C6003m2(Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE);
            c6003m22.m27871a((Long) 2L);
            AnalyticsClient.m27563a(analyticsClient2, c6003m22, c6252r1.m28400e(), 4);
            this.f42664b = c6325e;
        }
        C6325e c6325e2 = this.f42664b;
        if (c6325e2 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            c6325e2.setLayoutParams(layoutParams);
            if (!AbstractC10379bz0.m10859k(c6325e2.getParent(), this)) {
                ViewGroup viewGroup = (ViewGroup) c6325e2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(c6325e2);
                }
                addView(c6325e2);
            }
            Context context3 = getContext();
            AbstractC10379bz0.m10864p(context3, "context");
            c6325e2.mo28443a(context3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final int getCurrentTime() {
        InterfaceC6388a videoControl = getVideoControl();
        return (videoControl != null ? ((C6333m) videoControl).getCurrentTime() : 0) / 1000;
    }

    public final int getDuration() {
        InterfaceC6388a videoControl = getVideoControl();
        return (videoControl != null ? ((C6333m) videoControl).getDuration() : 0) / 1000;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setNativeVideoListener(NativeVideoListener listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f42663a = listener;
        C6325e c6325e = this.f42664b;
        C6333m c6333m = c6325e instanceof C6333m ? (C6333m) c6325e : null;
        if (c6333m == null) {
            return;
        }
        c6333m.setNativeVideoListener(listener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    public /* synthetic */ MediaView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC10379bz0.m10865q(context, "context");
    }

    /* renamed from: a */
    public final void m28420a() {
        setOnClickListener(null);
        setOnTouchListener(null);
        removeAllViews();
        C6325e c6325e = this.f42664b;
        if (c6325e != null) {
            c6325e.mo28442a();
        }
        this.f42664b = null;
    }
}
