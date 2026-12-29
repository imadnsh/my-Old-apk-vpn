package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class(creator = "AuthorizationResultCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new zbc();

    @SafeParcelable.Field(getter = "getServerAuthCode", m16324id = 1)
    private final String zba;

    @SafeParcelable.Field(getter = "getAccessToken", m16324id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "getIdToken", m16324id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "getGrantedScopes", m16324id = 4)
    private final List zbd;

    @SafeParcelable.Field(getter = "toGoogleSignInAccount", m16324id = 5)
    private final GoogleSignInAccount zbe;

    @SafeParcelable.Field(getter = "getPendingIntent", m16324id = 6)
    private final PendingIntent zbf;

    @SafeParcelable.Field(getter = "getTokenResponseParams", m16324id = 7)
    private final Bundle zbg;

    @Deprecated
    public AuthorizationResult(@SafeParcelable.Param(m16325id = 1) String str, @SafeParcelable.Param(m16325id = 2) String str2, @SafeParcelable.Param(m16325id = 3) String str3, @SafeParcelable.Param(m16325id = 4) List<String> list, @SafeParcelable.Param(m16325id = 5) GoogleSignInAccount googleSignInAccount, @SafeParcelable.Param(m16325id = 6) PendingIntent pendingIntent) {
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        this.zbd = (List) Preconditions.checkNotNull(list);
        this.zbe = googleSignInAccount;
        this.zbf = pendingIntent;
        this.zbg = null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return Objects.equal(this.zba, authorizationResult.zba) && Objects.equal(this.zbb, authorizationResult.zbb) && Objects.equal(this.zbc, authorizationResult.zbc) && Objects.equal(this.zbd, authorizationResult.zbd) && Objects.equal(this.zbf, authorizationResult.zbf) && Objects.equal(this.zbe, authorizationResult.zbe) && Objects.equal(this.zbg, authorizationResult.zbg);
    }

    public String getAccessToken() {
        return this.zbb;
    }

    public List<String> getGrantedScopes() {
        return this.zbd;
    }

    public PendingIntent getPendingIntent() {
        return this.zbf;
    }

    public String getServerAuthCode() {
        return this.zba;
    }

    public Bundle getTokenResponseParams() {
        return this.zbg;
    }

    public boolean hasResolution() {
        return this.zbf != null;
    }

    public int hashCode() {
        return Objects.hashCode(this.zba, this.zbb, this.zbc, this.zbd, this.zbf, this.zbe, this.zbg);
    }

    public GoogleSignInAccount toGoogleSignInAccount() {
        return this.zbe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getServerAuthCode(), false);
        SafeParcelWriter.writeString(parcel, 2, getAccessToken(), false);
        SafeParcelWriter.writeString(parcel, 3, this.zbc, false);
        SafeParcelWriter.writeStringList(parcel, 4, getGrantedScopes(), false);
        SafeParcelWriter.writeParcelable(parcel, 5, toGoogleSignInAccount(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 6, getPendingIntent(), i, false);
        SafeParcelWriter.writeBundle(parcel, 7, getTokenResponseParams(), false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @SafeParcelable.Constructor
    public AuthorizationResult(@SafeParcelable.Param(m16325id = 1) String str, @SafeParcelable.Param(m16325id = 2) String str2, @SafeParcelable.Param(m16325id = 3) String str3, @SafeParcelable.Param(m16325id = 4) List<String> list, @SafeParcelable.Param(m16325id = 5) GoogleSignInAccount googleSignInAccount, @SafeParcelable.Param(m16325id = 6) PendingIntent pendingIntent, @SafeParcelable.Param(m16325id = 7) Bundle bundle) {
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        this.zbd = (List) Preconditions.checkNotNull(list);
        this.zbe = googleSignInAccount;
        this.zbf = pendingIntent;
        this.zbg = bundle;
    }
}
