package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzct;
import com.google.android.gms.internal.consent_sdk.zzdb;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ConsentDebugSettings {

    /* renamed from: a */
    public final boolean f27298a;

    /* renamed from: b */
    public final int f27299b;

    public static class Builder {

        /* renamed from: b */
        public final Context f27301b;

        /* renamed from: d */
        public boolean f27303d;

        /* renamed from: a */
        public final ArrayList f27300a = new ArrayList();

        /* renamed from: c */
        public int f27302c = 0;

        public Builder(@RecentlyNonNull Context context) {
            this.f27301b = context.getApplicationContext();
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f27300a.add(str);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z = true;
            if (!zzdb.zza(true)) {
                if (!this.f27300a.contains(zzct.zza(this.f27301b)) && !this.f27303d) {
                    z = false;
                }
            }
            return new ConsentDebugSettings(z, this);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i) {
            this.f27302c = i;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z) {
            this.f27303d = z;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    public /* synthetic */ ConsentDebugSettings(boolean z, Builder builder) {
        this.f27298a = z;
        this.f27299b = builder.f27302c;
    }

    public int getDebugGeography() {
        return this.f27299b;
    }

    public boolean isTestDevice() {
        return this.f27298a;
    }
}
