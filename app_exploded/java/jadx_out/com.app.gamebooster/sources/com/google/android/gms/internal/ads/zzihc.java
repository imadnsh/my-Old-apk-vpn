package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzigw;
import com.google.android.gms.internal.ads.zzihc;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzihc<MessageT extends zzihc<MessageT, BuilderT>, BuilderT extends zzigw<MessageT, BuilderT>> extends zzifg<MessageT, BuilderT> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static final ConcurrentMap<Class<?>, Object> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc = -1;
    protected zzijl zzt = zzijl.zza();

    public static <ContainingType extends zziii, ExtensionT> zziha<ContainingType, ExtensionT> zzbA(ContainingType containingtype, zziii zziiiVar, zzihh zzihhVar, int i, zzijx zzijxVar, boolean z, Class cls) {
        return new zziha<>(containingtype, zziit.zzd(), zziiiVar, new zzigz(zzihhVar, i, zzijxVar, true, z), cls);
    }

    public static Method zzbB(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            int length = name.length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 43 + 2);
            AbstractC8323vk.m35210u(sb, "Generated message class \"", name, "\" missing method \"", str);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public static Object zzbC(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static zzihk zzbD() {
        return zzihd.zzd();
    }

    public static zzihk zzbE(zzihk zzihkVar) {
        int size = zzihkVar.size();
        return zzihkVar.zzh(size + size);
    }

    public static zzihn zzbF() {
        return zziia.zzg();
    }

    public static zzihn zzbG(zzihn zzihnVar) {
        int size = zzihnVar.size();
        return zzihnVar.zzh(size + size);
    }

    public static zzihj zzbH() {
        return zzigt.zzd();
    }

    public static zzihj zzbI(zzihj zzihjVar) {
        int size = zzihjVar.size();
        return zzihjVar.zzh(size + size);
    }

    public static zzihf zzbJ() {
        return zzigj.zzd();
    }

    public static zzihf zzbK(zzihf zzihfVar) {
        int size = zzihfVar.size();
        return zzihfVar.zzh(size + size);
    }

    public static zzihe zzbL() {
        return zzifn.zzd();
    }

    public static zzihe zzbM(zzihe zziheVar) {
        int size = zziheVar.size();
        return zziheVar.zzh(size + size);
    }

    public static <E> zziho<E> zzbN() {
        return zziit.zzd();
    }

    public static <E> zziho<E> zzbO(zziho<E> zzihoVar) {
        int size = zzihoVar.size();
        return zzihoVar.zzh(size + size);
    }

    public static <T extends zzihc<T, ?>> T zzbP(T t, zzigb zzigbVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) t.zzbg();
        try {
            zziiz zzb2 = zziis.zza().zzb(t2.getClass());
            zzb2.zzg(t2, zzigc.zza(zzigbVar), zzigmVar);
            zzb2.zzk(t2);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (zzijj e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzihu) {
                throw ((zzihu) e3.getCause());
            }
            throw new zzihu(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzihu) {
                throw ((zzihu) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends zzihc<T, ?>> T zzbQ(T t, zzigb zzigbVar) throws zzihu {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        return (T) zzbP(t, zzigbVar, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> T zzbR(T t, ByteBuffer byteBuffer, zzigm zzigmVar) throws zzihu {
        zzigb zzJ;
        if (byteBuffer.hasArray()) {
            zzJ = zzigb.zzJ(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            zzJ = zzigb.zzJ(bArr, 0, remaining, true);
        }
        T t2 = (T) zzca(t, zzJ, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbS(T t, ByteBuffer byteBuffer) throws zzihu {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        return (T) zzbR(t, byteBuffer, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> T zzbT(T t, zzifx zzifxVar) throws zzihu {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        T t2 = (T) zzbU(t, zzifxVar, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbU(T t, zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzj(t, zzifxVar, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbV(T t, byte[] bArr) throws zzihu {
        int length = bArr.length;
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        T t2 = (T) zzh(t, bArr, 0, length, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbW(T t, byte[] bArr, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzh(t, bArr, 0, bArr.length, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbX(T t, InputStream inputStream) throws zzihu {
        zzigb zzI = zzigb.zzI(inputStream, 4096);
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        T t2 = (T) zzbP(t, zzI, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbY(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzbP(t, zzigb.zzI(inputStream, 4096), zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbZ(T t, zzigb zzigbVar) throws zzihu {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        return (T) zzca(t, zzigbVar, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> zziiq<T> zzbt(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            zzbu(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            throw new IllegalStateException("Default instance cannot be null.");
        }
        if (obj instanceof zziiq) {
            return (zziiq) obj;
        }
        zzigx zzigxVar = new zzigx((zzihc) obj);
        return concurrentMap.replace(cls, obj, zzigxVar) ? zzigxVar : (zziiq) concurrentMap.get(cls);
    }

    public static <T extends zzihc> T zzbu(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            obj = ((zzigw) ((zzihc) zzijr.zza(cls)).zzde(zzihb.NEW_BUILDER, null, null)).zzbx();
            if (obj == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, obj);
        }
        return obj instanceof zzihc ? (T) obj : (T) ((zzigx) obj).zzc();
    }

    public static <T extends zzihc<T, ?>> void zzbv(Class<T> cls, T t) {
        t.zzaY();
        zzd.put(cls, t);
    }

    public static Object zzbx(zziii zziiiVar, String str, Object[] objArr) {
        return new zziiu(zziiiVar, str, objArr);
    }

    public static <ContainingType extends zziii, ExtensionT> zziha<ContainingType, ExtensionT> zzbz(ContainingType containingtype, ExtensionT extensiont, zziii zziiiVar, zzihh zzihhVar, int i, zzijx zzijxVar, Class cls) {
        return new zziha<>(containingtype, extensiont, zziiiVar, new zzigz(zzihhVar, i, zzijxVar, false, false), cls);
    }

    private void zzc() {
        if (this.zzt == zzijl.zza()) {
            this.zzt = zzijl.zzb();
        }
    }

    public static <T extends zzihc<T, ?>> T zzca(T t, zzigb zzigbVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzbP(t, zzigbVar, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzcb(T t, InputStream inputStream) throws zzihu {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        T t2 = (T) zzk(t, inputStream, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzcc(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzk(t, inputStream, zzigmVar);
        zzi(t2);
        return t2;
    }

    private int zzd(zziiz<?> zziizVar) {
        if (zziizVar != null) {
            return zziizVar.zze(this);
        }
        return zziis.zza().zzb(getClass()).zze(this);
    }

    private static <MessageT extends zzigy<MessageT, BuilderT>, BuilderT, T> zziha<MessageT, T> zze(zzigk<MessageT, T> zzigkVar) {
        return (zziha) zzigkVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzihc<T, ?>> boolean zzg(T t, boolean z) {
        Object zzde = t.zzde(zzihb.GET_MEMOIZED_IS_INITIALIZED, null, null);
        if (zzde == null) {
            return true;
        }
        if (zzde instanceof Byte) {
            byte byteValue = ((Byte) zzde).byteValue();
            if (byteValue == 1) {
                return true;
            }
            if (byteValue == 0) {
                return false;
            }
        }
        boolean zzl = zziis.zza().zzb(t.getClass()).zzl(t);
        if (z) {
            t.zzde(zzihb.SET_MEMOIZED_IS_INITIALIZED, true != zzl ? null : t, null);
        }
        return zzl;
    }

    private static <T extends zzihc<T, ?>> T zzh(T t, byte[] bArr, int i, int i2, zzigm zzigmVar) throws zzihu {
        if (i2 == 0) {
            return t;
        }
        T t2 = (T) t.zzbg();
        try {
            zziiz zzb2 = zziis.zza().zzb(t2.getClass());
            zzb2.zzj(t2, bArr, i, i + i2, new zzifl(zzigmVar));
            zzb2.zzk(t2);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (zzijj e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzihu) {
                throw ((zzihu) e3.getCause());
            }
            throw new zzihu(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static <T extends zzihc<T, ?>> T zzi(T t) throws zzihu {
        if (t == null || t.zzbi()) {
            return t;
        }
        throw t.zzaU().zza();
    }

    private static <T extends zzihc<T, ?>> T zzj(T t, zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        zzigb zzm = zzifxVar.zzm();
        T t2 = (T) zzbP(t, zzm, zzigmVar);
        zzm.zzb(0);
        return t2;
    }

    private static <T extends zzihc<T, ?>> T zzk(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            zzigb zzI = zzigb.zzI(new zzife(inputStream, zzigb.zzN(read, inputStream)), 4096);
            T t2 = (T) zzbP(t, zzI, zzigmVar);
            zzI.zzb(0);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (IOException e2) {
            throw new zzihu(e2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zziis.zza().zzb(getClass()).zzb(this, (zzihc) obj);
    }

    public int hashCode() {
        if (zzaX()) {
            return zzbh();
        }
        if (zzbc()) {
            zzba(zzbh());
        }
        return zzaZ();
    }

    public String toString() {
        return zziik.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public final int zzaQ() {
        return this.zzc & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public void zzaR(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC13186t92.m34591i(i, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i).length() + 42)));
        }
        this.zzc = i | (this.zzc & Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public int zzaT(zziiz zziizVar) {
        if (zzaX()) {
            int zzd2 = zzd(zziizVar);
            if (zzd2 >= 0) {
                return zzd2;
            }
            throw new IllegalStateException(AbstractC13186t92.m34591i(zzd2, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(zzd2).length() + 42)));
        }
        if (zzaQ() != Integer.MAX_VALUE) {
            return zzaQ();
        }
        int zzd3 = zzd(zziizVar);
        zzaR(zzd3);
        return zzd3;
    }

    public final boolean zzaX() {
        return this.zzc < 0;
    }

    public final void zzaY() {
        this.zzc &= Integer.MAX_VALUE;
    }

    public final int zzaZ() {
        return this.zzq;
    }

    public final void zzba(int i) {
        this.zzq = i;
    }

    public final void zzbb() {
        this.zzq = 0;
    }

    public final boolean zzbc() {
        return zzaZ() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public final zziiq<MessageT> zzbd() {
        return zzbt(getClass());
    }

    @Override // com.google.android.gms.internal.ads.zziij
    /* renamed from: zzbe, reason: merged with bridge method [inline-methods] */
    public final MessageT zzbw() {
        return (MessageT) zzbu(getClass());
    }

    @Override // com.google.android.gms.internal.ads.zziii
    /* renamed from: zzbf, reason: merged with bridge method [inline-methods] */
    public final BuilderT zzcZ() {
        return (BuilderT) zzde(zzihb.NEW_BUILDER, null, null);
    }

    public final MessageT zzbg() {
        return (MessageT) zzde(zzihb.NEW_MUTABLE_INSTANCE, null, null);
    }

    public final int zzbh() {
        return zziis.zza().zzb(getClass()).zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zziij
    public final boolean zzbi() {
        return zzg(this, true);
    }

    public final boolean zzbj(int i, zzigb zzigbVar) throws IOException {
        if ((i & 7) == 4) {
            return false;
        }
        zzc();
        return this.zzt.zzl(i, zzigbVar);
    }

    public final void zzbk(int i, int i2) {
        zzc();
        zzijl zzijlVar = this.zzt;
        zzijlVar.zze();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzijlVar.zzk(i << 3, Long.valueOf(i2));
    }

    public final void zzbl(int i, zzifx zzifxVar) {
        zzc();
        zzijl zzijlVar = this.zzt;
        zzijlVar.zze();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzijlVar.zzk((i << 3) | 2, zzifxVar);
    }

    public final void zzbm() {
        zziis.zza().zzb(getClass()).zzk(this);
        zzaY();
    }

    public final <Message2T extends zzihc<Message2T, Builder2T>, Builder2T extends zzigw<Message2T, Builder2T>> Builder2T zzbn() {
        return (Builder2T) zzde(zzihb.NEW_BUILDER, null, null);
    }

    public final <Message2T extends zzihc<Message2T, Builder2T>, Builder2T extends zzigw<Message2T, Builder2T>> Builder2T zzbo(Message2T message2t) {
        Builder2T builder2t = (Builder2T) zzbn();
        builder2t.zzbo(message2t);
        return builder2t;
    }

    /* renamed from: zzbp, reason: merged with bridge method [inline-methods] */
    public final BuilderT zzcd() {
        BuilderT buildert = (BuilderT) zzde(zzihb.NEW_BUILDER, null, null);
        buildert.zzbo(this);
        return buildert;
    }

    public final void zzbq() {
        zzaR(Integer.MAX_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public int zzbr() {
        return zzaT(null);
    }

    public final Object zzbs() throws Exception {
        return zzde(zzihb.BUILD_MESSAGE_INFO, null, null);
    }

    public final void zzby(zzijl zzijlVar) {
        this.zzt = zzijl.zzc(this.zzt, zzijlVar);
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public void zzcY(zzigh zzighVar) throws IOException {
        zziis.zza().zzb(getClass()).zzf(this, zzigi.zza(zzighVar));
    }

    public abstract Object zzde(zzihb zzihbVar, Object obj, Object obj2);
}
