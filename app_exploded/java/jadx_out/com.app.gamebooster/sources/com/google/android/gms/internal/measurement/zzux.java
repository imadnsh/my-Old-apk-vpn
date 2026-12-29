package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.system.Os;
import com.ironsource.C5126m4;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzux {
    public static IOException zza(zzru zzruVar, Uri uri, IOException iOException, String str) {
        try {
            zzsr zzb = zzsr.zzb();
            zzb.zzc();
            File file = (File) zzruVar.zza(uri, zzb);
            return file.exists() ? file.isFile() ? file.canRead() ? file.canWrite() ? zzb(file, iOException, str) : zzb(file, iOException, str) : file.canWrite() ? zzb(file, iOException, str) : zzb(file, iOException, str) : file.canRead() ? file.canWrite() ? zzb(file, iOException, str) : zzb(file, iOException, str) : file.canWrite() ? zzb(file, iOException, str) : zzb(file, iOException, str) : zzb(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    private static IOException zzb(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            return parentFile.isDirectory() ? parentFile.canRead() ? parentFile.canWrite() ? zzc(file, iOException, str) : zzc(file, iOException, str) : parentFile.canWrite() ? zzc(file, iOException, str) : zzc(file, iOException, str) : parentFile.canRead() ? parentFile.canWrite() ? zzc(file, iOException, str) : zzc(file, iOException, str) : parentFile.canWrite() ? zzc(file, iOException, str) : zzc(file, iOException, str);
        }
        return zzc(file, iOException, str);
    }

    private static IOException zzc(File file, IOException iOException, String str) {
        String concat;
        try {
            Locale locale = Locale.US;
            String str2 = " canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + C5126m4.j.f36039e;
            StringBuilder sb = new StringBuilder(str2.length() + 16);
            sb.append("Inoperable file:");
            sb.append(str2);
            concat = sb.toString();
            try {
                String str3 = " mode[" + Os.stat(file.getCanonicalPath()).st_mode + C5126m4.j.f36039e;
                StringBuilder sb2 = new StringBuilder(concat.length() + str3.length());
                sb2.append(concat);
                sb2.append(str3);
                concat = sb2.toString();
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            concat = "Inoperable file:".concat(" failed");
        }
        return new IOException(concat, iOException);
    }
}
