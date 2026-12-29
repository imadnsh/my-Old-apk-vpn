package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbiw;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzelf {
    private final zzbiq zza;
    private final Context zzb;
    private final zzekk zzc;
    private final VersionInfoParcel zzd;

    public zzelf(Context context, VersionInfoParcel versionInfoParcel, zzbiq zzbiqVar, zzekk zzekkVar) {
        this.zzb = context;
        this.zzd = versionInfoParcel;
        this.zza = zzbiqVar;
        this.zzc = zzekkVar;
    }

    public final void zza(final boolean z) {
        try {
            this.zzc.zza(new zzfpv() { // from class: com.google.android.gms.internal.ads.zzele
                @Override // com.google.android.gms.internal.ads.zzfpv
                public final /* synthetic */ Object zza(Object obj) {
                    zzelf.this.zzb(z, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e) {
            String valueOf = String.valueOf(e.getMessage());
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Error in offline signals database startup: ".concat(valueOf));
        }
    }

    public final /* synthetic */ Void zzb(boolean z, SQLiteDatabase sQLiteDatabase) {
        if (z) {
            this.zzb.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor query = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    arrayList.add(zzbiw.zzaf.zza.zzk(query.getBlob(query.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (zzihu e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzf("Unable to deserialize proto from offline signals database:");
                    com.google.android.gms.ads.internal.util.client.zzo.zzf(e.getMessage());
                }
            }
            query.close();
            Context context = this.zzb;
            zzbiw.zzaf.zzc zzB = zzbiw.zzaf.zzB();
            zzB.zzB(context.getPackageName());
            zzB.zzH(Build.MODEL);
            zzB.zzo(zzekz.zzc(sQLiteDatabase, 0));
            zzB.zzj(arrayList);
            zzB.zzs(zzekz.zzc(sQLiteDatabase, 1));
            zzB.zzQ(zzekz.zzc(sQLiteDatabase, 3));
            zzB.zzw(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
            zzB.zzM(zzekz.zzd(sQLiteDatabase, 2));
            final zzbiw.zzaf zzbu = zzB.zzbu();
            int size = arrayList.size();
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                zzbiw.zzaf.zza zzaVar = (zzbiw.zzaf.zza) arrayList.get(i2);
                if (zzaVar.zzf() == zzbiw.zzq.ENUM_TRUE && zzaVar.zzb() > j) {
                    j = zzaVar.zzb();
                }
            }
            if (j != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", Long.valueOf(j));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            zzbiq zzbiqVar = this.zza;
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzelc
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar2) {
                    zzaVar2.zzaf(zzbiw.zzaf.this);
                }
            });
            VersionInfoParcel versionInfoParcel = this.zzd;
            zzbiw.zzar.zza zzs = zzbiw.zzar.zzs();
            zzs.zzc(versionInfoParcel.buddyApkVersion);
            zzs.zzg(versionInfoParcel.clientJarVersion);
            zzs.zzk(true == versionInfoParcel.isClientJar ? 0 : 2);
            final zzbiw.zzar zzbu2 = zzs.zzbu();
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzeld
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar2) {
                    zzbiw.zzm.zza zzcd = zzaVar2.zzG().zzcd();
                    zzcd.zzs(zzbiw.zzar.this);
                    zzaVar2.zzI(zzcd);
                }
            });
            zzbiqVar.zzc(10004);
            zzekz.zzb(sQLiteDatabase);
        }
        return null;
    }
}
