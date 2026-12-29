package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Process;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q22 implements R22, InterfaceC7970qd, Nw2, InterfaceC12866rB2 {

    /* renamed from: a */
    public final Object f12171a;

    public /* synthetic */ Q22(Object obj) {
        this.f12171a = obj;
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        EDebug.m27038l("SCLocationHelper:requestOneTimeLocation():onFailed: " + str);
        C13479uy2 c13479uy2 = (C13479uy2) this.f12171a;
        Dh2 dh2 = c13479uy2.f58765e;
        if (dh2 != null) {
            dh2.mo1236a(str);
        }
        c13479uy2.mo5075a();
    }

    @Override // p000.InterfaceC7970qd
    public InterfaceC11877l90 get(int i) {
        return (C13347u90) this.f12171a;
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        EDebug.m27038l("SCLocationHelper:requestOneTimeLocation():onNewLocation");
        C13479uy2 c13479uy2 = (C13479uy2) this.f12171a;
        Dh2 dh2 = c13479uy2.f58765e;
        if (dh2 != null) {
            dh2.mo1250n(location);
        }
        c13479uy2.mo5075a();
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        Context context = ((C7437iw) ((Dh2) this.f12171a).f2856a).f49648a;
        GD0.m2525g(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat("AppUpdateListenerRegistry");
        new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
        LB2 lb2 = new LB2();
        new HashSet();
        context.getApplicationContext();
        return lb2;
    }

    public Q22() {
        this.f12171a = new C1162RP(0);
    }

    public Q22(float f, float f2) {
        this.f12171a = new C13347u90(f, f2, 0.01f);
    }
}
