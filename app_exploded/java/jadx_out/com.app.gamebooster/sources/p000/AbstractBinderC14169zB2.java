package p000;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: zB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractBinderC14169zB2 extends Binder implements IInterface {

    /* renamed from: a */
    public final /* synthetic */ int f61714a;

    public /* synthetic */ AbstractBinderC14169zB2(int i) {
        this.f61714a = i;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.f61714a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3 = 0;
        switch (this.f61714a) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                BinderC12377oC2 binderC12377oC2 = (BinderC12377oC2) this;
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    Parcelable.Creator creator = Bundle.CREATOR;
                    int i4 = HB2.f5550a;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(AbstractC9327Mm1.m4805l(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    binderC12377oC2.f53839d.f56005a.m35671c(binderC12377oC2.f53838c);
                    binderC12377oC2.f53837b.m34518a("onCompleteUpdate", new Object[0]);
                    return true;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                int i5 = HB2.f5550a;
                Bundle bundle = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator2.createFromParcel(parcel) : null);
                int dataAvail2 = parcel.dataAvail();
                if (dataAvail2 > 0) {
                    throw new BadParcelableException(AbstractC9327Mm1.m4805l(dataAvail2, "Parcel data not fully consumed, unread size: "));
                }
                C13847xC2 c13847xC2 = binderC12377oC2.f53839d.f56005a;
                TaskCompletionSource taskCompletionSource = binderC12377oC2.f53838c;
                c13847xC2.m35671c(taskCompletionSource);
                binderC12377oC2.f53837b.m34518a("onRequestInfo", new Object[0]);
                if (bundle.getInt("error.code", -2) != 0) {
                    taskCompletionSource.trySetException(new InstallException(bundle.getInt("error.code", -2)));
                    return true;
                }
                C12869rC2 c12869rC2 = binderC12377oC2.f53840e;
                int i6 = bundle.getInt("version.code", -1);
                int i7 = bundle.getInt("update.availability");
                bundle.getInt("install.status", 0);
                if (bundle.getInt("client.version.staleness", -1) != -1) {
                    bundle.getInt("client.version.staleness");
                }
                bundle.getInt("in.app.update.priority", 0);
                bundle.getLong("bytes.downloaded");
                bundle.getLong("total.bytes.to.download");
                bundle.getLong("additional.size.required");
                C13521vC2 c13521vC2 = c12869rC2.f56008d;
                c13521vC2.getClass();
                C13521vC2.m35097a(new File(c13521vC2.f58900a.getFilesDir(), "assetpacks"));
                HashMap hashMap = new HashMap();
                ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent");
                HashSet hashSet = new HashSet();
                if (integerArrayList != null) {
                    hashSet.addAll(integerArrayList);
                }
                hashMap.put("blocking.destructive.intent", hashSet);
                ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent");
                HashSet hashSet2 = new HashSet();
                if (integerArrayList2 != null) {
                    hashSet2.addAll(integerArrayList2);
                }
                hashMap.put("nonblocking.destructive.intent", hashSet2);
                ArrayList<Integer> integerArrayList3 = bundle.getIntegerArrayList("update.precondition.failures:blocking.intent");
                HashSet hashSet3 = new HashSet();
                if (integerArrayList3 != null) {
                    hashSet3.addAll(integerArrayList3);
                }
                hashMap.put("blocking.intent", hashSet3);
                ArrayList<Integer> integerArrayList4 = bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent");
                HashSet hashSet4 = new HashSet();
                if (integerArrayList4 != null) {
                    hashSet4.addAll(integerArrayList4);
                }
                hashMap.put("nonblocking.intent", hashSet4);
                taskCompletionSource.trySetResult(new C0718Kg(i6, i7));
                return true;
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                BinderC10257bC2 binderC10257bC2 = (BinderC10257bC2) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                int i8 = KB2.f7767a;
                Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator3.createFromParcel(parcel) : null);
                int dataAvail3 = parcel.dataAvail();
                if (dataAvail3 > 0) {
                    throw new BadParcelableException(AbstractC9327Mm1.m4805l(dataAvail3, "Parcel data not fully consumed, unread size: "));
                }
                C13358uC2 c13358uC2 = binderC10257bC2.f21708d.f44817a;
                if (c13358uC2 != null) {
                    TaskCompletionSource taskCompletionSource2 = binderC10257bC2.f21707c;
                    synchronized (c13358uC2.f58289f) {
                        c13358uC2.f58288e.remove(taskCompletionSource2);
                    }
                    c13358uC2.m34856a().post(new C11888lC2(c13358uC2, i3));
                }
                binderC10257bC2.f21706b.m33171c("onGetLaunchReviewFlowInfo", new Object[0]);
                binderC10257bC2.f21707c.trySetResult(new C11559jB2((PendingIntent) bundle2.get("confirmation_intent"), bundle2.getBoolean("is_review_no_op")));
                return true;
        }
    }
}
