package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;

/* renamed from: com.ironsource.d5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC4950d5 {

    /* renamed from: com.ironsource.d5$a */
    public interface a {
        /* renamed from: a */
        ISDemandOnlyBannerLayout mo21400a(Activity activity, ISBannerSize iSBannerSize);

        /* renamed from: a */
        void mo21401a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str);

        /* renamed from: e */
        void mo21402e(String str);
    }

    /* renamed from: com.ironsource.d5$b */
    public interface b {
        /* renamed from: a */
        void mo21403a(Activity activity, String str);

        /* renamed from: a */
        void mo21404a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener);

        /* renamed from: b */
        void mo21405b(Activity activity, String str, String str2);

        /* renamed from: c */
        void mo21406c(String str);

        /* renamed from: d */
        boolean mo21407d(String str);
    }

    /* renamed from: com.ironsource.d5$c */
    public interface c {
        /* renamed from: a */
        void mo21408a(Activity activity, String str, String str2);

        /* renamed from: a */
        void mo21409a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener);

        /* renamed from: a */
        void mo21410a(String str);

        /* renamed from: b */
        void mo21411b(Activity activity, String str);

        /* renamed from: h */
        boolean mo21412h(String str);
    }

    /* renamed from: a */
    String mo21399a(Context context);
}
