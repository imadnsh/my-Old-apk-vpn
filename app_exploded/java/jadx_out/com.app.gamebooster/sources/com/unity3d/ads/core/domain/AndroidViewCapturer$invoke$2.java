package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.services.core.properties.ClientProperties;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC9327Mm1;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2", m28806f = "AndroidViewCapturer.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Landroid/graphics/Bitmap;", "<anonymous>", "(LSG;)Landroid/graphics/Bitmap;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidViewCapturer$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ View $view;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AndroidViewCapturer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewCapturer$invoke$2(AndroidViewCapturer androidViewCapturer, View view, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidViewCapturer;
        this.$view = view;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidViewCapturer$invoke$2(this.this$0, this.$view, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidViewCapturer$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        CurrentActivityDataSource currentActivityDataSource;
        Activity activity;
        Window window;
        Activity activity2;
        Activity currentActivity;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        i = this.this$0.sdkInt;
        if (i < 26) {
            StringBuilder sb = new StringBuilder("Screen capture requires API 26+ (got ");
            i2 = this.this$0.sdkInt;
            sb.append(i2);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        int width = this.$view.getWidth();
        int height = this.$view.getHeight();
        if (width <= 0 || height <= 0) {
            throw new IllegalStateException(("Target view not laid out yet (" + width + 'x' + height + ')').toString());
        }
        currentActivityDataSource = this.this$0.currentActivityDataSource;
        if (currentActivityDataSource == null || (currentActivity = currentActivityDataSource.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
            activity = this.this$0.activity(this.$view);
            window = activity != null ? activity.getWindow() : null;
            if (window == null) {
                AndroidViewCapturer androidViewCapturer = this.this$0;
                View rootView = this.$view.getRootView();
                AbstractC10379bz0.m10864p(rootView, "getRootView(...)");
                activity2 = androidViewCapturer.activity(rootView);
                window = activity2 != null ? activity2.getWindow() : null;
                if (window == null) {
                    Activity activity3 = ClientProperties.getActivity();
                    window = activity3 != null ? activity3.getWindow() : null;
                    if (window == null) {
                        throw new IllegalStateException("No window available to capture the ad view");
                    }
                }
            }
        }
        int[] iArr = new int[2];
        this.$view.getLocationInWindow(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        Rect rect = new Rect(i4, i5, i4 + width, i5 + height);
        final Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.L$0 = window;
        this.L$1 = rect;
        this.L$2 = createBitmap;
        this.label = 1;
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
        c7770nu.m32863t();
        PixelCopy.request(window, rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.unity3d.ads.core.domain.AndroidViewCapturer$invoke$2$2$1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i6) {
                if (i6 == 0) {
                    InterfaceC7640lu.this.resumeWith(createBitmap);
                } else {
                    InterfaceC7640lu.this.resumeWith(AbstractC13426uh0.m34972o(new IllegalStateException(AbstractC9327Mm1.m4805l(i6, "PixelCopy failed with result "))));
                }
            }
        }, new Handler(Looper.getMainLooper()));
        Object m32862s = c7770nu.m32862s();
        return m32862s == enumC1281TG ? enumC1281TG : m32862s;
    }
}
