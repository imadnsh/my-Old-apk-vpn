package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ClientNotificationEventCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zab> CREATOR = new zac();

    @SafeParcelable.Field(getter = "getMethodKey", m16324id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getCallingPackage", m16324id = 2)
    private final String zab;

    @SafeParcelable.Field(getter = "getTimestampMillis", m16324id = 3)
    private final long zac;

    @SafeParcelable.Field(getter = "getConnectionResultCode", m16324id = 4)
    private final int zad;

    @SafeParcelable.Field(defaultValue = "false", getter = "getIsDialog", m16324id = 5)
    private final boolean zae;

    @SafeParcelable.Constructor
    public zab(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) long j, @SafeParcelable.Param(m16325id = 4) int i2, @SafeParcelable.Param(m16325id = 5) boolean z) {
        this.zaa = i;
        this.zab = str;
        this.zac = j;
        this.zad = i2;
        this.zae = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zaa;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeString(parcel, 2, this.zab, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zac);
        SafeParcelWriter.writeInt(parcel, 4, this.zad);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zae);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
