package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import p000.AbstractC10379bz0;
import p000.AbstractC14237zg1;
import p000.AbstractC1676ZI;
import p000.C8273v;
import p000.HP0;
import p000.InterfaceC11861l32;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzlk {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final AtomicReference zzc = new AtomicReference();
    private static volatile zzlk zzd = null;
    private static volatile zzlk zze = null;
    private static final InterfaceC11861l32 zzf = AbstractC1676ZI.m8910J(zzlp.zza);
    private final zzoh zzg = new zzol();
    private final Context zzh;
    private final InterfaceC11861l32 zzi;
    private final InterfaceC11861l32 zzj;
    private final InterfaceC11861l32 zzk;
    private final InterfaceC11861l32 zzl;
    private final zzrf zzm;
    private final InterfaceC11861l32 zzn;
    private final zzqe zzo;

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
    public interface zza {
        AbstractC14237zg1 zza();
    }

    public zzlk(Context context, InterfaceC11861l32 interfaceC11861l32, InterfaceC11861l32 interfaceC11861l322, final InterfaceC11861l32 interfaceC11861l323, InterfaceC11861l32 interfaceC11861l324, InterfaceC11861l32 interfaceC11861l325, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        interfaceC11861l32.getClass();
        interfaceC11861l322.getClass();
        interfaceC11861l323.getClass();
        interfaceC11861l324.getClass();
        interfaceC11861l325.getClass();
        InterfaceC11861l32 m8910J = AbstractC1676ZI.m8910J(interfaceC11861l32);
        InterfaceC11861l32 m8910J2 = AbstractC1676ZI.m8910J(interfaceC11861l322);
        InterfaceC11861l32 m8910J3 = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzlq
            @Override // p000.InterfaceC11861l32
            public final /* synthetic */ Object get() {
                int i = zzlk.zza;
                return (zzqm) ((AbstractC14237zg1) InterfaceC11861l32.this.get()).mo334d();
            }
        });
        InterfaceC11861l32 m8910J4 = AbstractC1676ZI.m8910J(interfaceC11861l324);
        InterfaceC11861l32 m8910J5 = AbstractC1676ZI.m8910J(interfaceC11861l325);
        this.zzh = applicationContext;
        this.zzi = m8910J;
        this.zzj = m8910J2;
        this.zzk = m8910J3;
        this.zzl = m8910J4;
        this.zzm = new zzrf(applicationContext, m8910J, m8910J4, m8910J2);
        this.zzn = m8910J5;
        this.zzo = new zzqe(applicationContext, m8910J, m8910J3, m8910J2);
    }

    public static void zza(Context context) {
        Context context2;
        if (zzc.get() != null) {
            return;
        }
        try {
            context2 = context.getApplicationContext();
        } catch (NullPointerException unused) {
            zzl();
            zzlz.zza(Level.WARNING, (Executor) zzf.get(), "context.getApplicationContext() yielded NullPointerException", new Object[0]);
            context2 = null;
        }
        if (context2 != null) {
            AtomicReference atomicReference = zzc;
            while (!atomicReference.compareAndSet(null, context2) && atomicReference.get() == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzlk zzb() {
        boolean z;
        zzlk zzlkVar;
        Object applicationContext;
        zzls.zza();
        zzls.zzc();
        Context context = (Context) zzc.get();
        if (context == null) {
            zzls.zzb();
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        zzlk zzlkVar2 = zzd;
        if (zzlkVar2 != null) {
            return zzlkVar2;
        }
        final Context applicationContext2 = context.getApplicationContext();
        try {
            AbstractC10379bz0.m10865q(applicationContext2, "context");
            applicationContext = applicationContext2.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        } catch (IllegalStateException unused) {
            z = false;
        }
        if (!(applicationContext instanceof zzagp)) {
            Class<?> cls = applicationContext.getClass();
            new StringBuilder(String.valueOf(cls).length() + 72);
            cls.toString();
            throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
        }
        try {
            Object cast = zza.class.cast(((zzagp) applicationContext).zza());
            AbstractC10379bz0.m10862n(cast);
            AbstractC14237zg1 zza2 = ((zza) cast).zza();
            z = true;
            try {
                if (zza2.mo332b()) {
                    return (zzlk) zza2.mo331a();
                }
            } catch (IllegalStateException unused2) {
            }
            synchronized (zzb) {
                try {
                    if (zzd != null) {
                        zzlkVar = zzd;
                    } else {
                        AbstractC14237zg1 abstractC14237zg1 = C8273v.f58774a;
                        boolean z2 = applicationContext2 instanceof zza;
                        if (z2) {
                            abstractC14237zg1 = ((zza) applicationContext2).zza();
                        }
                        zzlkVar = (zzlk) abstractC14237zg1.mo333c(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzll
                            @Override // p000.InterfaceC11861l32
                            public final /* synthetic */ Object get() {
                                int i = zzlk.zza;
                                zzlj zzljVar = new zzlj(null);
                                zzljVar.zza(applicationContext2);
                                return zzljVar.zzb();
                            }
                        });
                        zzd = zzlkVar;
                        if (!z && !z2) {
                            zzlz.zza(Level.CONFIG, zzlkVar.zzg(), "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                        }
                    }
                } finally {
                }
            }
            return zzlkVar;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e);
        }
    }

    public static boolean zzl() {
        zzls.zzb();
        if (zzc.get() == null) {
            zzls.zzd();
        }
        return false;
    }

    public final Context zzc() {
        return this.zzh;
    }

    public final zzrf zzd() {
        return this.zzm;
    }

    public final AbstractC14237zg1 zze() {
        return (AbstractC14237zg1) this.zzn.get();
    }

    public final zzqe zzf() {
        return this.zzo;
    }

    public final HP0 zzg() {
        return (HP0) this.zzi.get();
    }

    public final zzmj zzh() {
        return (zzmj) this.zzj.get();
    }

    public final zzru zzi() {
        return (zzru) this.zzl.get();
    }

    public final zzqm zzj() {
        return (zzqm) this.zzk.get();
    }

    public final zzoh zzk() {
        return this.zzg;
    }
}
