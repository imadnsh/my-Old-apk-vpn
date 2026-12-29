package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.nio.ByteOrder;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzain implements zzaig {
    public final zzgzb zza;
    private final int zzb;

    private zzain(int i, zzgzb zzgzbVar) {
        this.zzb = i;
        this.zza = zzgzbVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static zzain zzb(int i, zzey zzeyVar) {
        zzaig zzaioVar;
        String str;
        zzgyy zzgyyVar = new zzgyy();
        int zze = zzeyVar.zze();
        int i2 = -2;
        while (zzeyVar.zzd() > 8) {
            int zzC = zzeyVar.zzC();
            int zzg = zzeyVar.zzg() + zzeyVar.zzC();
            zzeyVar.zzf(zzg);
            if (zzC != 1414744396) {
                zzaio zzaioVar2 = null;
                switch (zzC) {
                    case 1718776947:
                        if (i2 == 2) {
                            zzeyVar.zzk(4);
                            int zzC2 = zzeyVar.zzC();
                            int zzC3 = zzeyVar.zzC();
                            zzeyVar.zzk(4);
                            int zzC4 = zzeyVar.zzC();
                            switch (zzC4) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = MimeTypes.VIDEO_MP42;
                                    break;
                                case 859066445:
                                    str = MimeTypes.VIDEO_MP43;
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = MimeTypes.VIDEO_MJPEG;
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str == null) {
                                MA2.m4669r(new StringBuilder(String.valueOf(zzC4).length() + 44), "Ignoring track with unsupported compression ", zzC4, "StreamFormatChunk");
                            } else {
                                zzt zztVar = new zzt();
                                zztVar.zzv(zzC2);
                                zztVar.zzw(zzC3);
                                zztVar.zzo(str);
                                zzaioVar2 = new zzaio(zztVar.zzQ());
                            }
                        } else if (i2 == 1) {
                            int zzu = zzeyVar.zzu();
                            String str2 = zzu != 1 ? zzu != 85 ? zzu != 255 ? zzu != 8192 ? zzu != 8193 ? null : MimeTypes.AUDIO_DTS : MimeTypes.AUDIO_AC3 : MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_MPEG : MimeTypes.AUDIO_RAW;
                            if (str2 != null) {
                                int zzu2 = zzeyVar.zzu();
                                int zzC5 = zzeyVar.zzC();
                                zzeyVar.zzk(6);
                                int zzC6 = zzfq.zzC(zzeyVar.zzu(), ByteOrder.LITTLE_ENDIAN);
                                int zzu3 = zzeyVar.zzd() > 0 ? zzeyVar.zzu() : 0;
                                zzt zztVar2 = new zzt();
                                zztVar2.zzo(str2);
                                zztVar2.zzH(zzu2);
                                zztVar2.zzJ(zzC5);
                                if (str2.equals(MimeTypes.AUDIO_RAW) && zzC6 != 0) {
                                    zztVar2.zzK(zzC6);
                                }
                                if (str2.equals(MimeTypes.AUDIO_AAC) && zzu3 > 0) {
                                    byte[] bArr = new byte[zzu3];
                                    zzeyVar.zzm(bArr, 0, zzu3);
                                    zztVar2.zzr(zzgzb.zzj(bArr));
                                }
                                zzaioVar = new zzaio(zztVar2.zzQ());
                                break;
                            } else {
                                MA2.m4669r(new StringBuilder(String.valueOf(zzu).length() + 43), "Ignoring track with unsupported format tag ", zzu, "StreamFormatChunk");
                            }
                        } else {
                            zzeh.zzc("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzfq.zzT(i2)));
                        }
                        zzaioVar = zzaioVar2;
                        break;
                    case 1751742049:
                        zzaioVar = zzaik.zzb(zzeyVar);
                        break;
                    case 1752331379:
                        zzaioVar = zzail.zzb(zzeyVar);
                        break;
                    case 1852994675:
                        zzaioVar = zzaip.zzb(zzeyVar);
                        break;
                    default:
                        zzaioVar = zzaioVar2;
                        break;
                }
            } else {
                zzaioVar = zzb(zzeyVar.zzC(), zzeyVar);
            }
            if (zzaioVar != null) {
                if (zzaioVar.zza() == 1752331379) {
                    i2 = ((zzail) zzaioVar).zzc();
                }
                zzgyyVar.zzf(zzaioVar);
            }
            zzeyVar.zzh(zzg);
            zzeyVar.zzf(zze);
        }
        return new zzain(i, zzgyyVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return this.zzb;
    }

    public final zzaig zzc(Class cls) {
        zzgzb zzgzbVar = this.zza;
        int size = zzgzbVar.size();
        int i = 0;
        while (i < size) {
            zzaig zzaigVar = (zzaig) zzgzbVar.get(i);
            i++;
            if (zzaigVar.getClass() == cls) {
                return zzaigVar;
            }
        }
        return null;
    }
}
