package com.google.android.gms.internal.ads;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziei extends zziee {
    private final Object zza;

    public zziei(Boolean bool) {
        Objects.requireNonNull(bool);
        this.zza = bool;
    }

    private static int zzl(double d) {
        long j;
        long j2 = (long) d;
        if (d == j2) {
            j = (j2 >>> 32) ^ j2;
        } else {
            long doubleToLongBits = Double.doubleToLongBits(d);
            j = doubleToLongBits ^ (doubleToLongBits >>> 32);
        }
        return (int) j;
    }

    private static boolean zzm(zziei zzieiVar) {
        Object obj = zzieiVar.zza;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zziei.class != obj.getClass()) {
            return false;
        }
        zziei zzieiVar = (zziei) obj;
        Object obj2 = this.zza;
        if (obj2 == null) {
            return zzieiVar.zza == null;
        }
        if (zzm(this) && zzm(zzieiVar)) {
            return ((obj2 instanceof BigInteger) || (zzieiVar.zza instanceof BigInteger)) ? zzk().equals(zzieiVar.zzk()) : zzh().longValue() == zzieiVar.zzh().longValue();
        }
        if (obj2 instanceof Number) {
            Object obj3 = zzieiVar.zza;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return zzj().compareTo(zzieiVar.zzj()) == 0;
                }
                double zzi = zzi();
                double zzi2 = zzieiVar.zzi();
                if (zzi != zzi2) {
                    return Double.isNaN(zzi) && Double.isNaN(zzi2);
                }
                return true;
            }
        }
        return obj2.equals(zzieiVar.zza);
    }

    public final int hashCode() {
        Object obj = this.zza;
        if (obj == null) {
            return 31;
        }
        if (!zzm(this) && !(obj instanceof Number)) {
            return obj.hashCode();
        }
        return zzl(zzh().doubleValue());
    }

    public final boolean zza() {
        return this.zza instanceof Boolean;
    }

    public final boolean zzb() {
        Object obj = this.zza;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(zzd());
    }

    public final boolean zzc() {
        return this.zza instanceof Number;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    public final String zzd() {
        Object obj = this.zza;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return zzh().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
    }

    public final Number zzh() {
        Object obj = this.zza;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new zziem((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final double zzi() {
        return this.zza instanceof Number ? zzh().doubleValue() : Double.parseDouble(zzd());
    }

    public final BigDecimal zzj() {
        Object obj = this.zza;
        return obj instanceof BigDecimal ? (BigDecimal) obj : zzieu.zza(zzd());
    }

    public final BigInteger zzk() {
        Object obj = this.zza;
        return obj instanceof BigInteger ? (BigInteger) obj : zzm(this) ? BigInteger.valueOf(zzh().longValue()) : zzieu.zzb(zzd());
    }

    public zziei(Number number) {
        Objects.requireNonNull(number);
        this.zza = number;
    }

    public zziei(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}
