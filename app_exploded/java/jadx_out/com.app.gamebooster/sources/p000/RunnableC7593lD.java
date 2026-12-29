package p000;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.C5890u;
import java.util.Map;

/* renamed from: lD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7593lD implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51408a = 0;

    /* renamed from: b */
    public final /* synthetic */ Map f51409b;

    /* renamed from: c */
    public final /* synthetic */ C5890u f51410c;

    public /* synthetic */ RunnableC7593lD(C5890u c5890u, Map map) {
        this.f51410c = c5890u;
        this.f51409b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51408a) {
            case 0:
                ConfigManager.m27583a(this.f51410c, this.f51409b);
                break;
            default:
                ConfigManager.m27586a(this.f51409b, this.f51410c);
                break;
        }
    }

    public /* synthetic */ RunnableC7593lD(Map map, C5890u c5890u) {
        this.f51409b = map;
        this.f51410c = c5890u;
    }
}
