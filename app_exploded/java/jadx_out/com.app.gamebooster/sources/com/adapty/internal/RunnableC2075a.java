package com.adapty.internal;

import com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1;
import com.adapty.internal.AdaptyInternal$onProfileUpdatedListener$1;
import com.adapty.listeners.OnInstallationDetailsListener;
import com.adapty.listeners.OnProfileUpdatedListener;
import com.adapty.models.AdaptyProfile;
import com.adapty.utils.AdaptyResult;

/* renamed from: com.adapty.internal.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC2075a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22787a;

    /* renamed from: b */
    public final /* synthetic */ Object f22788b;

    /* renamed from: c */
    public final /* synthetic */ Object f22789c;

    public /* synthetic */ RunnableC2075a(int i, Object obj, Object obj2) {
        this.f22787a = i;
        this.f22788b = obj;
        this.f22789c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22787a) {
            case 0:
                AdaptyInternal$onInstallationDetailsListener$1.C20612.invokeSuspend$lambda$1((OnInstallationDetailsListener) this.f22788b, (AdaptyResult) this.f22789c);
                break;
            default:
                AdaptyInternal$onProfileUpdatedListener$1.C20632.invokeSuspend$lambda$0((OnProfileUpdatedListener) this.f22788b, (AdaptyProfile) this.f22789c);
                break;
        }
    }
}
