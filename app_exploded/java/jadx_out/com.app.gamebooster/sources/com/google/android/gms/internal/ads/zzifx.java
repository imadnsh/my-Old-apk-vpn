package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzifx implements Iterable<Byte>, Serializable {
    public static final zzifx zza = new zzifv(zzihp.zza);
    private int zzb = 0;

    static {
        int i = zzifk.zza;
    }

    public static zzifw zzC() {
        return new zzifw(128);
    }

    public static int zzD(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(i).length() + 21), "Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i, i2, "Beginning index larger than ending index: ", ", ", new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length())));
        }
        throw new IndexOutOfBoundsException(AbstractC9327Mm1.m4804k(i2, i3, "End index: ", " >= ", new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length())));
    }

    public static /* synthetic */ boolean zzE(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        zzD(i, i4, bArr.length);
        zzD(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    private static zzifx zzk(Iterator it, int i) {
        if (i <= 0) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException(GD0.m2526h(i, "length (", ") must be >= 1"));
        }
        if (i == 1) {
            return (zzifx) it.next();
        }
        int i2 = i >>> 1;
        zzifx zzk = zzk(it, i2);
        zzifx zzk2 = zzk(it, i - i2);
        if (Integer.MAX_VALUE - zzk.zzb() >= zzk2.zzb()) {
            return zziiy.zzk(zzk, zzk2);
        }
        int zzb = zzk.zzb();
        int zzb2 = zzk2.zzb();
        throw new IllegalArgumentException(AbstractC9327Mm1.m4804k(zzb, zzb2, "ByteString would be too long: ", "+", new StringBuilder(String.valueOf(zzb).length() + 31 + String.valueOf(zzb2).length())));
    }

    public static zzifx zzt(byte[] bArr, int i, int i2) {
        try {
            return zzu(bArr, i, i2, false);
        } catch (zzihu e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzifx zzu(byte[] bArr, int i, int i2, boolean z) throws zzihu {
        if (i2 == 0) {
            return zza;
        }
        zzD(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzifv(bArr2);
    }

    public static zzifx zzv(byte[] bArr) {
        try {
            return zzw(bArr, false);
        } catch (zzihu e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzifx zzw(byte[] bArr, boolean z) throws zzihu {
        return bArr.length == 0 ? zza : new zzifv(bArr);
    }

    public static zzifx zzx(String str) {
        return str.isEmpty() ? zza : new zzifv(str.getBytes(StandardCharsets.UTF_8));
    }

    public static zzifx zzy(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zza : zzk(iterable.iterator(), size);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzifx)) {
            return false;
        }
        zzifx zzifxVar = (zzifx) obj;
        int zzb = zzb();
        if (zzb != zzifxVar.zzb()) {
            return false;
        }
        if (zzb == 0) {
            return true;
        }
        int i = this.zzb;
        int i2 = zzifxVar.zzb;
        if (i == 0 || i2 == 0 || i == i2) {
            return zzj(zzifxVar);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i == 0) {
            int zzb = zzb();
            i = zzl(zzb, 0, zzb);
            if (i == 0) {
                i = 1;
            }
            this.zzb = i;
        }
        return i;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int zzb = zzb();
        if (zzb() <= 50) {
            int i = zzijg.zza;
            concat = zzijg.zza(zzA());
        } else {
            zzifx zzd = zzd(0, 47);
            int i2 = zzijg.zza;
            concat = zzijg.zza(zzd.zzA()).concat("...");
        }
        return AbstractC0804Lz.m4595l(concat, "\">", AbstractC8323vk.m35206q("<ByteString@", hexString, " size=", zzb, " contents=\""));
    }

    public final byte[] zzA() {
        int zzb = zzb();
        if (zzb == 0) {
            return zzihp.zza;
        }
        byte[] bArr = new byte[zzb];
        zze(bArr, 0, 0, zzb);
        return bArr;
    }

    public final String zzB(Charset charset) {
        return zzs() ? "" : zzh(charset);
    }

    public abstract byte zza(int i);

    public abstract int zzb();

    public abstract zzifx zzc(int i, int i2);

    public abstract zzifx zzd(int i, int i2);

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract ByteBuffer zzf();

    public abstract void zzg(zzifo zzifoVar) throws IOException;

    public abstract String zzh(Charset charset);

    public abstract boolean zzi();

    public abstract boolean zzj(zzifx zzifxVar);

    public abstract int zzl(int i, int i2, int i3);

    public abstract zzigb zzm();

    public abstract int zzp();

    public abstract boolean zzq();

    @Override // java.lang.Iterable
    /* renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zzifs iterator() {
        return new zzifp(this);
    }

    public final boolean zzs() {
        return zzb() == 0;
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i, int i2, int i3) {
        zzD(0, i3, zzb());
        zzD(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }
}
