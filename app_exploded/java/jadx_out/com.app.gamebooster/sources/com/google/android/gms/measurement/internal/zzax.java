package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzax {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r0 == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[Catch: SQLiteException -> 0x00b9, TryCatch #1 {SQLiteException -> 0x00b9, blocks: (B:14:0x0046, B:17:0x0076, B:19:0x0084, B:21:0x008c, B:23:0x008f, B:24:0x00b8, B:28:0x00be, B:30:0x00c1, B:32:0x00c9, B:34:0x00d0, B:37:0x00d3, B:39:0x00d9, B:44:0x00ea, B:45:0x00ee, B:16:0x006f), top: B:13:0x0046, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be A[Catch: SQLiteException -> 0x00b9, LOOP:1: B:28:0x00be->B:34:0x00d0, LOOP_START, PHI: r1
      0x00be: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:27:0x00bc, B:34:0x00d0] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {SQLiteException -> 0x00b9, blocks: (B:14:0x0046, B:17:0x0076, B:19:0x0084, B:21:0x008c, B:23:0x008f, B:24:0x00b8, B:28:0x00be, B:30:0x00c1, B:32:0x00c9, B:34:0x00d0, B:37:0x00d3, B:39:0x00d9, B:44:0x00ea, B:45:0x00ee, B:16:0x006f), top: B:13:0x0046, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9 A[Catch: SQLiteException -> 0x00b9, TryCatch #1 {SQLiteException -> 0x00b9, blocks: (B:14:0x0046, B:17:0x0076, B:19:0x0084, B:21:0x008c, B:23:0x008f, B:24:0x00b8, B:28:0x00be, B:30:0x00c1, B:32:0x00c9, B:34:0x00d0, B:37:0x00d3, B:39:0x00d9, B:44:0x00ea, B:45:0x00ee, B:16:0x006f), top: B:13:0x0046, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void zza(com.google.android.gms.measurement.internal.zzgu r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) throws android.database.sqlite.SQLiteException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzax.zza(com.google.android.gms.measurement.internal.zzgu, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public static void zzb(zzgu zzguVar, SQLiteDatabase sQLiteDatabase) {
        if (zzguVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        com.google.android.gms.internal.measurement.zzby.zza();
        String path = sQLiteDatabase.getPath();
        int i = com.google.android.gms.internal.measurement.zzcd.zza;
        File file = new File(path);
        if (!file.setReadable(false, false)) {
            zzguVar.zze().zza("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzguVar.zze().zza("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzguVar.zze().zza("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzguVar.zze().zza("Failed to turn on database write permission for owner");
    }
}
