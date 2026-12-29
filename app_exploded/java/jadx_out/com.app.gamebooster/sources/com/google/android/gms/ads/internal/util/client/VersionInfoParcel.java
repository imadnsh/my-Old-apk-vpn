package com.google.android.gms.ads.internal.util.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "VersionInfoParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VersionInfoParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VersionInfoParcel> CREATOR = new zzy();

    @SafeParcelable.Field(m16324id = 2)
    public String afmaVersion;

    @SafeParcelable.Field(m16324id = 3)
    public int buddyApkVersion;

    @SafeParcelable.Field(m16324id = 4)
    public int clientJarVersion;

    @SafeParcelable.Field(m16324id = 5)
    public boolean isClientJar;

    @SafeParcelable.Field(m16324id = 6)
    public boolean isLiteSdk;

    public VersionInfoParcel(int i, int i2, boolean z) {
        this(i, i2, z, false, false);
    }

    public static VersionInfoParcel forPackage() {
        return new VersionInfoParcel(GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE, GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE, true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.afmaVersion, false);
        SafeParcelWriter.writeInt(parcel, 3, this.buddyApkVersion);
        SafeParcelWriter.writeInt(parcel, 4, this.clientJarVersion);
        SafeParcelWriter.writeBoolean(parcel, 5, this.isClientJar);
        SafeParcelWriter.writeBoolean(parcel, 6, this.isLiteSdk);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public VersionInfoParcel(int i, int i2, boolean z, boolean z2) {
        this(i, i2, z, false, z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VersionInfoParcel(int r10, int r11, boolean r12, boolean r13, boolean r14) {
        /*
            r9 = this;
            if (r12 == 0) goto L5
            java.lang.String r13 = "0"
            goto Lc
        L5:
            if (r13 == 0) goto La
            java.lang.String r13 = "2"
            goto Lc
        La:
            java.lang.String r13 = "1"
        Lc:
            java.lang.String r0 = java.lang.String.valueOf(r10)
            int r0 = r0.length()
            java.lang.String r1 = java.lang.String.valueOf(r11)
            int r0 = r0 + 13
            int r1 = r1.length()
            int r1 = r1 + r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r1 + 2
            r0.<init>(r1)
            java.lang.String r1 = "afma-sdk-a-v"
            java.lang.String r2 = "."
            p000.AbstractC13186t92.m34598p(r10, r11, r1, r2, r0)
            java.lang.String r4 = p000.AbstractC0804Lz.m4595l(r2, r13, r0)
            r3 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.util.client.VersionInfoParcel.<init>(int, int, boolean, boolean, boolean):void");
    }

    @SafeParcelable.Constructor
    public VersionInfoParcel(@SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) int i, @SafeParcelable.Param(m16325id = 4) int i2, @SafeParcelable.Param(m16325id = 5) boolean z, @SafeParcelable.Param(m16325id = 6) boolean z2) {
        this.afmaVersion = str;
        this.buddyApkVersion = i;
        this.clientJarVersion = i2;
        this.isClientJar = z;
        this.isLiteSdk = z2;
    }
}
