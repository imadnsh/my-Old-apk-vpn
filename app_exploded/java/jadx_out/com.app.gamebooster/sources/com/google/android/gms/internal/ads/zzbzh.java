package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.C2953R;
import com.safedk.android.utils.C5672n;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzbzh extends zzbzk {
    private final Map zza;
    private final Context zzb;

    public zzbzh(zzcly zzclyVar, Map map) {
        super(zzclyVar, "storePicture");
        this.zza = map;
        this.zzb = zzclyVar.zzj();
    }

    public final void zza() {
        Context context = this.zzb;
        if (context == null) {
            zzg("Activity context is not available");
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        if (!new zzbiy(context).zza()) {
            zzg("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.zza.get("iurl");
        if (TextUtils.isEmpty(str)) {
            zzg("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            zzg("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        com.google.android.gms.ads.internal.zzt.zzc();
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            zzg("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources zzg = com.google.android.gms.ads.internal.zzt.zzh().zzg();
        com.google.android.gms.ads.internal.zzt.zzc();
        AlertDialog.Builder zzN = com.google.android.gms.ads.internal.util.zzs.zzN(context);
        zzN.setTitle(zzg != null ? zzg.getString(C2953R.string.f26908s1) : "Save image");
        zzN.setMessage(zzg != null ? zzg.getString(C2953R.string.f26909s2) : "Allow Ad to store image in Picture gallery?");
        zzN.setPositiveButton(zzg != null ? zzg.getString(C2953R.string.f26910s3) : C5672n.f41222c, new zzbzf(this, str, lastPathSegment));
        zzN.setNegativeButton(zzg != null ? zzg.getString(C2953R.string.f26911s4) : "Decline", new zzbzg(this));
        zzN.create().show();
    }

    public final /* synthetic */ Context zzb() {
        return this.zzb;
    }
}
