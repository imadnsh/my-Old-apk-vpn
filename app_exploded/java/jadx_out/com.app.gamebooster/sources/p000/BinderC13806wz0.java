package p000;

import android.content.res.AssetFileDescriptor;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.Objects;

/* renamed from: wz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BinderC13806wz0 extends Binder implements InterfaceC9758Um0 {

    /* renamed from: a */
    public final C8265ut f60056a;

    /* renamed from: b */
    public final /* synthetic */ C1306Te f60057b;

    public BinderC13806wz0(C1306Te c1306Te, C8265ut c8265ut) {
        this.f60057b = c1306Te;
        attachInterface(this, InterfaceC9758Um0.f15714c9);
        this.f60056a = c8265ut;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        C1306Te c1306Te = this.f60057b;
        C13676wA0 c13676wA0 = (C13676wA0) c1306Te.f14874b;
        String str = InterfaceC9758Um0.f15714c9;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        C8265ut c8265ut = this.f60056a;
        if (i == 3) {
            AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) parcel.readTypedObject(AssetFileDescriptor.CREATOR);
            Objects.requireNonNull(assetFileDescriptor);
            c1306Te.m7051l(c8265ut);
            c13676wA0.f59565c.f1684h.execute(new RunnableC1614YN(20, this, assetFileDescriptor));
            parcel2.writeNoException();
            return true;
        }
        if (i != 4) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int readInt = parcel.readInt();
        AssetFileDescriptor assetFileDescriptor2 = (AssetFileDescriptor) parcel.readTypedObject(AssetFileDescriptor.CREATOR);
        Objects.requireNonNull(assetFileDescriptor2);
        c1306Te.m7051l(c8265ut);
        c13676wA0.f59565c.f1684h.execute(new RunnableC6677hB(this, assetFileDescriptor2, readInt, 4));
        parcel2.writeNoException();
        return true;
    }
}
