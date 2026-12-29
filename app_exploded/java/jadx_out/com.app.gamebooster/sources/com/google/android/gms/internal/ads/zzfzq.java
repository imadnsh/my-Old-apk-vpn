package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfzq {
    public static boolean zza(String str) {
        if (str != null && str.startsWith("omid-native")) {
            try {
                Uri parse = Uri.parse(str);
                if ("omid-native".equals(parse.getScheme())) {
                    try {
                        String queryParameter = parse.getQueryParameter("method");
                        if (TextUtils.isEmpty(queryParameter)) {
                            parse.toString();
                            zzfwc.zza.getClass();
                            return true;
                        }
                        if (queryParameter.hashCode() != -1407254715 || !queryParameter.equals("attest")) {
                            zzfwc.zza.getClass();
                            return true;
                        }
                        HashMap hashMap = new HashMap();
                        for (String str2 : parse.getQueryParameterNames()) {
                            hashMap.put(str2, parse.getQueryParameter(str2));
                        }
                        try {
                            zzfxd.zza(zzfxw.zza().zzb().getApplicationContext(), (String) hashMap.get("mechanism"), new zzfwz(hashMap));
                            return true;
                        } catch (Exception e) {
                            zzfyu.zza("Error processing attestation request in OmidNativeUrlHandler", e);
                            return true;
                        }
                    } catch (Exception e2) {
                        String uri = parse.toString();
                        StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 44);
                        sb.append("OmidNativeUrlHandler failed to handle url [");
                        sb.append(uri);
                        sb.append(C5126m4.j.f36039e);
                        zzfyu.zza(sb.toString(), e2);
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
