package p000;

import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: cf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC2032cf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22693a;

    /* renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C7823of f22694b;

    public /* synthetic */ RunnableC2032cf(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of, int i) {
        this.f22693a = i;
        this.f22694b = layoutInflaterFactory2C7823of;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f22693a) {
            case 0:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f22694b;
                if ((layoutInflaterFactory2C7823of.f54155a0 & 1) != 0) {
                    layoutInflaterFactory2C7823of.m33048w(0);
                }
                if ((layoutInflaterFactory2C7823of.f54155a0 & 4096) != 0) {
                    layoutInflaterFactory2C7823of.m33048w(108);
                }
                layoutInflaterFactory2C7823of.f54154Z = false;
                layoutInflaterFactory2C7823of.f54155a0 = 0;
                break;
            default:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of2 = this.f22694b;
                layoutInflaterFactory2C7823of2.f54176w.showAtLocation(layoutInflaterFactory2C7823of2.f54175v, 55, 0, 0);
                Ko2 ko2 = layoutInflaterFactory2C7823of2.f54178y;
                if (ko2 != null) {
                    ko2.m4192b();
                }
                if (!layoutInflaterFactory2C7823of2.f54129A || (viewGroup = layoutInflaterFactory2C7823of2.f54130B) == null || !viewGroup.isLaidOut()) {
                    layoutInflaterFactory2C7823of2.f54175v.setAlpha(1.0f);
                    layoutInflaterFactory2C7823of2.f54175v.setVisibility(0);
                    break;
                } else {
                    layoutInflaterFactory2C7823of2.f54175v.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    Ko2 m35842b = AbstractC13935xn2.m35842b(layoutInflaterFactory2C7823of2.f54175v);
                    m35842b.m4191a(1.0f);
                    layoutInflaterFactory2C7823of2.f54178y = m35842b;
                    m35842b.m4194d(new C6447df(this, 0));
                    break;
                }
        }
    }
}
