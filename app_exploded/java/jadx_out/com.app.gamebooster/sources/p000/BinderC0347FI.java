package p000;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* renamed from: FI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BinderC0347FI extends Binder implements InterfaceC10993fm0 {

    /* renamed from: a */
    public final Handler f4133a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC8560zI f4134b;

    public BinderC0347FI(AbstractC8560zI abstractC8560zI) {
        this.f4134b = abstractC8560zI;
        attachInterface(this, InterfaceC10993fm0.f45187X8);
        this.f4133a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = InterfaceC10993fm0.f45187X8;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f4133a;
        AbstractC8560zI abstractC8560zI = this.f4134b;
        switch (i) {
            case 2:
                int readInt = parcel.readInt();
                Bundle bundle = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC1112Qf(this, readInt, bundle, 2));
                    return true;
                }
                return true;
            case 3:
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0086BI(this, readString, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0020AI(this, bundle3, 1));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String readString2 = parcel.readString();
                Bundle bundle4 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0086BI(this, readString2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int readInt2 = parcel.readInt();
                Uri uri = (Uri) AbstractC10075a61.m9165b(parcel, Uri.CREATOR);
                boolean z = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0152CI(this, readInt2, uri, z, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle extraCallbackWithResult = abstractC8560zI == null ? null : abstractC8560zI.extraCallbackWithResult(parcel.readString(), (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (extraCallbackWithResult == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                extraCallbackWithResult.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                Bundle bundle6 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0219DI(this, readInt3, readInt4, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0020AI(this, bundle7, 2));
                    return true;
                }
                return true;
            case 10:
                int readInt5 = parcel.readInt();
                int readInt6 = parcel.readInt();
                int readInt7 = parcel.readInt();
                int readInt8 = parcel.readInt();
                int readInt9 = parcel.readInt();
                Bundle bundle8 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0282EI(this, readInt5, readInt6, readInt7, readInt8, readInt9, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0020AI(this, bundle9, 3));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) AbstractC10075a61.m9165b(parcel, Bundle.CREATOR);
                if (abstractC8560zI != null) {
                    handler.post(new RunnableC0020AI(this, bundle10, 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
