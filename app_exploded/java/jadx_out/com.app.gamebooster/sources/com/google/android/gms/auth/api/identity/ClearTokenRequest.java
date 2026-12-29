package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ClearTokenRequestCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ClearTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ClearTokenRequest> CREATOR = new zbh();

    @SafeParcelable.Field(getter = "getToken", m16324id = 1)
    private final String zba;

    @SafeParcelable.Field(getter = "getSessionId", m16324id = 2)
    private final String zbb;

    public static final class Builder {
        private String zba;
        private String zbb;

        private Builder() {
            throw null;
        }

        public ClearTokenRequest build() {
            return new ClearTokenRequest(this.zba, this.zbb);
        }

        public Builder setToken(String str) {
            this.zba = str;
            return this;
        }

        public final Builder zba(String str) {
            this.zbb = str;
            return this;
        }

        public /* synthetic */ Builder(ClearTokenRequest clearTokenRequest, byte[] bArr) {
            this.zba = clearTokenRequest.zbb();
            this.zbb = clearTokenRequest.zbc();
        }

        public /* synthetic */ Builder(byte[] bArr) {
        }
    }

    @SafeParcelable.Constructor
    public ClearTokenRequest(@SafeParcelable.Param(m16325id = 1) String str, @SafeParcelable.Param(m16325id = 2) String str2) {
        this.zba = str;
        this.zbb = str2;
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ClearTokenRequest) {
            ClearTokenRequest clearTokenRequest = (ClearTokenRequest) obj;
            if (Objects.equal(this.zba, clearTokenRequest.zba) && Objects.equal(this.zbb, clearTokenRequest.zbb)) {
                return true;
            }
        }
        return false;
    }

    public String getToken() {
        return this.zba;
    }

    public int hashCode() {
        return Objects.hashCode(this.zba, this.zbb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getToken(), false);
        SafeParcelWriter.writeString(parcel, 2, this.zbb, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final Builder zba() {
        return new Builder(this, null);
    }

    public final /* synthetic */ String zbb() {
        return this.zba;
    }

    public final /* synthetic */ String zbc() {
        return this.zbb;
    }
}
