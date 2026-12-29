package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzavq {
    public static final boolean zza(short s, int i, byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, "versionArray");
        ByteBuffer allocate = ByteBuffer.allocate(6);
        AbstractC10379bz0.m10864p(allocate, "allocate(...)");
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putShort(s);
        allocate.putInt(i);
        byte[] array = allocate.array();
        AbstractC10379bz0.m10864p(array, "array(...)");
        return Arrays.equals(array, bArr);
    }
}
