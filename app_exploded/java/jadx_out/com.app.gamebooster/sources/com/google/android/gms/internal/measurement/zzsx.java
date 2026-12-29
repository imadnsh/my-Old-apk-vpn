package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface zzsx {
    String zzc();

    default InputStream zzd(Uri uri) throws IOException {
        throw new zzsk("openForRead not supported by ".concat(String.valueOf(zzc())));
    }

    default boolean zze(Uri uri) throws IOException {
        throw new zzsk("exists not supported by ".concat(String.valueOf(zzc())));
    }

    default File zzg(Uri uri) throws IOException {
        String zzc = zzc();
        String valueOf = String.valueOf(uri);
        throw new zzsk(AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(zzc).length() + 28 + valueOf.length()), "Cannot convert uri to file ", zzc, " ", valueOf));
    }

    default OutputStream zzj(Uri uri) throws IOException {
        throw new zzsk("openForWrite not supported by ".concat(String.valueOf(zzc())));
    }

    default void zzk(Uri uri) throws IOException {
        throw new zzsk("deleteFile not supported by ".concat(String.valueOf(zzc())));
    }

    default void zzl(Uri uri, Uri uri2) throws IOException {
        throw new zzsk("rename not supported by ".concat(String.valueOf(zzc())));
    }
}
