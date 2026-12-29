package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;
import p000.AbstractC8432xM;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzzh {
    static final Locale zza = Locale.ROOT;

    public static String zza(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            if (obj.getClass().isArray()) {
                return obj instanceof int[] ? Arrays.toString((int[]) obj) : obj instanceof long[] ? Arrays.toString((long[]) obj) : obj instanceof byte[] ? Arrays.toString((byte[]) obj) : obj instanceof char[] ? Arrays.toString((char[]) obj) : obj instanceof short[] ? Arrays.toString((short[]) obj) : obj instanceof float[] ? Arrays.toString((float[]) obj) : obj instanceof double[] ? Arrays.toString((double[]) obj) : obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
            }
            String obj2 = obj.toString();
            return obj2 != null ? obj2 : zzf(obj, "toString() returned null");
        } catch (RuntimeException e) {
            return zze(obj, e);
        }
    }

    public static void zzb(Formattable formattable, StringBuilder sb, zzza zzzaVar) {
        int zzj = zzzaVar.zzj();
        int i = zzj & 162;
        if (i != 0) {
            i = ((zzj & 32) != 0 ? 1 : 0) | ((zzj & 128) != 0 ? 2 : 0) | ((zzj & 2) != 0 ? 4 : 0);
        }
        int length = sb.length();
        Formatter formatter = new Formatter(sb, zza);
        try {
            formattable.formatTo(formatter, i, zzzaVar.zzf(), zzzaVar.zzg());
        } catch (RuntimeException e) {
            sb.setLength(length);
            try {
                formatter.out().append(zze(formattable, e));
            } catch (IOException unused) {
            }
        }
    }

    public static void zzc(StringBuilder sb, Number number, zzza zzzaVar) {
        boolean zzk = zzzaVar.zzk();
        long longValue = number.longValue();
        if (number instanceof Long) {
            zzd(sb, longValue, zzk);
            return;
        }
        if (number instanceof Integer) {
            zzd(sb, longValue & 4294967295L, zzk);
            return;
        }
        if (number instanceof Byte) {
            zzd(sb, longValue & 255, zzk);
            return;
        }
        if (number instanceof Short) {
            zzd(sb, longValue & 65535, zzk);
        } else {
            if (!(number instanceof BigInteger)) {
                throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
            }
            String bigInteger = ((BigInteger) number).toString(16);
            if (zzk) {
                bigInteger = bigInteger.toUpperCase(zza);
            }
            sb.append(bigInteger);
        }
    }

    private static void zzd(StringBuilder sb, long j, boolean z) {
        if (j == 0) {
            sb.append("0");
            return;
        }
        String str = true != z ? "0123456789abcdef" : "0123456789ABCDEF";
        for (int numberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j)) & (-4); numberOfLeadingZeros >= 0; numberOfLeadingZeros -= 4) {
            sb.append(str.charAt((int) ((j >>> numberOfLeadingZeros) & 15)));
        }
    }

    private static String zze(Object obj, RuntimeException runtimeException) {
        String simpleName;
        try {
            simpleName = runtimeException.toString();
        } catch (RuntimeException e) {
            simpleName = e.getClass().getSimpleName();
        }
        return zzf(obj, simpleName);
    }

    private static String zzf(Object obj, String str) {
        String name = obj.getClass().getName();
        int identityHashCode = System.identityHashCode(obj);
        StringBuilder sb = new StringBuilder(MA2.m4672u(name.length(), 2, String.valueOf(identityHashCode).length(), 2, String.valueOf(str).length()) + 1);
        AbstractC8432xM.m35733s(identityHashCode, "{", name, "@", sb);
        return GD0.m2530l(": ", str, sb, "}");
    }
}
