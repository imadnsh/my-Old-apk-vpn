package p000;

import com.facebook.react.modules.appearance.AppearanceModule;
import com.vungle.ads.internal.ilrd.C5958b;

/* renamed from: ah */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC1772ah implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f20237a;

    /* renamed from: b */
    public final /* synthetic */ String f20238b;

    public /* synthetic */ RunnableC1772ah(String str, int i) {
        this.f20237a = i;
        this.f20238b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20237a) {
            case 0:
                AppearanceModule.setColorScheme$lambda$0(this.f20238b);
                break;
            default:
                C5958b.m27806a(this.f20238b);
                break;
        }
    }
}
