package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbbo {
    private static final String[] zzc = {"/aclk", "/pcs/click", "/dbm/clk"};
    private final String zza = "ad.doubleclick.net";
    private final String[] zzb = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private final zzbbj zzd;

    @Deprecated
    public zzbbo(zzbbj zzbbjVar) {
        this.zzd = zzbbjVar;
    }

    private final Uri zzf(Uri uri, String str) throws zzbbp {
        try {
            if (uri == null) {
                throw null;
            }
            int i = 0;
            try {
                if (uri.getHost().equals(this.zza)) {
                    if (uri.getPath().contains(";")) {
                        if (uri.toString().contains("dc_ms=")) {
                            throw new zzbbp("Parameter already exists: dc_ms");
                        }
                        String uri2 = uri.toString();
                        int indexOf = uri2.indexOf(35);
                        String substring = indexOf == -1 ? uri2 : uri2.substring(0, indexOf);
                        String substring2 = indexOf == -1 ? "" : uri2.substring(indexOf);
                        String[] split = substring.split(";", -1);
                        int i2 = 1;
                        if (split.length <= 1) {
                            StringBuilder sb = new StringBuilder(substring.length() + 7 + String.valueOf(str).length() + 1 + String.valueOf(substring2).length());
                            sb.append(substring);
                            sb.append(";dc_ms=");
                            sb.append(str);
                            sb.append(";");
                            sb.append(substring2);
                            return Uri.parse(sb.toString());
                        }
                        int i3 = 1;
                        while (true) {
                            if (i3 >= split.length) {
                                i3 = -1;
                                break;
                            }
                            if (split[i3].startsWith("adurl=") || split[i3].equals("adurl")) {
                                break;
                            }
                            i3++;
                        }
                        StringBuilder sb2 = new StringBuilder(split[0]);
                        if (i3 != -1) {
                            while (i2 < split.length) {
                                sb2.append(";");
                                if (i2 == i3) {
                                    sb2.append("dc_ms");
                                    sb2.append("=");
                                    sb2.append(str);
                                    sb2.append(";");
                                }
                                sb2.append(split[i2]);
                                i2++;
                            }
                        } else {
                            while (i2 < split.length) {
                                sb2.append(";");
                                sb2.append(split[i2]);
                                i2++;
                            }
                            sb2.append(";");
                            sb2.append("dc_ms");
                            sb2.append("=");
                            sb2.append(str);
                            sb2.append(";");
                        }
                        sb2.append(substring2);
                        return Uri.parse(sb2.toString());
                    }
                }
            } catch (NullPointerException unused) {
            }
            if (uri.getQueryParameter("ms") != null) {
                throw new zzbbp("Query parameter already exists: ms");
            }
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null && !encodedQuery.isEmpty()) {
                String[] split2 = encodedQuery.split(C5126m4.j.f36035c, -1);
                int i4 = 0;
                while (true) {
                    if (i4 >= split2.length) {
                        i4 = -1;
                        break;
                    }
                    if (split2[i4].startsWith("adurl=") || split2[i4].equals("adurl")) {
                        break;
                    }
                    i4++;
                }
                if (i4 == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", str).build();
                }
                StringBuilder sb3 = new StringBuilder();
                while (true) {
                    int length = split2.length;
                    if (i >= length) {
                        return uri.buildUpon().encodedQuery(sb3.toString()).build();
                    }
                    if (i == i4) {
                        sb3.append("ms");
                        sb3.append("=");
                        sb3.append(str);
                        sb3.append(C5126m4.j.f36035c);
                    }
                    sb3.append(split2[i]);
                    if (i < length - 1) {
                        sb3.append(C5126m4.j.f36035c);
                    }
                    i++;
                }
            }
            return uri.buildUpon().appendQueryParameter("ms", str).build();
        } catch (UnsupportedOperationException unused2) {
            throw new zzbbp("Provided Uri is not in a valid state");
        }
    }

    public final boolean zza(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.zzb;
            for (int i = 0; i < 3; i++) {
                if (host.endsWith(strArr[i])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    @Deprecated
    public final zzbbj zzb() {
        return this.zzd;
    }

    @Deprecated
    public final void zzc(MotionEvent motionEvent) {
        this.zzd.zzd(motionEvent);
    }

    @Deprecated
    public final Uri zzd(Uri uri, Context context, View view, Activity activity) throws zzbbp {
        try {
            return zzf(uri, this.zzd.zzf(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new zzbbp("Provided Uri is not in a valid state");
        }
    }

    public final boolean zze(Uri uri) {
        if (zza(uri)) {
            String[] strArr = zzc;
            for (int i = 0; i < 3; i++) {
                if (uri.getPath().endsWith(strArr[i])) {
                    return true;
                }
            }
        }
        return false;
    }
}
