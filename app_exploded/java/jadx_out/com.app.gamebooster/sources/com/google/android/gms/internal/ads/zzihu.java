package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class zzihu extends IOException {
    private boolean zza;

    public zzihu(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zzihu(String str) {
        super(str);
    }

    public zzihu(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
