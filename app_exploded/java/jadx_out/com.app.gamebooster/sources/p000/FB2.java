package p000;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class FB2 implements IBinder.DeathRecipient {

    /* renamed from: a */
    public final /* synthetic */ int f4078a;

    /* renamed from: b */
    public final /* synthetic */ Object f4079b;

    public /* synthetic */ FB2(Object obj, int i) {
        this.f4078a = i;
        this.f4079b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f4078a) {
            case 0:
                GB2 gb2 = (GB2) this.f4079b;
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(gb2.f4826c));
                }
                ArrayList arrayList = gb2.f4827d;
                synchronized (arrayList) {
                    arrayList.clear();
                }
                gb2.m2507c(new DB2(gb2, 1));
                return;
            case 1:
                C13358uC2 c13358uC2 = (C13358uC2) this.f4079b;
                c13358uC2.f58285b.m33171c("reportBinderDeath", new Object[0]);
                if (c13358uC2.f58292i.get() != null) {
                    throw new ClassCastException();
                }
                c13358uC2.f58285b.m33171c("%s : Binder has died.", c13358uC2.f58286c);
                Iterator it = c13358uC2.f58287d.iterator();
                while (it.hasNext()) {
                    AbstractRunnableC11236hC2 abstractRunnableC11236hC2 = (AbstractRunnableC11236hC2) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(c13358uC2.f58286c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource = abstractRunnableC11236hC2.f46163a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(remoteException);
                    }
                }
                c13358uC2.f58287d.clear();
                synchronized (c13358uC2.f58289f) {
                    c13358uC2.m34857c();
                }
                return;
            default:
                C13847xC2 c13847xC2 = (C13847xC2) this.f4079b;
                c13847xC2.f60217b.m34518a("reportBinderDeath", new Object[0]);
                if (c13847xC2.f60224i.get() != null) {
                    throw new ClassCastException();
                }
                c13847xC2.f60217b.m34518a("%s : Binder has died.", c13847xC2.f60218c);
                Iterator it2 = c13847xC2.f60219d.iterator();
                while (it2.hasNext()) {
                    AbstractRunnableC12051mC2 abstractRunnableC12051mC2 = (AbstractRunnableC12051mC2) it2.next();
                    RemoteException remoteException2 = new RemoteException(String.valueOf(c13847xC2.f60218c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource2 = abstractRunnableC12051mC2.f52202a;
                    if (taskCompletionSource2 != null) {
                        taskCompletionSource2.trySetException(remoteException2);
                    }
                }
                c13847xC2.f60219d.clear();
                synchronized (c13847xC2.f60221f) {
                    c13847xC2.m35672d();
                }
                return;
        }
    }
}
