package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgav {
    private static final Pattern zza = Pattern.compile(".*\\.so$", 2);

    public static boolean zza(zzbet zzbetVar) {
        int ordinal = zzbetVar.ordinal();
        return ordinal == 1 || ordinal == 2 || ordinal == 3 || ordinal == 4 || ordinal == 5;
    }

    public static final zzbet zzb(Context context, zzfzx zzfzxVar) {
        zzbet zzbetVar;
        FileInputStream m31037g;
        byte[] bArr;
        zzbet zzbetVar2;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] listFiles = file.listFiles(new zzhce(zza));
            if (listFiles == null || listFiles.length == 0) {
                if (zzfzxVar != null) {
                    zzfzxVar.zze(5017, "No .so");
                } else {
                    zzfzxVar = null;
                }
                zzbetVar = zzbet.UNKNOWN;
            } else {
                try {
                    File file2 = listFiles[0];
                    m31037g = AbstractC7152a.m31037g(new FileInputStream(file2), file2);
                    try {
                        bArr = new byte[20];
                    } finally {
                    }
                } catch (IOException e) {
                    zzc(null, e.toString(), context, zzfzxVar);
                }
                if (m31037g.read(bArr) == 20) {
                    byte[] bArr2 = {0, 0};
                    if (bArr[5] == 2) {
                        zzc(bArr, null, context, zzfzxVar);
                        zzbetVar2 = zzbet.UNSUPPORTED;
                    } else {
                        bArr2[0] = bArr[19];
                        bArr2[1] = bArr[18];
                        short s = ByteBuffer.wrap(bArr2).getShort();
                        if (s == 3) {
                            zzbetVar2 = zzbet.X86;
                        } else if (s == 40) {
                            zzbetVar2 = zzbet.ARM7;
                        } else if (s == 62) {
                            zzbetVar2 = zzbet.X86_64;
                        } else if (s == 183) {
                            zzbetVar2 = zzbet.ARM64;
                        } else if (s != 243) {
                            zzc(bArr, null, context, zzfzxVar);
                            zzbetVar2 = zzbet.UNSUPPORTED;
                        } else {
                            zzbetVar2 = zzbet.RISCV64;
                        }
                    }
                    m31037g.close();
                    zzbetVar = zzbetVar2;
                } else {
                    m31037g.close();
                    zzbetVar = zzbet.UNSUPPORTED;
                }
            }
        } else {
            if (zzfzxVar != null) {
                zzfzxVar.zze(5017, "No lib/");
            } else {
                zzfzxVar = null;
            }
            zzbetVar = zzbet.UNKNOWN;
        }
        if (zzbetVar == zzbet.UNKNOWN) {
            String zzd = zzd(context, zzfzxVar);
            if (TextUtils.isEmpty(zzd)) {
                zzc(null, "Empty dev arch", context, zzfzxVar);
                zzbetVar = zzbet.UNSUPPORTED;
            } else if (zzd.equalsIgnoreCase("i686") || zzd.equalsIgnoreCase("x86")) {
                zzbetVar = zzbet.X86;
            } else if (zzd.equalsIgnoreCase("x86_64")) {
                zzbetVar = zzbet.X86_64;
            } else if (zzd.equalsIgnoreCase("arm64-v8a")) {
                zzbetVar = zzbet.ARM64;
            } else if (zzd.equalsIgnoreCase("armeabi-v7a") || zzd.equalsIgnoreCase("armv71")) {
                zzbetVar = zzbet.ARM7;
            } else if (zzd.equalsIgnoreCase("riscv64")) {
                zzbetVar = zzbet.RISCV64;
            } else {
                zzc(null, zzd, context, zzfzxVar);
                zzbetVar = zzbet.UNSUPPORTED;
            }
        }
        if (zzfzxVar != null) {
            zzfzxVar.zze(5018, zzbetVar.name());
        }
        return zzbetVar;
    }

    private static final void zzc(byte[] bArr, String str, Context context, zzfzx zzfzxVar) {
        if (zzfzxVar == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(zzgwp.OS_ARCH.zza());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            AbstractC0804Lz.m4606w("dbg:", str, sb, ";");
        }
        zzfzxVar.zze(4007, sb.toString());
    }

    private static final String zzd(Context context, zzfzx zzfzxVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String zza2 = zzgwp.OS_ARCH.zza();
        if (!TextUtils.isEmpty(zza2) && hashSet.contains(zza2)) {
            return zza2;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e) {
            if (zzfzxVar != null) {
                zzfzxVar.zzc(2024, 0L, e);
            }
        } catch (NoSuchFieldException e2) {
            if (zzfzxVar != null) {
                zzfzxVar.zzc(2024, 0L, e2);
            }
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }
}
