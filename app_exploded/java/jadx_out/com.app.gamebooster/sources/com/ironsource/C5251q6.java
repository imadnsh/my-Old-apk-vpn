package com.ironsource;

import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.q6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5251q6 implements InterfaceC5018gd {

    /* renamed from: a */
    private InterfaceC5270r6 f37066a;

    /* renamed from: b */
    private WeakReference<InterfaceC5289s6> f37067b = new WeakReference<>(null);

    /* renamed from: com.ironsource.q6$a */
    public static final class a {

        /* renamed from: a */
        public static final a f37068a = new a();

        /* renamed from: b */
        public static final String f37069b = "impressions";

        private a() {
        }
    }

    /* renamed from: a */
    public final void m23452a(InterfaceC5270r6 interfaceC5270r6) {
        AbstractC10379bz0.m10865q(interfaceC5270r6, "loadListener");
        this.f37066a = interfaceC5270r6;
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialAdRewarded(String str, int i) {
        InterfaceC5289s6 interfaceC5289s6 = this.f37067b.get();
        if (interfaceC5289s6 != null) {
            interfaceC5289s6.onAdInstanceDidReward(str, i);
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialClick() {
        InterfaceC5289s6 interfaceC5289s6 = this.f37067b.get();
        if (interfaceC5289s6 != null) {
            interfaceC5289s6.onAdInstanceDidClick();
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialClose() {
        InterfaceC5289s6 interfaceC5289s6 = this.f37067b.get();
        if (interfaceC5289s6 != null) {
            interfaceC5289s6.onAdInstanceDidDismiss();
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialEventNotificationReceived(String str, JSONObject jSONObject) {
        InterfaceC5289s6 interfaceC5289s6;
        if (!AbstractC10379bz0.m10859k(str, "impressions") || (interfaceC5289s6 = this.f37067b.get()) == null) {
            return;
        }
        interfaceC5289s6.onAdInstanceDidBecomeVisible();
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialInitFailed(String str) {
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialInitSuccess() {
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialLoadFailed(String str) {
        AbstractC10379bz0.m10865q(str, "description");
        InterfaceC5270r6 interfaceC5270r6 = this.f37066a;
        if (interfaceC5270r6 != null) {
            interfaceC5270r6.mo19486a(str);
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialLoadSuccess(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        InterfaceC5270r6 interfaceC5270r6 = this.f37066a;
        if (interfaceC5270r6 != null) {
            interfaceC5270r6.mo19484a(c4955da);
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialOpen() {
        InterfaceC5289s6 interfaceC5289s6 = this.f37067b.get();
        if (interfaceC5289s6 != null) {
            interfaceC5289s6.onAdInstanceDidShow();
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialShowFailed(String str) {
        InterfaceC5289s6 interfaceC5289s6 = this.f37067b.get();
        if (interfaceC5289s6 != null) {
            interfaceC5289s6.mo19333a(str);
        }
    }

    @Override // com.ironsource.InterfaceC5018gd
    public void onInterstitialShowSuccess() {
    }

    /* renamed from: a */
    public final void m23453a(InterfaceC5289s6 interfaceC5289s6) {
        AbstractC10379bz0.m10865q(interfaceC5289s6, "showListener");
        this.f37067b = new WeakReference<>(interfaceC5289s6);
    }
}
