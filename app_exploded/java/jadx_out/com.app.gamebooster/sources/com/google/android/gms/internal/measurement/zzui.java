package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p000.AbstractC12931rf0;
import p000.AbstractC14237zg1;
import p000.C10522cs0;
import p000.C6538f2;
import p000.EnumC1490WT;
import p000.ExecutorC14199zQ1;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;
import p000.S20;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzui implements zzuv {
    private final String zza;
    private final ListenableFuture zzb;
    private final zztv zzc;
    private final Executor zzd;
    private final zzru zze;
    private final AbstractC14237zg1 zzf;
    private final zzwb zzg;
    private final Object zzh = new Object();
    private final S20 zzi = new S20();
    private ListenableFuture zzj = null;

    public zzui(String str, ListenableFuture listenableFuture, zztv zztvVar, Executor executor, zzru zzruVar, AbstractC14237zg1 abstractC14237zg1, zzwb zzwbVar) {
        this.zza = str;
        this.zzb = AbstractC12931rf0.m33870e(listenableFuture);
        this.zzc = zztvVar;
        this.zzd = new ExecutorC14199zQ1(executor);
        this.zze = zzruVar;
        this.zzf = abstractC14237zg1;
        this.zzg = zzwbVar;
    }

    public static zzuw zza() {
        zzuw zzuwVar;
        zzuwVar = zztx.zza;
        return zzuwVar;
    }

    private final Object zzm(Uri uri) throws IOException {
        try {
            try {
                zzwb zzwbVar = this.zzg;
                String str = this.zza;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5);
                sb.append("Read ");
                sb.append(str);
                zzwi zza = zzwbVar.zza(sb.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    InputStream inputStream = (InputStream) this.zze.zza(uri, zzst.zzb());
                    try {
                        zztv zztvVar = this.zzc;
                        zzafc zzafcVar = (zzafc) ((zzve) zztvVar).zzb().zzcj().zza(inputStream, ((zzve) zztvVar).zzc());
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zza.close();
                        return zzafcVar;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        zza.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e) {
                if (this.zze.zzc(uri)) {
                    throw e;
                }
                return this.zzc.zza();
            }
        } catch (IOException e2) {
            throw zzux.zza(this.zze, uri, e2, this.zza);
        }
    }

    private final void zzn(Uri uri, Object obj) throws IOException {
        Uri zza = zzuz.zza(uri, ".tmp");
        try {
            zzwb zzwbVar = this.zzg;
            String str = this.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
            sb.append("Write ");
            sb.append(str);
            zzwi zza2 = zzwbVar.zza(sb.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                zzse zzseVar = new zzse();
                try {
                    zzru zzruVar = this.zze;
                    zzsw zzb = zzsw.zzb();
                    zzb.zzc(zzseVar);
                    OutputStream outputStream = (OutputStream) zzruVar.zza(zza, zzb);
                    try {
                        ((zzafc) obj).zzce(outputStream);
                        zzseVar.zzc();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        zza2.close();
                        this.zze.zzd(zza, uri);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    throw zzux.zza(this.zze, uri, e, this.zza);
                }
            } finally {
            }
        } catch (IOException e2) {
            zzru zzruVar2 = this.zze;
            if (zzruVar2.zzc(zza)) {
                try {
                    zzruVar2.zzb(zza);
                } catch (IOException e3) {
                    e2.addSuppressed(e3);
                }
            }
            throw e2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzuv
    public final ListenableFuture zzb(final InterfaceC0245Di interfaceC0245Di, final Executor executor, zzuu zzuuVar) {
        final ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            ListenableFuture listenableFuture2 = this.zzj;
            if (listenableFuture2 != null && listenableFuture2.isDone()) {
                try {
                    AbstractC12931rf0.m33867b(this.zzj);
                } catch (ExecutionException unused) {
                    this.zzj = null;
                }
            }
            if (this.zzj == null) {
                this.zzj = AbstractC12931rf0.m33870e(this.zzi.m6603a(zzxa.zzb(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zzub
                    @Override // p000.InterfaceC0048Ai
                    public final /* synthetic */ ListenableFuture call() {
                        return zzui.this.zzf();
                    }
                }), this.zzd));
            }
            listenableFuture = this.zzj;
        }
        return this.zzi.m6603a(zzxa.zzb(new InterfaceC0048Ai() { // from class: com.google.android.gms.internal.measurement.zztz
            @Override // p000.InterfaceC0048Ai
            public final /* synthetic */ ListenableFuture call() {
                final zzui zzuiVar = zzui.this;
                InterfaceC0245Di interfaceC0245Di2 = new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzua
                    @Override // p000.InterfaceC0245Di
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzui.this.zze(obj);
                    }
                };
                ListenableFuture listenableFuture3 = listenableFuture;
                EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
                final C6538f2 m33872g = AbstractC12931rf0.m33872g(listenableFuture3, interfaceC0245Di2, enumC1490WT);
                final C6538f2 m33872g2 = AbstractC12931rf0.m33872g(m33872g, interfaceC0245Di, executor);
                return AbstractC12931rf0.m33872g(m33872g2, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzuc
                    @Override // p000.InterfaceC0245Di
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzui.this.zzg(m33872g, m33872g2, obj);
                    }
                }), enumC1490WT);
            }
        }), EnumC1490WT.f16950a);
    }

    @Override // com.google.android.gms.internal.measurement.zzuv
    public final String zzc() {
        return this.zza;
    }

    public final /* synthetic */ ListenableFuture zzd() {
        return AbstractC12931rf0.m33870e(AbstractC12931rf0.m33872g(this.zzb, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzug
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzui.this.zzk((Uri) obj);
            }
        }), this.zzd));
    }

    public final /* synthetic */ ListenableFuture zze(Object obj) {
        ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            listenableFuture = this.zzj;
        }
        return listenableFuture;
    }

    public final /* synthetic */ ListenableFuture zzf() {
        try {
            return AbstractC12931rf0.m33869d(zzm((Uri) AbstractC12931rf0.m33867b(this.zzb)));
        } catch (IOException e) {
            zzty zztyVar = new zzty(this, null);
            AbstractC14237zg1 abstractC14237zg1 = this.zzf;
            return !abstractC14237zg1.mo332b() ? AbstractC12931rf0.m33868c(e) : ((e instanceof zzsg) || (e.getCause() instanceof zzsg)) ? AbstractC12931rf0.m33868c(e) : AbstractC12931rf0.m33872g(((zztf) abstractC14237zg1.mo331a()).zza(e, zztyVar), zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzue
                @Override // p000.InterfaceC0245Di
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return zzui.this.zzi((Void) obj);
                }
            }), this.zzd);
        }
    }

    public final /* synthetic */ ListenableFuture zzg(ListenableFuture listenableFuture, final ListenableFuture listenableFuture2, Object obj) {
        if (AbstractC12931rf0.m33867b(listenableFuture).equals(AbstractC12931rf0.m33867b(listenableFuture2))) {
            return AbstractC12931rf0.m33869d(obj);
        }
        C6538f2 m33872g = AbstractC12931rf0.m33872g(listenableFuture2, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzud
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return zzui.this.zzh(listenableFuture2, obj2);
            }
        }), this.zzd);
        synchronized (this.zzh) {
        }
        return m33872g;
    }

    public final /* synthetic */ ListenableFuture zzh(ListenableFuture listenableFuture, Object obj) {
        zzn((Uri) AbstractC12931rf0.m33867b(this.zzb), obj);
        synchronized (this.zzh) {
            this.zzj = listenableFuture;
        }
        return AbstractC12931rf0.m33869d(obj);
    }

    public final /* synthetic */ ListenableFuture zzi(Void r1) {
        return AbstractC12931rf0.m33869d(zzm((Uri) AbstractC12931rf0.m33867b(this.zzb)));
    }

    public final ListenableFuture zzj(Object obj) {
        zzn((Uri) AbstractC12931rf0.m33867b(this.zzb), obj);
        return C10522cs0.f42856b;
    }

    public final ListenableFuture zzk(Uri uri) {
        Uri zza = zzuz.zza(uri, ".bak");
        try {
            zzru zzruVar = this.zze;
            if (zzruVar.zzc(zza)) {
                zzruVar.zzd(zza, uri);
            }
            return C10522cs0.f42856b;
        } catch (IOException e) {
            return AbstractC12931rf0.m33868c(e);
        }
    }

    public final /* synthetic */ ListenableFuture zzl(ListenableFuture listenableFuture) {
        return AbstractC12931rf0.m33872g(listenableFuture, zzxa.zzc(new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzuf
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzui.this.zzj(obj);
            }
        }), this.zzd);
    }
}
