package com.unity3d.ads.core.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\n\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\u0006"}, m32050d2 = {"getExternalStorageDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "primaryStorageVolumeDir", "legacyExternalStorageDir", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GetExternalStorageDirKt {
    public static final File getExternalStorageDir(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return Build.VERSION.SDK_INT >= 30 ? primaryStorageVolumeDir(context) : legacyExternalStorageDir();
    }

    public static final File legacyExternalStorageDir() {
        String externalStorageState = Environment.getExternalStorageState();
        if (AbstractC10379bz0.m10859k(externalStorageState, "mounted") || AbstractC10379bz0.m10859k(externalStorageState, "mounted_ro")) {
            return Environment.getExternalStorageDirectory();
        }
        return null;
    }

    public static final File primaryStorageVolumeDir(Context context) {
        StorageVolume primaryStorageVolume;
        File directory;
        AbstractC10379bz0.m10865q(context, "context");
        StorageManager storageManager = (StorageManager) context.getSystemService(StorageManager.class);
        if (storageManager == null || (primaryStorageVolume = storageManager.getPrimaryStorageVolume()) == null) {
            return null;
        }
        directory = primaryStorageVolume.getDirectory();
        return directory;
    }
}
