package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhcz;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5142d;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000.AbstractC0804Lz;
import p000.AbstractC10420cC2;
import p000.GD0;
import sun.misc.Unsafe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class zzhda<V> extends zzhfm implements ListenableFuture {
    private static final zza zzbv;
    static final Object zze = new Object();
    static final zzhep zzf = new zzhep(zzhcz.class);
    static final boolean zzg;
    volatile zzhcz.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
    abstract class zza {
        public /* synthetic */ zza(byte[] bArr) {
        }

        public abstract void zza(zze zzeVar, Thread thread);

        public abstract void zzb(zze zzeVar, zze zzeVar2);

        public abstract boolean zzc(zzhda zzhdaVar, zze zzeVar, zze zzeVar2);

        public abstract boolean zzd(zzhda zzhdaVar, zzhcz.zzd zzdVar, zzhcz.zzd zzdVar2);

        public abstract zze zze(zzhda zzhdaVar, zze zzeVar);

        public abstract zzhcz.zzd zzf(zzhda zzhdaVar, zzhcz.zzd zzdVar);

        public abstract boolean zzg(zzhda zzhdaVar, Object obj, Object obj2);
    }

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, C5142d.f36182D);
        private static final AtomicReferenceFieldUpdater<? super zzhda<?>, zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzhda.class, zze.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super zzhda<?>, zzhcz.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzhda.class, zzhcz.zzd.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super zzhda<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzhda.class, Object.class, "valueField");

        private zzb() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzc(zzhda zzhdaVar, zze zzeVar, zze zzeVar2) {
            AtomicReferenceFieldUpdater<? super zzhda<?>, zze> atomicReferenceFieldUpdater = zzc;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzhdaVar, zzeVar, zzeVar2)) {
                if (atomicReferenceFieldUpdater.get(zzhdaVar) != zzeVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzd(zzhda zzhdaVar, zzhcz.zzd zzdVar, zzhcz.zzd zzdVar2) {
            AtomicReferenceFieldUpdater<? super zzhda<?>, zzhcz.zzd> atomicReferenceFieldUpdater = zzd;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzhdaVar, zzdVar, zzdVar2)) {
                if (atomicReferenceFieldUpdater.get(zzhdaVar) != zzdVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zze zze(zzhda zzhdaVar, zze zzeVar) {
            return zzc.getAndSet(zzhdaVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zzhcz.zzd zzf(zzhda zzhdaVar, zzhcz.zzd zzdVar) {
            return zzd.getAndSet(zzhdaVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzg(zzhda zzhdaVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<? super zzhda<?>, Object> atomicReferenceFieldUpdater = zze;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzhdaVar, obj, obj2)) {
                if (atomicReferenceFieldUpdater.get(zzhdaVar) != obj) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ zzb(byte[] bArr) {
            super(null);
        }
    }

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zza(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzc(zzhda zzhdaVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzhdaVar) {
                try {
                    if (zzhdaVar.waitersField != zzeVar) {
                        return false;
                    }
                    zzhdaVar.waitersField = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzd(zzhda zzhdaVar, zzhcz.zzd zzdVar, zzhcz.zzd zzdVar2) {
            synchronized (zzhdaVar) {
                try {
                    if (zzhdaVar.listenersField != zzdVar) {
                        return false;
                    }
                    zzhdaVar.listenersField = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zze zze(zzhda zzhdaVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzhdaVar) {
                try {
                    zzeVar2 = zzhdaVar.waitersField;
                    if (zzeVar2 != zzeVar) {
                        zzhdaVar.waitersField = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zzhcz.zzd zzf(zzhda zzhdaVar, zzhcz.zzd zzdVar) {
            zzhcz.zzd zzdVar2;
            synchronized (zzhdaVar) {
                try {
                    zzdVar2 = zzhdaVar.listenersField;
                    if (zzdVar2 != zzdVar) {
                        zzhdaVar.listenersField = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzg(zzhda zzhdaVar, Object obj, Object obj2) {
            synchronized (zzhdaVar) {
                try {
                    if (zzhdaVar.valueField != obj) {
                        return false;
                    }
                    zzhdaVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(byte[] bArr) {
            super(null);
        }
    }

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;

        static {
            Unsafe zzi;
            try {
                try {
                    zzi = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    try {
                        zzi = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, zzhdb.zza);
                    } catch (Exception unused2) {
                        zzi = zzi();
                        Unsafe unsafe = zzi;
                    }
                }
                try {
                    zzc = zzi.objectFieldOffset(zzhda.class.getDeclaredField("waitersField"));
                    zzb = zzi.objectFieldOffset(zzhda.class.getDeclaredField("listenersField"));
                    zzd = zzi.objectFieldOffset(zzhda.class.getDeclaredField("valueField"));
                    zze = zzi.objectFieldOffset(zze.class.getDeclaredField("thread"));
                    zzf = zzi.objectFieldOffset(zze.class.getDeclaredField(C5142d.f36182D));
                    zza = zzi;
                } catch (NoSuchFieldException e) {
                    throw new RuntimeException(e);
                }
            } catch (Exception e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2);
            }
        }

        private zzd() {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Unsafe zzi() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzc(zzhda zzhdaVar, zze zzeVar, zze zzeVar2) {
            return AbstractC10420cC2.m11004a(zza, zzhdaVar, zzc, zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzd(zzhda zzhdaVar, zzhcz.zzd zzdVar, zzhcz.zzd zzdVar2) {
            return AbstractC10420cC2.m11004a(zza, zzhdaVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zze zze(zzhda zzhdaVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzhdaVar.waitersField;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzc(zzhdaVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final zzhcz.zzd zzf(zzhda zzhdaVar, zzhcz.zzd zzdVar) {
            zzhcz.zzd zzdVar2;
            do {
                zzdVar2 = zzhdaVar.listenersField;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zzd(zzhdaVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzhda.zza
        public final boolean zzg(zzhda zzhdaVar, Object obj, Object obj2) {
            return AbstractC10420cC2.m11004a(zza, zzhdaVar, zzd, obj, obj2);
        }

        public /* synthetic */ zzd(byte[] bArr) {
            super(null);
        }
    }

    /* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze(boolean z) {
        }

        public zze() {
            zzhda.zzv(this, Thread.currentThread());
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        zzg = z;
        String property = System.getProperty("java.runtime.name", "");
        byte[] bArr = null;
        if (property == null || property.contains(C5126m4.f35738d)) {
            try {
                zzcVar = new zzd(bArr);
            } catch (Error | Exception e) {
                try {
                    zzcVar = new zzb(bArr);
                    th = null;
                    th2 = e;
                } catch (Error | Exception e2) {
                    th = e2;
                    th2 = e;
                    zzcVar = new zzc(bArr);
                }
            }
        } else {
            try {
                zzcVar = new zzb(bArr);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(bArr);
            }
        }
        th = null;
        th2 = null;
        zzbv = zzcVar;
        if (th != null) {
            zzhep zzhepVar = zzf;
            Logger zza2 = zzhepVar.zza();
            Level level = Level.SEVERE;
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzhepVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    private final void zza(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waitersField;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                            break;
                        }
                    } else if (!zzbv.zzc(this, zzeVar2, zzeVar4)) {
                        break;
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public static boolean zzr(zzhda zzhdaVar, Object obj, Object obj2) {
        return zzbv.zzg(zzhdaVar, obj, obj2);
    }

    public static /* synthetic */ void zzv(zze zzeVar, Thread thread) {
        zzbv.zza(zzeVar, thread);
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    public final boolean zzp(zzhcz.zzd zzdVar, zzhcz.zzd zzdVar2) {
        return zzbv.zzd(this, zzdVar, zzdVar2);
    }

    public final zzhcz.zzd zzq(zzhcz.zzd zzdVar) {
        return zzbv.zzf(this, zzdVar);
    }

    public final void zzs() {
        for (zze zze2 = zzbv.zze(this, zze.zza); zze2 != null; zze2 = zze2.next) {
            Thread thread = zze2.thread;
            if (thread != null) {
                zze2.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object zzt(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        if ((obj != null) && zzhcz.zzh(obj)) {
            return zzhcz.zzg(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.waitersField;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                do {
                    zza zzaVar = zzbv;
                    zzaVar.zzb(zzeVar2, zzeVar);
                    if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                zza(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && zzhcz.zzh(obj2)) {
                                return zzhcz.zzg(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        zza(zzeVar2);
                    } else {
                        zzeVar = this.waitersField;
                    }
                } while (zzeVar != zze.zza);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzhcz.zzg(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && zzhcz.zzh(obj4)) {
                return zzhcz.zzg(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String obj5 = toString();
        String obj6 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj6.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        AbstractC0804Lz.m4607x(sb, "Waited ", j, " ");
        sb.append(lowerCase2);
        String sb2 = sb.toString();
        if (nanos + 1000 < 0) {
            String concat = sb2.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(convert).length() + concat.length() + 1 + String.valueOf(lowerCase).length());
                AbstractC0804Lz.m4607x(sb3, concat, convert, " ");
                sb3.append(lowerCase);
                String sb4 = sb3.toString();
                if (z) {
                    sb4 = sb4.concat(",");
                }
                concat = sb4.concat(" ");
            }
            if (z) {
                StringBuilder sb5 = new StringBuilder(String.valueOf(nanos2).length() + concat.length() + 13);
                sb5.append(concat);
                sb5.append(nanos2);
                sb5.append(" nanoseconds ");
                concat = sb5.toString();
            }
            sb2 = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(sb2.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(GD0.m2530l(sb2, " for ", new StringBuilder(sb2.length() + 5 + String.valueOf(obj5).length()), obj5));
    }

    public final Object zzu() throws InterruptedException, ExecutionException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && zzhcz.zzh(obj2)) {
            return zzhcz.zzg(obj2);
        }
        zze zzeVar = this.waitersField;
        if (zzeVar != zze.zza) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = zzbv;
                zzaVar.zzb(zzeVar2, zzeVar);
                if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            zza(zzeVar2);
                            throw new InterruptedException();
                        }
                        obj = this.valueField;
                    } while (!((obj != null) & zzhcz.zzh(obj)));
                    return zzhcz.zzg(obj);
                }
                zzeVar = this.waitersField;
            } while (zzeVar != zze.zza);
        }
        Object obj3 = this.valueField;
        Objects.requireNonNull(obj3);
        return zzhcz.zzg(obj3);
    }
}
