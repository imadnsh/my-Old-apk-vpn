package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p000.Dm2;
import p000.Em2;
import p000.Fm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(Dm2 dm2) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Fm2 fm2 = remoteActionCompat.f20824a;
        boolean z = true;
        if (dm2.mo1600e(1)) {
            fm2 = dm2.m1603h();
        }
        remoteActionCompat.f20824a = (IconCompat) fm2;
        CharSequence charSequence = remoteActionCompat.f20825b;
        if (dm2.mo1600e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Em2) dm2).f3690e);
        }
        remoteActionCompat.f20825b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f20826c;
        if (dm2.mo1600e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((Em2) dm2).f3690e);
        }
        remoteActionCompat.f20826c = charSequence2;
        remoteActionCompat.f20827d = (PendingIntent) dm2.m1602g(remoteActionCompat.f20827d, 4);
        boolean z2 = remoteActionCompat.f20828e;
        if (dm2.mo1600e(5)) {
            z2 = ((Em2) dm2).f3690e.readInt() != 0;
        }
        remoteActionCompat.f20828e = z2;
        boolean z3 = remoteActionCompat.f20829f;
        if (!dm2.mo1600e(6)) {
            z = z3;
        } else if (((Em2) dm2).f3690e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f20829f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, Dm2 dm2) {
        dm2.getClass();
        IconCompat iconCompat = remoteActionCompat.f20824a;
        dm2.mo1604i(1);
        dm2.m1607l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f20825b;
        dm2.mo1604i(2);
        Parcel parcel = ((Em2) dm2).f3690e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f20826c;
        dm2.mo1604i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        dm2.m1606k(remoteActionCompat.f20827d, 4);
        boolean z = remoteActionCompat.f20828e;
        dm2.mo1604i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f20829f;
        dm2.mo1604i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
