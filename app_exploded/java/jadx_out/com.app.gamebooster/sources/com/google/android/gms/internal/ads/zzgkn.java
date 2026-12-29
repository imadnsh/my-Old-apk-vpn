package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgkn {
    public static final Charset zza = StandardCharsets.UTF_8;
    private static Cipher zzb = null;
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();

    private static final Cipher zzc() throws NoSuchAlgorithmException, NoSuchPaddingException {
        Cipher cipher;
        synchronized (zzd) {
            try {
                if (zzb == null) {
                    zzb = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    public final byte[] zza(byte[] bArr, String str) throws zzgkm {
        byte[] doFinal;
        int length = bArr.length;
        try {
            byte[] zzb2 = zzggv.zzb(str, false);
            int length2 = zzb2.length;
            if (length2 <= 16) {
                throw new zzgkm();
            }
            ByteBuffer allocate = ByteBuffer.allocate(length2);
            allocate.put(zzb2);
            allocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            allocate.get(bArr2);
            allocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (zzc) {
                zzc().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                doFinal = zzc().doFinal(bArr3);
            }
            return doFinal;
        } catch (IllegalArgumentException e) {
            e = e;
            throw new zzgkm(e);
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            throw new zzgkm(e);
        } catch (InvalidKeyException e3) {
            e = e3;
            throw new zzgkm(e);
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            throw new zzgkm(e);
        } catch (BadPaddingException e5) {
            e = e5;
            throw new zzgkm(e);
        } catch (IllegalBlockSizeException e6) {
            e = e6;
            throw new zzgkm(e);
        } catch (NoSuchPaddingException e7) {
            e = e7;
            throw new zzgkm(e);
        }
    }

    public final String zzb(byte[] bArr, String str) throws zzgkm {
        return new String(zza(bArr, str), zza);
    }
}
