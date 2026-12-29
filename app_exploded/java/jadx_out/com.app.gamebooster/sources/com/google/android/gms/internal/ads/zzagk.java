package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.media3.common.C1848C;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagk implements zzagu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final zzagj zzc = new zzagj(zzagh.zza);
    private static final zzagj zzd = new zzagj(zzagg.zza);
    private zzgzb zze;
    private final zzaof zzf = new zzaoa();

    private final void zzc(int i, List list) {
        switch (i) {
            case 0:
                list.add(new zzaqe());
                break;
            case 1:
                list.add(new zzaqh());
                break;
            case 2:
                list.add(new zzaqk(0));
                break;
            case 3:
                list.add(new zzaif(0));
                break;
            case 4:
                zzago zza2 = zzc.zza(0);
                if (zza2 == null) {
                    list.add(new zzaiw(0));
                    break;
                } else {
                    list.add(zza2);
                    break;
                }
            case 5:
                list.add(new zzaiz());
                break;
            case 6:
                list.add(new zzala(this.zzf, 0));
                break;
            case 7:
                list.add(new zzali(0, C1848C.TIME_UNSET));
                break;
            case 8:
                zzaof zzaofVar = this.zzf;
                list.add(new zzaml(zzaofVar, IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED, null, null, zzgzb.zzi(), null));
                list.add(new zzamx(zzaofVar, 160));
                break;
            case 9:
                list.add(new zzano());
                break;
            case 10:
                list.add(new zzaro());
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzgzb.zzi();
                }
                list.add(new zzarz(1, 0, this.zzf, new zzfn(0L), new zzaqm(0, this.zze), 112800));
                break;
            case 12:
                list.add(new zzasm());
                break;
            case 14:
                list.add(new zzajh(0));
                break;
            case 15:
                zzago zza3 = zzd.zza(new Object[0]);
                if (zza3 != null) {
                    list.add(zza3);
                    break;
                }
                break;
            case 16:
                list.add(new zzaij(0, this.zzf));
                break;
            case 17:
                list.add(new zzany());
                break;
            case 18:
                list.add(new zzasr());
                break;
            case 19:
                list.add(new zzair());
                break;
            case 20:
                list.add(new zzajf(0));
                break;
            case 21:
                list.add(new zzaiq());
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagu
    public final synchronized zzago[] zza() {
        return zzb(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01fb A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0003, B:6:0x0017, B:8:0x001f, B:13:0x01fb, B:14:0x01fe, B:19:0x03b2, B:20:0x03b5, B:22:0x03ba, B:25:0x03c0, B:27:0x03c3, B:31:0x03c6, B:36:0x0207, B:38:0x020f, B:40:0x021a, B:43:0x0226, B:45:0x022e, B:47:0x0239, B:50:0x0244, B:53:0x024f, B:56:0x025a, B:58:0x0262, B:60:0x026a, B:62:0x0276, B:64:0x0284, B:66:0x028f, B:69:0x029a, B:71:0x02a2, B:73:0x02b0, B:75:0x02be, B:77:0x02d0, B:79:0x02de, B:81:0x02ea, B:83:0x02f2, B:85:0x02fa, B:87:0x0302, B:89:0x030e, B:91:0x0316, B:93:0x0327, B:95:0x032f, B:97:0x033a, B:99:0x0342, B:101:0x034e, B:103:0x0356, B:105:0x0360, B:108:0x036a, B:111:0x0375, B:114:0x0380, B:116:0x0388, B:118:0x0393, B:120:0x039b, B:122:0x03a5, B:138:0x004a, B:139:0x0052, B:142:0x01c2, B:165:0x0057, B:168:0x0063, B:171:0x006f, B:174:0x007b, B:177:0x0087, B:180:0x0092, B:183:0x009e, B:186:0x00a9, B:189:0x00b4, B:192:0x00c0, B:195:0x00cc, B:198:0x00d8, B:201:0x00e3, B:204:0x00ee, B:207:0x00f9, B:210:0x0105, B:213:0x0110, B:216:0x011b, B:219:0x0127, B:222:0x0133, B:225:0x013f, B:228:0x014b, B:231:0x0157, B:234:0x0163, B:237:0x016e, B:240:0x0179, B:243:0x0184, B:246:0x018f, B:249:0x0199, B:252:0x01a3, B:255:0x01ad, B:258:0x01b7), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03ba A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0003, B:6:0x0017, B:8:0x001f, B:13:0x01fb, B:14:0x01fe, B:19:0x03b2, B:20:0x03b5, B:22:0x03ba, B:25:0x03c0, B:27:0x03c3, B:31:0x03c6, B:36:0x0207, B:38:0x020f, B:40:0x021a, B:43:0x0226, B:45:0x022e, B:47:0x0239, B:50:0x0244, B:53:0x024f, B:56:0x025a, B:58:0x0262, B:60:0x026a, B:62:0x0276, B:64:0x0284, B:66:0x028f, B:69:0x029a, B:71:0x02a2, B:73:0x02b0, B:75:0x02be, B:77:0x02d0, B:79:0x02de, B:81:0x02ea, B:83:0x02f2, B:85:0x02fa, B:87:0x0302, B:89:0x030e, B:91:0x0316, B:93:0x0327, B:95:0x032f, B:97:0x033a, B:99:0x0342, B:101:0x034e, B:103:0x0356, B:105:0x0360, B:108:0x036a, B:111:0x0375, B:114:0x0380, B:116:0x0388, B:118:0x0393, B:120:0x039b, B:122:0x03a5, B:138:0x004a, B:139:0x0052, B:142:0x01c2, B:165:0x0057, B:168:0x0063, B:171:0x006f, B:174:0x007b, B:177:0x0087, B:180:0x0092, B:183:0x009e, B:186:0x00a9, B:189:0x00b4, B:192:0x00c0, B:195:0x00cc, B:198:0x00d8, B:201:0x00e3, B:204:0x00ee, B:207:0x00f9, B:210:0x0105, B:213:0x0110, B:216:0x011b, B:219:0x0127, B:222:0x0133, B:225:0x013f, B:228:0x014b, B:231:0x0157, B:234:0x0163, B:237:0x016e, B:240:0x0179, B:243:0x0184, B:246:0x018f, B:249:0x0199, B:252:0x01a3, B:255:0x01ad, B:258:0x01b7), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0207 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0003, B:6:0x0017, B:8:0x001f, B:13:0x01fb, B:14:0x01fe, B:19:0x03b2, B:20:0x03b5, B:22:0x03ba, B:25:0x03c0, B:27:0x03c3, B:31:0x03c6, B:36:0x0207, B:38:0x020f, B:40:0x021a, B:43:0x0226, B:45:0x022e, B:47:0x0239, B:50:0x0244, B:53:0x024f, B:56:0x025a, B:58:0x0262, B:60:0x026a, B:62:0x0276, B:64:0x0284, B:66:0x028f, B:69:0x029a, B:71:0x02a2, B:73:0x02b0, B:75:0x02be, B:77:0x02d0, B:79:0x02de, B:81:0x02ea, B:83:0x02f2, B:85:0x02fa, B:87:0x0302, B:89:0x030e, B:91:0x0316, B:93:0x0327, B:95:0x032f, B:97:0x033a, B:99:0x0342, B:101:0x034e, B:103:0x0356, B:105:0x0360, B:108:0x036a, B:111:0x0375, B:114:0x0380, B:116:0x0388, B:118:0x0393, B:120:0x039b, B:122:0x03a5, B:138:0x004a, B:139:0x0052, B:142:0x01c2, B:165:0x0057, B:168:0x0063, B:171:0x006f, B:174:0x007b, B:177:0x0087, B:180:0x0092, B:183:0x009e, B:186:0x00a9, B:189:0x00b4, B:192:0x00c0, B:195:0x00cc, B:198:0x00d8, B:201:0x00e3, B:204:0x00ee, B:207:0x00f9, B:210:0x0105, B:213:0x0110, B:216:0x011b, B:219:0x0127, B:222:0x0133, B:225:0x013f, B:228:0x014b, B:231:0x0157, B:234:0x0163, B:237:0x016e, B:240:0x0179, B:243:0x0184, B:246:0x018f, B:249:0x0199, B:252:0x01a3, B:255:0x01ad, B:258:0x01b7), top: B:3:0x0003 }] */
    @Override // com.google.android.gms.internal.ads.zzagu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.google.android.gms.internal.ads.zzago[] zzb(android.net.Uri r25, java.util.Map r26) {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagk.zzb(android.net.Uri, java.util.Map):com.google.android.gms.internal.ads.zzago[]");
    }
}
