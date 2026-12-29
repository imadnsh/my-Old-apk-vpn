package p000;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class DB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2506a;

    /* renamed from: b */
    public final /* synthetic */ GB2 f2507b;

    public /* synthetic */ DB2(GB2 gb2, int i) {
        this.f2506a = i;
        this.f2507b = gb2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2506a) {
            case 0:
                GB2 gb2 = this.f2507b;
                if (gb2.f4834k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "Unbind from service.");
                    }
                    Context context = gb2.f4825b;
                    N21 n21 = gb2.f4833j;
                    n21.getClass();
                    context.unbindService(n21);
                    gb2.f4829f = false;
                    gb2.f4834k = null;
                    gb2.f4833j = null;
                    ArrayList arrayList = gb2.f4827d;
                    synchronized (arrayList) {
                        arrayList.clear();
                    }
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbind()");
                    gb2.m2506b();
                    return;
                }
                return;
            default:
                GB2 gb22 = this.f2507b;
                if (gb22.f4834k != null) {
                    gb22.f4834k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
                    gb22.m2506b();
                    return;
                }
                return;
        }
    }
}
