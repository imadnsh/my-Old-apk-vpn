package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;

/* renamed from: tC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13195tC2 extends AbstractRunnableC12051mC2 {

    /* renamed from: b */
    public final /* synthetic */ IBinder f57620b;

    /* renamed from: c */
    public final /* synthetic */ N21 f57621c;

    public C13195tC2(N21 n21, IBinder iBinder) {
        this.f57621c = n21;
        this.f57620b = iBinder;
    }

    @Override // p000.AbstractRunnableC12051mC2
    /* renamed from: a */
    public final void mo31889a() {
        XB2 mb2;
        C13847xC2 c13847xC2 = (C13847xC2) this.f57621c.f9841b;
        int i = QB2.f12292b;
        IBinder iBinder = this.f57620b;
        if (iBinder == null) {
            mb2 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            mb2 = queryLocalInterface instanceof XB2 ? (XB2) queryLocalInterface : new MB2(iBinder);
        }
        c13847xC2.f60228m = mb2;
        c13847xC2.f60217b.m34518a("linkToDeath", new Object[0]);
        try {
            c13847xC2.f60228m.asBinder().linkToDeath(c13847xC2.f60225j, 0);
        } catch (RemoteException e) {
            C13154sz0 c13154sz0 = c13847xC2.f60217b;
            Object[] objArr = new Object[0];
            c13154sz0.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                AbstractC6925S.m30752i("PlayCore", C13154sz0.m34517c(c13154sz0.f57455a, "linkToDeath failed", objArr), e);
            }
        }
        c13847xC2.f60222g = false;
        Iterator it = c13847xC2.f60219d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        c13847xC2.f60219d.clear();
    }
}
