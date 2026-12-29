package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.common.zzp;
import com.google.android.gms.internal.common.zzw;
import com.ironsource.C3597R5;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.net.ftp.FTP;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class HttpUtils {
    private static final Pattern zza = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    private static final Pattern zzb = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    private static final Pattern zzc = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    private HttpUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap] */
    @KeepForSdk
    public static Map<String, String> parse(URI uri, String str) {
        ?? r0 = Collections.EMPTY_MAP;
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null && rawQuery.length() > 0) {
            r0 = new HashMap();
            zzw zza2 = zzw.zza(zzp.zzb(C3597R5.f29677U));
            Iterator it = zzw.zza(zzp.zzb('&')).zzb().zzc(rawQuery).iterator();
            while (it.hasNext()) {
                List zzd = zza2.zzd((String) it.next());
                if (zzd.isEmpty() || zzd.size() > 2) {
                    throw new IllegalArgumentException("bad parameter");
                }
                r0.put(zza((String) zzd.get(0), str), zzd.size() == 2 ? zza((String) zzd.get(1), str) : null);
            }
        }
        return r0;
    }

    private static String zza(String str, String str2) {
        if (str2 == null) {
            str2 = FTP.DEFAULT_CONTROL_ENCODING;
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
