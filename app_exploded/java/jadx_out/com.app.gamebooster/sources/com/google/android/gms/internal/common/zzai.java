package com.google.android.gms.internal.common;

import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzai {
    public static Object[] zza(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(AbstractC13186t92.m34591i(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
            }
        }
        return objArr;
    }
}
