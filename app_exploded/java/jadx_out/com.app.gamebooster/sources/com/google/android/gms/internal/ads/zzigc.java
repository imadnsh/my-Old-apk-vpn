package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzigc {
    private final zzigb zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzigc(zzigb zzigbVar) {
        zzigbVar.getClass();
        this.zza = zzigbVar;
        zzigbVar.zzd = this;
    }

    private final void zzQ(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
    }

    private final void zzR(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzigb zzigbVar = this.zza;
        int zzw = zzigbVar.zzw();
        zzigbVar.zzK();
        int zzB = zzigbVar.zzB(zzw);
        zzigbVar.zza++;
        zziizVar.zzg(obj, this, zzigmVar);
        zzigbVar.zzb(0);
        zzigbVar.zza--;
        if (zzigbVar.zzD() != 0) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzigbVar.zzC(zzB);
    }

    private final Object zzS(zziiz zziizVar, zzigm zzigmVar) throws IOException {
        Object zza = zziizVar.zza();
        zzR(zza, zziizVar, zzigmVar);
        zziizVar.zzk(zza);
        return zza;
    }

    private final void zzT(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzigb zzigbVar = this.zza;
        zzigbVar.zzK();
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        zzigbVar.zzb++;
        try {
            zziizVar.zzg(obj, this, zzigmVar);
            if (this.zzb == this.zzc) {
            } else {
                throw new zzihu("Failed to parse the message.");
            }
        } finally {
            zzigb zzigbVar2 = this.zza;
            zzigbVar2.zzb--;
            this.zzc = i;
        }
    }

    private final Object zzU(zzijx zzijxVar, Class cls, zzigm zzigmVar) throws IOException {
        zzijx zzijxVar2 = zzijx.zza;
        switch (zzijxVar.ordinal()) {
            case 0:
                return Double.valueOf(zze());
            case 1:
                return Float.valueOf(zzf());
            case 2:
                return Long.valueOf(zzh());
            case 3:
                return Long.valueOf(zzg());
            case 4:
                return Integer.valueOf(zzi());
            case 5:
                return Long.valueOf(zzj());
            case 6:
                return Integer.valueOf(zzk());
            case 7:
                return Boolean.valueOf(zzl());
            case 8:
                return zzn();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                zzQ(2);
                return zzS(zziis.zza().zzb(cls), zzigmVar);
            case 11:
                return zzq();
            case 12:
                return Integer.valueOf(zzr());
            case 13:
                return Integer.valueOf(zzs());
            case 14:
                return Integer.valueOf(zzt());
            case 15:
                return Long.valueOf(zzu());
            case 16:
                return Integer.valueOf(zzv());
            case 17:
                return Long.valueOf(zzw());
        }
    }

    private final void zzV(int i) throws IOException {
        if (this.zza.zzF() != i) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static final void zzW(int i) throws IOException {
        if ((i & 3) != 0) {
            throw new zzihu("Failed to parse the message.");
        }
    }

    private static final void zzX(int i) throws IOException {
        if ((i & 7) != 0) {
            throw new zzihu("Failed to parse the message.");
        }
    }

    public static zzigc zza(zzigb zzigbVar) {
        Object obj = zzigbVar.zzd;
        return obj != null ? (zzigc) obj : new zzigc(zzigbVar);
    }

    public final void zzA(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zziia) {
            zziia zziiaVar = (zziia) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzg());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzg());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzg()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzg()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzB(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzh());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzh());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzh()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzh()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzC(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zziia) {
            zziia zziiaVar = (zziia) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzX(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zziiaVar.zzd(zzigbVar.zzi());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzi());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzX(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Long.valueOf(zzigbVar3.zzi()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzi()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzD(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzW(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zzihdVar.zzi(zzigbVar.zzj());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            if (i2 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzj());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzW(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzj()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            if (i3 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzj()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzE(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzifn) {
            zzifn zzifnVar = (zzifn) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzifnVar.zzg(zzigbVar.zzk());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzifnVar.zzg(zzigbVar2.zzk());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Boolean.valueOf(zzigbVar3.zzk()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Boolean.valueOf(zzigbVar4.zzk()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzF(List list, boolean z) throws IOException {
        int zza;
        int i;
        if ((this.zzb & 7) != 2) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzihx) && !z) {
            zzihx zzihxVar = (zzihx) list;
            do {
                zzq();
                zzihxVar.zzb();
                zzigb zzigbVar = this.zza;
                if (zzigbVar.zzE()) {
                    return;
                } else {
                    i = zzigbVar.zza();
                }
            } while (i == this.zzb);
        } else {
            do {
                list.add(z ? zzn() : zzm());
                zzigb zzigbVar2 = this.zza;
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    zza = zzigbVar2.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzG(List list, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        int zza;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzS(zziizVar, zzigmVar));
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE() || this.zzd != 0) {
                return;
            } else {
                zza = zzigbVar.zza();
            }
        } while (zza == i);
        this.zzd = zza;
    }

    @Deprecated
    public final void zzH(List list, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        int zza;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
        do {
            Object zza2 = zziizVar.zza();
            zzT(zza2, zziizVar, zzigmVar);
            zziizVar.zzk(zza2);
            list.add(zza2);
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE() || this.zzd != 0) {
                return;
            } else {
                zza = zzigbVar.zza();
            }
        } while (zza == i);
        this.zzd = zza;
    }

    public final void zzI(List list) throws IOException {
        int zza;
        if ((this.zzb & 7) != 2) {
            throw new zziht("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzq());
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE()) {
                return;
            } else {
                zza = zzigbVar.zza();
            }
        } while (zza == this.zzb);
        this.zzd = zza;
    }

    public final void zzJ(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzo());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzo());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzo()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzo()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzK(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzp());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzp());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzp()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzp()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzL(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzW(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zzihdVar.zzi(zzigbVar.zzq());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            if (i2 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzq());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzW(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzq()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            if (i3 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzq()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzM(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zziia) {
            zziia zziiaVar = (zziia) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzX(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zziiaVar.zzd(zzigbVar.zzr());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzr());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzX(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Long.valueOf(zzigbVar3.zzr()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzr()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzN(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzihd) {
            zzihd zzihdVar = (zzihd) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzs());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzs());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzs()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzs()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzO(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zziia) {
            zziia zziiaVar = (zziia) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzt());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzt());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzt()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzt()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        r10.put(r3, r5);
        r10 = r9.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        if (r10.zzD() != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0066, code lost:
    
        r10.zzC(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0069, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0071, code lost:
    
        throw new com.google.android.gms.internal.ads.zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzP(java.util.Map r10, com.google.android.gms.internal.ads.zziib r11, com.google.android.gms.internal.ads.zzigm r12) throws java.io.IOException {
        /*
            r9 = this;
            r0 = 2
            r9.zzQ(r0)
            com.google.android.gms.internal.ads.zzigb r1 = r9.zza
            int r2 = r1.zzo()
            int r2 = r1.zzB(r2)
            java.lang.Object r3 = r11.zzb
            java.lang.Object r4 = r11.zzd
            r5 = r4
        L13:
            int r6 = r9.zzb()     // Catch: java.lang.Throwable -> L37
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L5b
            boolean r7 = r1.zzE()     // Catch: java.lang.Throwable -> L37
            if (r7 == 0) goto L23
            goto L5b
        L23:
            r7 = 1
            java.lang.String r8 = "Unable to parse map entry."
            if (r6 == r7) goto L46
            if (r6 == r0) goto L3b
            boolean r6 = r9.zzd()     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            if (r6 == 0) goto L31
            goto L13
        L31:
            com.google.android.gms.internal.ads.zzihu r6 = new com.google.android.gms.internal.ads.zzihu     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            throw r6     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
        L37:
            r10 = move-exception
            goto L72
        L39:
            r6 = move-exception
            goto L4e
        L3b:
            com.google.android.gms.internal.ads.zzijx r6 = r11.zzc     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            java.lang.Class r7 = r4.getClass()     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            java.lang.Object r5 = r9.zzU(r6, r7, r12)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            goto L13
        L46:
            com.google.android.gms.internal.ads.zzijx r6 = r11.zza     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            r7 = 0
            java.lang.Object r3 = r9.zzU(r6, r7, r7)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.internal.ads.zziht -> L39
            goto L13
        L4e:
            boolean r7 = r9.zzd()     // Catch: java.lang.Throwable -> L37
            if (r7 == 0) goto L55
            goto L13
        L55:
            com.google.android.gms.internal.ads.zzihu r10 = new com.google.android.gms.internal.ads.zzihu     // Catch: java.lang.Throwable -> L37
            r10.<init>(r8, r6)     // Catch: java.lang.Throwable -> L37
            throw r10     // Catch: java.lang.Throwable -> L37
        L5b:
            r10.put(r3, r5)     // Catch: java.lang.Throwable -> L37
            com.google.android.gms.internal.ads.zzigb r10 = r9.zza     // Catch: java.lang.Throwable -> L37
            int r11 = r10.zzD()     // Catch: java.lang.Throwable -> L37
            if (r11 != 0) goto L6a
            r10.zzC(r2)
            return
        L6a:
            com.google.android.gms.internal.ads.zzihu r10 = new com.google.android.gms.internal.ads.zzihu     // Catch: java.lang.Throwable -> L37
            java.lang.String r11 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L37
            throw r10     // Catch: java.lang.Throwable -> L37
        L72:
            com.google.android.gms.internal.ads.zzigb r11 = r9.zza
            r11.zzC(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzigc.zzP(java.util.Map, com.google.android.gms.internal.ads.zziib, com.google.android.gms.internal.ads.zzigm):void");
    }

    public final int zzb() throws IOException {
        int i = this.zzd;
        if (i != 0) {
            this.zzb = i;
            this.zzd = 0;
        } else {
            i = this.zza.zza();
            this.zzb = i;
        }
        if (i == 0 || i == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final boolean zzd() throws IOException {
        int i;
        zzigb zzigbVar = this.zza;
        if (zzigbVar.zzE() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return zzigbVar.zzc(i);
    }

    public final double zze() throws IOException {
        zzQ(1);
        return this.zza.zzd();
    }

    public final float zzf() throws IOException {
        zzQ(5);
        return this.zza.zze();
    }

    public final long zzg() throws IOException {
        zzQ(0);
        return this.zza.zzf();
    }

    public final long zzh() throws IOException {
        zzQ(0);
        return this.zza.zzg();
    }

    public final int zzi() throws IOException {
        zzQ(0);
        return this.zza.zzh();
    }

    public final long zzj() throws IOException {
        zzQ(1);
        return this.zza.zzi();
    }

    public final int zzk() throws IOException {
        zzQ(5);
        return this.zza.zzj();
    }

    public final boolean zzl() throws IOException {
        zzQ(0);
        return this.zza.zzk();
    }

    public final String zzm() throws IOException {
        zzQ(2);
        return this.zza.zzl();
    }

    public final String zzn() throws IOException {
        zzQ(2);
        return this.zza.zzm();
    }

    public final void zzo(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzQ(2);
        zzR(obj, zziizVar, zzigmVar);
    }

    public final void zzp(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzQ(3);
        zzT(obj, zziizVar, zzigmVar);
    }

    public final zzifx zzq() throws IOException {
        zzQ(2);
        return this.zza.zzn();
    }

    public final int zzr() throws IOException {
        zzQ(0);
        return this.zza.zzo();
    }

    public final int zzs() throws IOException {
        zzQ(0);
        return this.zza.zzp();
    }

    public final int zzt() throws IOException {
        zzQ(5);
        return this.zza.zzq();
    }

    public final long zzu() throws IOException {
        zzQ(1);
        return this.zza.zzr();
    }

    public final int zzv() throws IOException {
        zzQ(0);
        return this.zza.zzs();
    }

    public final long zzw() throws IOException {
        zzQ(0);
        return this.zza.zzt();
    }

    public final void zzx(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzigj) {
            zzigj zzigjVar = (zzigj) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzX(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zzigjVar.zzg(zzigbVar.zzd());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzigjVar.zzg(zzigbVar2.zzd());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzX(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Double.valueOf(zzigbVar3.zzd()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Double.valueOf(zzigbVar4.zzd()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzy(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zzigt) {
            zzigt zzigtVar = (zzigt) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzigb zzigbVar = this.zza;
                int zzo = zzigbVar.zzo();
                zzW(zzo);
                int zzF = zzigbVar.zzF() + zzo;
                do {
                    zzigtVar.zzg(zzigbVar.zze());
                } while (zzigbVar.zzF() < zzF);
                return;
            }
            if (i2 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzigtVar.zzg(zzigbVar2.zze());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                zzigb zzigbVar3 = this.zza;
                int zzo2 = zzigbVar3.zzo();
                zzW(zzo2);
                int zzF2 = zzigbVar3.zzF() + zzo2;
                do {
                    list.add(Float.valueOf(zzigbVar3.zze()));
                } while (zzigbVar3.zzF() < zzF2);
                return;
            }
            if (i3 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Float.valueOf(zzigbVar4.zze()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }

    public final void zzz(List list) throws IOException {
        int zza;
        int i;
        if (list instanceof zziia) {
            zziia zziiaVar = (zziia) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar = this.zza;
                int zzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzf());
                } while (zzigbVar.zzF() < zzF);
                zzV(zzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzf());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    i = zzigbVar2.zza();
                }
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zziht("Protocol message tag had invalid wire type.");
                }
                zzigb zzigbVar3 = this.zza;
                int zzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzf()));
                } while (zzigbVar3.zzF() < zzF2);
                zzV(zzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzf()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    zza = zzigbVar4.zza();
                }
            } while (zza == this.zzb);
            i = zza;
        }
        this.zzd = i;
    }
}
