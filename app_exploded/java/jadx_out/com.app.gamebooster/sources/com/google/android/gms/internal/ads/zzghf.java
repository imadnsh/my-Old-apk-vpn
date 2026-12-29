package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.concurrent.ExecutorService;
import p000.AbstractC14007yB2;
import p000.C8265ut;
import p000.InterfaceC8396wt;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzghf implements zzggz {
    private final ExecutorService zza;
    private final String zzb;
    private final long zzc;

    public zzghf(ExecutorService executorService, String str, long j) {
        this.zza = executorService;
        this.zzb = str;
        this.zzc = j;
    }

    private final ListenableFuture zze(final String str, final boolean z, final byte[] bArr, final String str2) {
        return AbstractC14007yB2.m36045v(new InterfaceC8396wt() { // from class: com.google.android.gms.internal.ads.zzghc
            @Override // p000.InterfaceC8396wt
            public final /* synthetic */ Object attachCompleter(C8265ut c8265ut) {
                return zzghf.this.zzc(str, z, str2, bArr, c8265ut);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(java.lang.String r6, p000.C8265ut r7, boolean r8, java.lang.String r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzghf.zzd(java.lang.String, ut, boolean, java.lang.String, byte[]):void");
    }

    @Override // com.google.android.gms.internal.ads.zzggz
    public final ListenableFuture zza(String str) {
        return zze(str, false, new byte[0], null);
    }

    @Override // com.google.android.gms.internal.ads.zzggz
    public final ListenableFuture zzb(String str, byte[] bArr, String str2) {
        return zze(str, true, bArr, CommonGatewayClient.HEADER_PROTOBUF);
    }

    public final /* synthetic */ Object zzc(final String str, final boolean z, final String str2, final byte[] bArr, final C8265ut c8265ut) {
        this.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzghb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzghf.this.zzd(str, c8265ut, z, str2, bArr);
            }
        });
        return "";
    }
}
