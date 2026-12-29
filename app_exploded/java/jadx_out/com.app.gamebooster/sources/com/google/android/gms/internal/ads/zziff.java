package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zziff;
import com.google.android.gms.internal.ads.zzifg;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import p000.A11;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zziff<MessageType extends zzifg<MessageType, BuilderType>, BuilderType extends zziff<MessageType, BuilderType>> implements zziih {
    private String zza(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 16 + String.valueOf(str).length() + 44);
        AbstractC8323vk.m35210u(sb, "Reading ", name, " from a ", str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    public static zzijj zzaR(zziii zziiiVar) {
        return new zzijj(zziiiVar);
    }

    @Deprecated
    public static <T> void zzaS(Iterable<T> iterable, Collection<? super T> collection) {
        zzaT(iterable, (List) collection);
    }

    public static <T> void zzaT(Iterable<T> iterable, List<? super T> list) {
        iterable.getClass();
        if (!(iterable instanceof zzihx)) {
            if (iterable instanceof zziir) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List zza = ((zzihx) iterable).zza();
        zzihx zzihxVar = (zzihx) list;
        int size = list.size();
        for (Object obj : zza) {
            if (obj == null) {
                int size2 = zzihxVar.size() - size;
                String m4813t = AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(size2).length() + 26), "Element at index ", size2, " is null.");
                int size3 = zzihxVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(m4813t);
                    }
                    zzihxVar.remove(size3);
                }
            } else if (obj instanceof zzifx) {
                zzihxVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                zzifx.zzt(bArr, 0, bArr.length);
                zzihxVar.zzb();
            } else {
                zzihxVar.add((String) obj);
            }
        }
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zziit) {
                ((zziit) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            A11 a11 = (Object) list2.get(i);
            if (a11 == null) {
                zzc(list, size2);
            }
            list.add(a11);
        }
    }

    private static void zzc(List<?> list, int i) {
        int size = list.size() - i;
        String m4813t = AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(m4813t);
            }
            list.remove(size2);
        }
    }

    @Override // 
    /* renamed from: zzaC, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract BuilderType zzbf();

    /* renamed from: zzaD, reason: merged with bridge method [inline-methods] */
    public BuilderType zzbe(zzigb zzigbVar) throws IOException {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        return zzbd(zzigbVar, zzigm.zza);
    }

    @Override // 
    /* renamed from: zzaE, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException;

    public BuilderType zzaF(zzifx zzifxVar) throws zzihu {
        try {
            zzigb zzm = zzifxVar.zzm();
            zzbe(zzm);
            zzm.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("ByteString"), e2);
        }
    }

    public BuilderType zzaG(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        try {
            zzigb zzm = zzifxVar.zzm();
            zzbd(zzm, zzigmVar);
            zzm.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("ByteString"), e2);
        }
    }

    /* renamed from: zzaH, reason: merged with bridge method [inline-methods] */
    public BuilderType zzba(byte[] bArr) throws zzihu {
        return zzaZ(bArr, 0, bArr.length);
    }

    @Override // 
    /* renamed from: zzaI, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaZ(byte[] bArr, int i, int i2) throws zzihu {
        try {
            zzigb zzJ = zzigb.zzJ(bArr, i, i2, false);
            zzbe(zzJ);
            zzJ.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    /* renamed from: zzaJ, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaY(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return zzaX(bArr, 0, bArr.length, zzigmVar);
    }

    @Override // 
    /* renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaX(byte[] bArr, int i, int i2, zzigm zzigmVar) throws zzihu {
        try {
            zzigb zzJ = zzigb.zzJ(bArr, i, i2, false);
            zzbd(zzJ, zzigmVar);
            zzJ.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    public BuilderType zzaL(InputStream inputStream) throws IOException {
        zzigb zzI = zzigb.zzI(inputStream, 4096);
        zzbe(zzI);
        zzI.zzb(0);
        return this;
    }

    public BuilderType zzaM(InputStream inputStream, zzigm zzigmVar) throws IOException {
        zzigb zzI = zzigb.zzI(inputStream, 4096);
        zzbd(zzI, zzigmVar);
        zzI.zzb(0);
        return this;
    }

    public boolean zzaN(InputStream inputStream, zzigm zzigmVar) throws IOException {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        int zzN = zzigb.zzN(read, inputStream);
        if (zzN < 0) {
            throw new zzihu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        zzaM(new zzife(inputStream, zzN), zzigmVar);
        return true;
    }

    public boolean zzaO(InputStream inputStream) throws IOException {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
        return zzaN(inputStream, zzigm.zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zzaP, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaU(zziii zziiiVar) {
        return (BuilderType) zzaQ((zzifg) zziiiVar);
    }

    public abstract BuilderType zzaQ(MessageType messagetype);

    public /* bridge */ /* synthetic */ zziih zzaV(InputStream inputStream, zzigm zzigmVar) throws IOException {
        zzaM(inputStream, zzigmVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzaW(InputStream inputStream) throws IOException {
        zzaL(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzbb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        zzaG(zzifxVar, zzigmVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzbc(zzifx zzifxVar) throws zzihu {
        zzaF(zzifxVar);
        return this;
    }
}
