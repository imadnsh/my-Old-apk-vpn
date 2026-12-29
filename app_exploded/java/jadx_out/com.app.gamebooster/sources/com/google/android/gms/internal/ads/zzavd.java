package com.google.android.gms.internal.ads;

import com.ironsource.C3597R5;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.apache.commons.net.ftp.FTP;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class zzavd extends zzaua {
    private final Object zza;
    private final zzauf zzb;

    public zzavd(int i, String str, zzauf zzaufVar, zzaue zzaueVar) {
        super(i, str, zzaueVar);
        this.zza = new Object();
        this.zzb = zzaufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    public final zzaug zzr(zzatw zzatwVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzatwVar.zzb;
            Map map = zzatwVar.zzc;
            String str3 = FTP.DEFAULT_CONTROL_ENCODING;
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] split = str2.split(";", 0);
                int i = 1;
                while (true) {
                    if (i >= split.length) {
                        break;
                    }
                    String[] split2 = split[i].trim().split("=", 0);
                    if (split2.length == 2 && split2[0].equals(C3597R5.f29670N)) {
                        str3 = split2[1];
                        break;
                    }
                    i++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzatwVar.zzb);
        }
        return zzaug.zza(str, zzaux.zza(zzatwVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaua
    /* renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzs(String str) {
        zzauf zzaufVar;
        synchronized (this.zza) {
            zzaufVar = this.zzb;
        }
        zzaufVar.zza(str);
    }
}
