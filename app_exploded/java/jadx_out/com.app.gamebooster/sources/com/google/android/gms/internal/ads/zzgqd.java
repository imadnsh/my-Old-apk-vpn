package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgqd {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private zzhhb zzb = null;
    private zzhhb zzc = null;

    public final boolean zza(zzben zzbenVar) {
        zzhhb zzhhbVar;
        byte[] zzA = zzbenVar.zza().zzb().zzb().zzA();
        byte[] zzA2 = zzbenVar.zza().zzd().zzA();
        try {
            try {
                if (!this.zza.getAndSet(true)) {
                    try {
                        zziab.zza();
                        this.zzb = (zzhhb) zzhhh.zza(new String(zzggv.zzb("eyJwcmltYXJ5S2V5SWQiOjMzMTUxOTk4MTksImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQVNoRGZwOUM5QjcrMU1nMmJQbHJ5WExPOHVScDd6YWZJMldSYURmR1ZqVmlJaEFJNFZzTmVrcCs0bVY0d2toZlhVb3pQZWs5TjgxcUdIK2plNnhjOFpoQkhQIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMzE1MTk5ODE5LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false)), zzhhf.zza()).zzi(zzhhf.zza(), zzhhb.class);
                        this.zzc = (zzhhb) zzhhh.zza(new String(zzggv.zzb("eyJwcmltYXJ5S2V5SWQiOjMwODI3ODA4ODgsImtleSI6W3sia2V5RGF0YSI6eyJ0eXBlVXJsIjoidHlwZS5nb29nbGVhcGlzLmNvbS9nb29nbGUuY3J5cHRvLnRpbmsuRWNkc2FQdWJsaWNLZXkiLCJ2YWx1ZSI6IkVnWUlBeEFDR0FFYUlRQkEyWW5HaWFpc3pEcGtJcWpjalorUTJ2alFUUldQZjhFcTlkZVlhNFpKa3lJaEFCQWFESTd6QWJkQXVpQmlnOWdHSkJ1VTUzSGg5Z0RCa0t2amswS2tabDhjIiwia2V5TWF0ZXJpYWxUeXBlIjoiQVNZTU1FVFJJQ19QVUJMSUMifSwic3RhdHVzIjoiRU5BQkxFRCIsImtleUlkIjozMDgyNzgwODg4LCJvdXRwdXRQcmVmaXhUeXBlIjoiVElOSyJ9XX0=", false)), zzhhf.zza()).zzi(zzhhf.zza(), zzhhb.class);
                    } catch (Exception e) {
                        throw new GeneralSecurityException("Failed to verify program", e);
                    }
                }
                zzhhbVar = this.zzb;
            } catch (GeneralSecurityException unused) {
                zzhhb zzhhbVar2 = this.zzc;
                if (zzhhbVar2 != null) {
                    zzhhbVar2.zza(zzA, zzA2);
                }
                return false;
            }
            if (zzhhbVar == null) {
                throw new GeneralSecurityException();
            }
            zzhhbVar.zza(zzA, zzA2);
            return true;
        } catch (GeneralSecurityException unused2) {
            return false;
        }
    }
}
