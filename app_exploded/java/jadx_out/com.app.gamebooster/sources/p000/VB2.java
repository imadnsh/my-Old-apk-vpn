package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.sentry.android.core.AbstractC6925S;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VB2 extends AbstractRunnableC11236hC2 {

    /* renamed from: b */
    public final /* synthetic */ int f16119b = 1;

    /* renamed from: c */
    public final /* synthetic */ Object f16120c;

    /* renamed from: d */
    public final /* synthetic */ Object f16121d;

    public VB2(N21 n21, IBinder iBinder) {
        this.f16120c = iBinder;
        this.f16121d = n21;
    }

    @Override // p000.AbstractRunnableC11236hC2
    /* renamed from: a */
    public final void mo7594a() {
        HashMap hashMap;
        WB2 wb2 = null;
        switch (this.f16119b) {
            case 0:
                try {
                    C10910fC2 c10910fC2 = (C10910fC2) this.f16121d;
                    WB2 wb22 = c10910fC2.f44817a.f58296m;
                    String str = c10910fC2.f44818b;
                    Bundle bundle = new Bundle();
                    HashMap hashMap2 = AbstractC11073gC2.f45434a;
                    synchronized (AbstractC11073gC2.class) {
                        hashMap = AbstractC11073gC2.f45434a;
                        hashMap.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) hashMap.get("java")).intValue());
                    if (hashMap.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) hashMap.get("native")).intValue());
                    }
                    if (hashMap.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) hashMap.get("unity")).intValue());
                    }
                    C10910fC2 c10910fC22 = (C10910fC2) this.f16121d;
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16120c;
                    String str2 = c10910fC22.f44818b;
                    BinderC10257bC2 binderC10257bC2 = new BinderC10257bC2(c10910fC22, taskCompletionSource);
                    OB2 ob2 = (OB2) wb22;
                    ob2.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    obtain.writeString(str);
                    int i = KB2.f7767a;
                    obtain.writeInt(1);
                    bundle.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(binderC10257bC2);
                    try {
                        ob2.f10722a.transact(2, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    C10910fC2 c10910fC23 = (C10910fC2) this.f16121d;
                    C12538pB0 c12538pB0 = C10910fC2.f44816c;
                    Object[] objArr = {c10910fC23.f44818b};
                    c12538pB0.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        AbstractC6925S.m30752i("PlayCore", C12538pB0.m33168e(c12538pB0.f54630a, "error requesting in-app review for %s", objArr), e);
                    }
                    ((TaskCompletionSource) this.f16120c).trySetException(new RuntimeException(e));
                    return;
                }
            default:
                C13358uC2 c13358uC2 = (C13358uC2) ((N21) this.f16121d).f9841b;
                IBinder iBinder = (IBinder) this.f16120c;
                int i2 = SB2.f13734b;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    wb2 = queryLocalInterface instanceof WB2 ? (WB2) queryLocalInterface : new OB2(iBinder);
                }
                c13358uC2.f58296m = wb2;
                C12538pB0 c12538pB02 = c13358uC2.f58285b;
                c12538pB02.m33171c("linkToDeath", new Object[0]);
                try {
                    c13358uC2.f58296m.asBinder().linkToDeath(c13358uC2.f58293j, 0);
                } catch (RemoteException e2) {
                    Object[] objArr2 = new Object[0];
                    c12538pB02.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        AbstractC6925S.m30752i("PlayCore", C12538pB0.m33168e(c12538pB02.f54630a, "linkToDeath failed", objArr2), e2);
                    }
                }
                c13358uC2.f58290g = false;
                Iterator it = c13358uC2.f58287d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                c13358uC2.f58287d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VB2(C10910fC2 c10910fC2, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f16120c = taskCompletionSource2;
        this.f16121d = c10910fC2;
    }
}
