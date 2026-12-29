package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: gm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11156gm0 implements InterfaceC11482im0 {

    /* renamed from: a */
    public IBinder f45815a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f45815a;
    }

    /* renamed from: f */
    public final boolean m29831f(BinderC0347FI binderC0347FI, Uri uri, Bundle bundle, List list) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            AbstractC13019s81.m34116q0(obtain, uri);
            AbstractC13019s81.m34116q0(obtain, bundle);
            if (list == null) {
                obtain.writeInt(-1);
            } else {
                int size = list.size();
                obtain.writeInt(size);
                for (int i = 0; i < size; i++) {
                    AbstractC13019s81.m34116q0(obtain, (Parcelable) list.get(i));
                }
            }
            this.f45815a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public final boolean m29832g(BinderC0347FI binderC0347FI) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            this.f45815a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: h */
    public final int m29833h(BinderC0347FI binderC0347FI, String str, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            obtain.writeString(str);
            AbstractC13019s81.m34116q0(obtain, bundle);
            this.f45815a.transact(8, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: i */
    public final boolean m29834i(BinderC0347FI binderC0347FI, Uri uri) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            AbstractC13019s81.m34116q0(obtain, uri);
            this.f45815a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: j */
    public final boolean m29835j(BinderC0347FI binderC0347FI, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            AbstractC13019s81.m34116q0(obtain, uri);
            AbstractC13019s81.m34116q0(obtain, bundle);
            this.f45815a.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: k */
    public final boolean m29836k(BinderC0347FI binderC0347FI, int i, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeStrongInterface(binderC0347FI);
            obtain.writeInt(i);
            AbstractC13019s81.m34116q0(obtain, uri);
            AbstractC13019s81.m34116q0(obtain, bundle);
            this.f45815a.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: l */
    public final boolean m29837l() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC11482im0.f47305Y8);
            obtain.writeLong(0L);
            this.f45815a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
