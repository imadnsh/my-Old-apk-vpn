package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zziff;
import com.google.android.gms.internal.ads.zzifg;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzifg<MessageType extends zzifg<MessageType, BuilderType>, BuilderType extends zziff<MessageType, BuilderType>> implements zziii {
    protected transient int zzq = 0;

    public static void zzaV(zzifx zzifxVar) throws IllegalArgumentException {
        if (!zzifxVar.zzi()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public static <T> void zzaW(Iterable<T> iterable, List<? super T> list) {
        zziff.zzaT(iterable, list);
    }

    private String zzdY(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 18 + String.valueOf(str).length() + 44);
        AbstractC8323vk.m35210u(sb, "Serializing ", name, " to a ", str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public zzifx zzaM() {
        try {
            int zzbr = zzbr();
            zzifx zzifxVar = zzifx.zza;
            byte[] bArr = new byte[zzbr];
            zzigd zzigdVar = new zzigd(bArr, 0, zzbr, null);
            zzcY(zzigdVar);
            return zzift.zza(zzigdVar, bArr);
        } catch (IOException e) {
            throw new RuntimeException(zzdY("ByteString"), e);
        }
    }

    public byte[] zzaN() {
        try {
            int zzbr = zzbr();
            byte[] bArr = new byte[zzbr];
            zzigd zzigdVar = new zzigd(bArr, 0, zzbr, null);
            zzcY(zzigdVar);
            zzigdVar.zzG();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(zzdY("byte array"), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public void zzaO(OutputStream outputStream) throws IOException {
        zzigg zziggVar = new zzigg(outputStream, zzigh.zzE(zzbr()));
        zzcY(zziggVar);
        zziggVar.zzx();
    }

    public void zzaP(OutputStream outputStream) throws IOException {
        int zzbr = zzbr();
        zzigg zziggVar = new zzigg(outputStream, zzigh.zzE((AbstractC8323vk.m35190a(zzbr, 9, 352) >>> 6) + zzbr));
        zziggVar.zzr(zzbr);
        zzcY(zziggVar);
        zziggVar.zzx();
    }

    public int zzaQ() {
        throw new UnsupportedOperationException();
    }

    public void zzaR(int i) {
        throw new UnsupportedOperationException();
    }

    public zziin zzaS() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    public int zzaT(zziiz zziizVar) {
        return zzaQ();
    }

    public zzijj zzaU() {
        return new zzijj(this);
    }
}
