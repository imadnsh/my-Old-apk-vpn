package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zztq extends zzcq {
    private zzhcn zzd;
    private zzhcn zze;

    @Override // com.google.android.gms.internal.ads.zzcp
    public final void zzd(ByteBuffer byteBuffer) {
        zzhcn zzhcnVar = this.zze;
        zzhcnVar.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer zzk = zzk(((limit - position) / this.zzb.zze) * this.zzc.zze);
        while (position < limit) {
            for (int i = 0; i < zzhcnVar.zzg(); i++) {
                int zzI = (zzfq.zzI(this.zzb.zzd) * zzhcnVar.zzh(i)) + position;
                int i2 = this.zzb.zzd;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 21) {
                                if (i2 != 22) {
                                    if (i2 != 268435456) {
                                        if (i2 != 1342177280) {
                                            if (i2 != 1610612736) {
                                                if (i2 != 1879048192) {
                                                    if (i2 != 1895825408) {
                                                        if (i2 != 1912602624) {
                                                            throw new IllegalStateException(AbstractC13186t92.m34591i(i2, "Unexpected encoding: ", new StringBuilder(String.valueOf(i2).length() + 21)));
                                                        }
                                                    }
                                                }
                                                zzk.putDouble(byteBuffer.getDouble(zzI));
                                            }
                                        }
                                    }
                                }
                                zzk.putInt(byteBuffer.getInt(zzI));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte b = byteBuffer.get(order == byteOrder ? zzI : zzI + 2);
                            byte b2 = byteBuffer.get(zzI + 1);
                            if (byteBuffer.order() == byteOrder) {
                                zzI += 2;
                            }
                            int i3 = ((b << 24) & (-16777216)) | ((b2 << 16) & 16711680) | ((byteBuffer.get(zzI) << 8) & 65280);
                            int i4 = i3 >> 8;
                            zzgvz.zzf((i4 & (-16777216)) == 0 || (i4 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i4));
                            zzgvz.zza(zzk.remaining() >= 3);
                            zzk.put((byte) (zzk.order() == byteOrder ? (i3 >> 24) & 255 : i4 & 255)).put((byte) ((i3 >> 16) & 255)).put((byte) (zzk.order() == byteOrder ? i4 & 255 : (i3 >> 24) & 255));
                        }
                        zzk.putFloat(byteBuffer.getFloat(zzI));
                    } else {
                        zzk.put(byteBuffer.get(zzI));
                    }
                }
                zzk.putShort(byteBuffer.getShort(zzI));
            }
            position += this.zzb.zze;
        }
        byteBuffer.position(limit);
        zzk.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final zzcl zzm(zzcl zzclVar) throws zzco {
        zzhcn zzhcnVar = this.zzd;
        if (zzhcnVar == null) {
            return zzcl.zza;
        }
        int i = zzclVar.zzd;
        if (!zzfq.zzE(i)) {
            throw new zzco("Unhandled input format:", zzclVar);
        }
        int zzg = zzhcnVar.zzg();
        int i2 = zzclVar.zzc;
        boolean z = i2 != zzg;
        int i3 = 0;
        while (i3 < zzg) {
            int zzh = zzhcnVar.zzh(i3);
            if (zzh >= i2) {
                String zzhcnVar2 = zzhcnVar.toString();
                throw new zzco(GD0.m2530l("Channel map (", zzhcnVar2, new StringBuilder(zzhcnVar2.length() + 59), ") trying to access non-existent input channel."), zzclVar);
            }
            z |= zzh != i3;
            i3++;
        }
        return z ? new zzcl(zzclVar.zzb, zzg, i) : zzcl.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzo(zzcn zzcnVar) {
        this.zze = this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzp() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzq(zzhcn zzhcnVar) {
        this.zzd = zzhcnVar;
    }
}
