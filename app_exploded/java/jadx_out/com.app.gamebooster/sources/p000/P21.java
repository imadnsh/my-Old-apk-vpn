package p000;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P21 extends RemoteCallbackList {

    /* renamed from: a */
    public final /* synthetic */ MultiInstanceInvalidationService f11318a;

    public P21(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f11318a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        AbstractC10379bz0.m10865q((InterfaceC12792qn0) iInterface, "callback");
        AbstractC10379bz0.m10865q(obj, "cookie");
        this.f11318a.f21491b.remove((Integer) obj);
    }
}
