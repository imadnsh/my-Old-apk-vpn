package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.adapty.internal.utils.HashingHelper;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.net.telnet.TelnetCommand;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgjv {
    private MessageDigest zza;
    private final zzgsw zzb;
    private final Object zzc = new Object();
    private boolean zzd = false;
    private SecureRandom zze;

    public zzgjv(zzgsw zzgswVar) {
        this.zzb = zzgswVar;
    }

    public final void zza() {
        if (zzc()) {
            return;
        }
        zzb(new SecureRandom());
    }

    public final synchronized void zzb(SecureRandom secureRandom) {
        zzgsu zza = this.zzb.zza(202);
        try {
            try {
                try {
                    zza.zza();
                    this.zze = secureRandom;
                    this.zza = MessageDigest.getInstance(HashingHelper.MD5);
                    this.zzd = true;
                } catch (Throwable th) {
                    zza.zzb(th);
                    throw th;
                }
            } catch (NoSuchAlgorithmException e) {
                zza.zzb(e);
            }
            zza.zzc();
        } catch (Throwable th2) {
            zza.zzc();
            throw th2;
        }
    }

    public final synchronized boolean zzc() {
        return this.zzd;
    }

    public final byte[] zzd(byte[] bArr, String str, boolean z) {
        int length = bArr.length;
        int i = true != z ? 255 : TelnetCommand.EOR;
        zzgvz.zza(length <= i);
        ByteBuffer put = ByteBuffer.allocate(i + 1).put((byte) length);
        if (length < i) {
            int i2 = i - length;
            byte[] bArr2 = new byte[i2];
            this.zze.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i2);
            System.arraycopy(bArr2, 0, bArr, length, i2);
        }
        byte[] array = put.put(bArr).array();
        if (z) {
            array = ByteBuffer.allocate(256).put(zze(array)).put(array).array();
        }
        byte[] bArr3 = new byte[256];
        zzgjy[] zzgjyVarArr = new zzgkl().zzcK;
        int length2 = zzgjyVarArr.length;
        for (int i3 = 0; i3 < 12; i3++) {
            zzgjyVarArr[i3].zza(array, bArr3);
        }
        if (!zzgwq.zzc(str)) {
            new zzgjx(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8)).zza(bArr3);
        }
        return bArr3;
    }

    public final byte[] zze(byte[] bArr) {
        byte[] digest;
        synchronized (this.zzc) {
            this.zza.reset();
            this.zza.update(bArr);
            digest = this.zza.digest();
        }
        return digest;
    }

    public final zzbad zzf(byte[] bArr, String str) {
        zzbad zza = zzbae.zza();
        byte[] zze = zze(bArr);
        zzifx zzifxVar = zzifx.zza;
        zza.zzb(zzifx.zzt(zze, 0, zze.length));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int length = bArr.length;
            if (i >= ((length - 1) / 255) + 1) {
                break;
            }
            int i2 = i * 255;
            int i3 = i2 + 255;
            if (length > i3) {
                length = i3;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i2, length));
            i++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zza.zza(zzifx.zzt(zzd((byte[]) it.next(), str, false), 0, 256));
        }
        return zza;
    }

    public final String zzg(int i, String str) {
        zzayj zzl = zzazk.zzl();
        zzl.zzl(i);
        return Base64.encodeToString(zzd(((zzazk) zzl.zzbu()).zzaN(), str, true), 11);
    }
}
