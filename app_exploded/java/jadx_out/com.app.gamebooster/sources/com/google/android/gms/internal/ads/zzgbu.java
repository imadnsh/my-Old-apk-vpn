package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbu {
    final zzgbx zza;
    final boolean zzb;

    private zzgbu(zzgbx zzgbxVar) {
        this.zza = zzgbxVar;
        this.zzb = zzgbxVar != null;
    }

    public static zzgbu zzb(Context context, String str, String str2) {
        zzgbx zzgbvVar;
        try {
            try {
                try {
                    IBinder instantiate = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (instantiate == null) {
                        zzgbvVar = null;
                    } else {
                        IInterface queryLocalInterface = instantiate.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzgbvVar = queryLocalInterface instanceof zzgbx ? (zzgbx) queryLocalInterface : new zzgbv(instantiate);
                    }
                    zzgbvVar.zzj(ObjectWrapper.wrap(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzgbu(zzgbvVar);
                } catch (Exception e) {
                    throw new zzgax(e);
                }
            } catch (RemoteException | zzgax | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new zzgbu(new zzgby());
            }
        } catch (Exception e2) {
            throw new zzgax(e2);
        }
    }

    public static zzgbu zzc() {
        zzgby zzgbyVar = new zzgby();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzgbu(zzgbyVar);
    }

    public final zzgbt zza(byte[] bArr) {
        return new zzgbt(this, bArr, null);
    }
}
