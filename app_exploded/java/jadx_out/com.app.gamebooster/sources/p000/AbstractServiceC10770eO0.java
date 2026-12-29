package p000;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* renamed from: eO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractServiceC10770eO0 extends Service implements XN0 {

    /* renamed from: a */
    public final C12555pI1 f44073a = new C12555pI1(this);

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        return (ZN0) this.f44073a.f54706b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        C12555pI1 c12555pI1 = this.f44073a;
        c12555pI1.getClass();
        c12555pI1.m33203o(EN0.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C12555pI1 c12555pI1 = this.f44073a;
        c12555pI1.getClass();
        c12555pI1.m33203o(EN0.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C12555pI1 c12555pI1 = this.f44073a;
        c12555pI1.getClass();
        c12555pI1.m33203o(EN0.ON_STOP);
        c12555pI1.m33203o(EN0.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        C12555pI1 c12555pI1 = this.f44073a;
        c12555pI1.getClass();
        c12555pI1.m33203o(EN0.ON_START);
        super.onStart(intent, i);
    }
}
