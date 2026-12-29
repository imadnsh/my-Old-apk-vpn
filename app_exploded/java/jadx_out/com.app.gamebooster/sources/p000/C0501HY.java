package p000;

import java.util.ArrayList;
import java.util.TimerTask;

/* renamed from: HY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0501HY extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ C0235DY f5841a;

    /* renamed from: b */
    public final /* synthetic */ String f5842b;

    public C0501HY(C0235DY c0235dy, String str) {
        this.f5841a = c0235dy;
        this.f5842b = str;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        C0235DY c0235dy = this.f5841a;
        ArrayList arrayList = c0235dy.f2721d;
        String str = this.f5842b;
        arrayList.remove(str);
        c0235dy.f2720c.m2065a(new C0435GY(str));
    }
}
