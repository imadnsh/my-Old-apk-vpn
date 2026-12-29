package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p029authapi.zbbj;
import java.util.List;

@SafeParcelable.Class(creator = "RevokeAccessRequestCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RevokeAccessRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<RevokeAccessRequest> CREATOR = new zbp();

    @SafeParcelable.Field(getter = "getScopes", m16324id = 1)
    private final zbbj zba;

    @SafeParcelable.Field(getter = "getAccount", m16324id = 2)
    private final Account zbb;

    @SafeParcelable.Field(getter = "getSessionId", m16324id = 3)
    private final String zbc;

    public static final class Builder {
        private zbbj zba;
        private Account zbb;
        private String zbc;

        private Builder() {
            throw null;
        }

        public RevokeAccessRequest build() {
            return new RevokeAccessRequest(this.zba, this.zbb, this.zbc);
        }

        public Builder setAccount(Account account) {
            this.zbb = account;
            return this;
        }

        public Builder setScopes(List<Scope> list) {
            this.zba = zbbj.zbi(list);
            return this;
        }

        public final Builder zba(String str) {
            this.zbc = str;
            return this;
        }

        public /* synthetic */ Builder(RevokeAccessRequest revokeAccessRequest, byte[] bArr) {
            this.zba = revokeAccessRequest.zbb();
            this.zbb = revokeAccessRequest.zbc();
            this.zbc = revokeAccessRequest.zbd();
        }

        public /* synthetic */ Builder(byte[] bArr) {
        }
    }

    @SafeParcelable.Constructor
    public RevokeAccessRequest(@SafeParcelable.Param(m16325id = 1) List list, @SafeParcelable.Param(m16325id = 2) Account account, @SafeParcelable.Param(m16325id = 3) String str) {
        this.zba = zbbj.zbi(list);
        this.zbb = account;
        this.zbc = str;
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof RevokeAccessRequest) {
            RevokeAccessRequest revokeAccessRequest = (RevokeAccessRequest) obj;
            zbbj zbbjVar = this.zba;
            int size = zbbjVar.size();
            zbbj zbbjVar2 = revokeAccessRequest.zba;
            if (size == zbbjVar2.size() && zbbjVar.containsAll(zbbjVar2) && Objects.equal(this.zbb, revokeAccessRequest.zbb) && Objects.equal(this.zbc, revokeAccessRequest.zbc)) {
                return true;
            }
        }
        return false;
    }

    public Account getAccount() {
        return this.zbb;
    }

    public List<Scope> getScopes() {
        return this.zba;
    }

    public int hashCode() {
        return Objects.hashCode(this.zba, this.zbb, this.zbc);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 1, getScopes(), false);
        SafeParcelWriter.writeParcelable(parcel, 2, getAccount(), i, false);
        SafeParcelWriter.writeString(parcel, 3, this.zbc, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final Builder zba() {
        return new Builder(this, null);
    }

    public final /* synthetic */ zbbj zbb() {
        return this.zba;
    }

    public final /* synthetic */ Account zbc() {
        return this.zbb;
    }

    public final /* synthetic */ String zbd() {
        return this.zbc;
    }
}
