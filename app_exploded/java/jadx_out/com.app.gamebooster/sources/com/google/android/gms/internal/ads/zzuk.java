package com.google.android.gms.internal.ads;

import java.util.function.Function;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* synthetic */ class zzuk implements Function {
    static final /* synthetic */ zzuk zza = new zzuk();

    private /* synthetic */ zzuk() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return new Integer(Integer.bitCount(((Integer) obj).intValue()));
    }
}
