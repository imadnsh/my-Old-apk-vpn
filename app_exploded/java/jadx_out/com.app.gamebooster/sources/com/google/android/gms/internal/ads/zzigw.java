package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzigw;
import com.google.android.gms.internal.ads.zzihc;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zzigw<MessageT extends zzihc<MessageT, BuilderT>, BuilderT extends zzigw<MessageT, BuilderT>> extends zziff<MessageT, BuilderT> {
    protected MessageT zza;
    private final MessageT zzb;

    public zzigw(MessageT messaget) {
        this.zzb = messaget;
        if (messaget.zzaX()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = zza();
    }

    private MessageT zza() {
        return (MessageT) this.zzb.zzbg();
    }

    private static <MessageT extends zzihc<?, ?>> void zzb(MessageT messaget, MessageT messaget2) {
        zziis.zza().zzb(messaget.getClass()).zzd(messaget, messaget2);
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* renamed from: zzaE */
    public /* bridge */ /* synthetic */ zziff zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbr(zzigbVar, zzigmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* renamed from: zzaI */
    public /* bridge */ /* synthetic */ zziff zzaZ(byte[] bArr, int i, int i2) throws zzihu {
        zzbq(bArr, i, i2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* renamed from: zzaK */
    public /* bridge */ /* synthetic */ zziff zzaX(byte[] bArr, int i, int i2, zzigm zzigmVar) throws zzihu {
        zzbp(bArr, i, i2, zzigmVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziff zzaQ(zzifg zzifgVar) {
        zzbn((zzihc) zzifgVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzaX(byte[] bArr, int i, int i2, zzigm zzigmVar) throws zzihu {
        zzbp(bArr, i, i2, zzigmVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzaZ(byte[] bArr, int i, int i2) throws zzihu {
        zzbq(bArr, i, i2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    public /* bridge */ /* synthetic */ zziih zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbr(zzigbVar, zzigmVar);
        return this;
    }

    public final void zzbg() {
        if (this.zza.zzaX()) {
            return;
        }
        zzbh();
    }

    public void zzbh() {
        MessageT zza = zza();
        zzb(zza, this.zza);
        this.zza = zza;
    }

    @Override // com.google.android.gms.internal.ads.zziij
    public final boolean zzbi() {
        boolean zzg;
        zzg = zzihc.zzg(this.zza, false);
        return zzg;
    }

    public final BuilderT zzbj() {
        if (this.zzb.zzaX()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = zza();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziff
    /* renamed from: zzbk, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public BuilderT zzbf() {
        BuilderT buildert = (BuilderT) zzbw().zzcZ();
        buildert.zza = zzbt();
        return buildert;
    }

    @Override // com.google.android.gms.internal.ads.zziih
    /* renamed from: zzbl, reason: merged with bridge method [inline-methods] */
    public MessageT zzbt() {
        if (!this.zza.zzaX()) {
            return this.zza;
        }
        this.zza.zzbm();
        return this.zza;
    }

    /* renamed from: zzbm, reason: merged with bridge method [inline-methods] */
    public final MessageT zzbu() {
        MessageT zzbt = zzbt();
        if (zzbt.zzbi()) {
            return zzbt;
        }
        throw zziff.zzaR(zzbt);
    }

    public BuilderT zzbn(MessageT messaget) {
        zzbo(messaget);
        return this;
    }

    public BuilderT zzbo(MessageT messaget) {
        if (messaget != null && !zzbw().getClass().isInstance(messaget)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (zzbw().equals(messaget)) {
            return this;
        }
        zzbg();
        zzb(this.zza, messaget);
        return this;
    }

    public BuilderT zzbp(byte[] bArr, int i, int i2, zzigm zzigmVar) throws zzihu {
        zzbg();
        try {
            zziis.zza().zzb(this.zza.getClass()).zzj(this.zza, bArr, i, i + i2, new zzifl(zzigmVar));
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public BuilderT zzbq(byte[] bArr, int i, int i2) throws zzihu {
        int i3 = zzigm.zzb;
        int i4 = zzifk.zza;
        zzbp(bArr, i, i2, zzigm.zza);
        return this;
    }

    public BuilderT zzbr(zzigb zzigbVar, zzigm zzigmVar) throws IOException {
        zzbg();
        try {
            zziis.zza().zzb(this.zza.getClass()).zzg(this.zza, zzigc.zza(zzigbVar), zzigmVar);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziij
    /* renamed from: zzbs, reason: merged with bridge method [inline-methods] */
    public MessageT zzbw() {
        return this.zzb;
    }

    public /* bridge */ /* synthetic */ zziih zzbv() {
        zzbj();
        return this;
    }

    public final /* synthetic */ zzihc zzbx() {
        return this.zzb;
    }
}
