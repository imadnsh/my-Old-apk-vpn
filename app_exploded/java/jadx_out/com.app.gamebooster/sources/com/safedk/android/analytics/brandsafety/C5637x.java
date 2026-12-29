package com.safedk.android.analytics.brandsafety;

import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.InterfaceC5522b;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.safedk.android.analytics.brandsafety.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5637x {

    /* renamed from: a */
    private static final String f40562a = "VideoFrameManager";

    /* renamed from: b */
    private static C5637x f40563b = null;

    /* renamed from: d */
    private static final String f40564d = "video/";

    /* renamed from: e */
    private static final int f40565e = 2000000;

    /* renamed from: f */
    private static final String f40566f = "ve";

    /* renamed from: g */
    private static final String f40567g = "vurl";

    /* renamed from: h */
    private static final String f40568h = "sam";

    /* renamed from: i */
    private static final String f40569i = "ft";

    /* renamed from: j */
    private static final String f40570j = "tt";

    /* renamed from: k */
    private static final String f40571k = "w";

    /* renamed from: l */
    private static final String f40572l = "h";

    /* renamed from: m */
    private static final String f40573m = "cq";

    /* renamed from: n */
    private static final String f40574n = "siok";

    /* renamed from: o */
    private static final String f40575o = "rp";

    /* renamed from: p */
    private static final String f40576p = "sz";

    /* renamed from: q */
    private static final String f40577q = "iurl";

    /* renamed from: r */
    private static final String f40578r = "key_prefix";

    /* renamed from: s */
    private static final String f40579s = "key";

    /* renamed from: t */
    private static final String f40580t = "gcs_params";

    /* renamed from: u */
    private static final String f40581u = "headers";

    /* renamed from: v */
    private static final String f40582v = "upload_url";

    /* renamed from: c */
    private final ScheduledExecutorService f40583c = Executors.newScheduledThreadPool(1);

    private C5637x() {
        m26579b();
    }

    /* renamed from: a */
    public static C5637x m26572a() {
        if (f40563b == null) {
            f40563b = new C5637x();
        }
        return f40563b;
    }

    /* renamed from: b */
    private void m26579b() {
        AppLovinBridge.registerListener(AppLovinBridge.f38618b, new InterfaceC5522b() { // from class: com.safedk.android.analytics.brandsafety.x.1
            @Override // com.safedk.android.analytics.InterfaceC5522b
            /* renamed from: a */
            public void mo25234a(String str, final Bundle bundle) {
                Logger.m26788d(C5637x.f40562a, "response received");
                C5637x.this.f40583c.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.x.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (bundle.containsKey(C5637x.f40566f)) {
                            new File(SafeDK.getInstance().m25125ah()).mkdirs();
                            C5637x.m26580b(bundle, false, "");
                            C5637x.m26581b(new File(SafeDK.getInstance().m25123af()));
                        }
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public void m26585a(final String str, final String str2) {
        this.f40583c.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.x.2
            @Override // java.lang.Runnable
            public void run() {
                new File(SafeDK.getInstance().m25125ah()).mkdirs();
                Bundle m26578b = C5637x.m26578b(str);
                Logger.m26788d(C5637x.f40562a, "shake menu simulation - start date= ", new Date(System.currentTimeMillis()));
                C5637x.m26580b(m26578b, true, str2);
                Logger.m26788d(C5637x.f40562a, "shake menu simulation - end date= ", new Date(System.currentTimeMillis()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Bundle m26578b(String str) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle.putBundle(f40566f, bundle2);
        bundle2.putString(f40567g, str);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(m26569a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, -1.0d, 667, 667, 0.8d, false));
        bundle2.putParcelableArrayList(f40568h, arrayList);
        return bundle;
    }

    /* renamed from: a */
    private static Bundle m26569a(double d, double d2, int i, int i2, double d3, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putDouble(f40569i, d);
        bundle.putDouble(f40570j, d2);
        bundle.putInt(f40571k, i);
        bundle.putInt(f40572l, i2);
        bundle.putDouble(f40573m, d3);
        bundle.putBoolean(f40574n, z);
        bundle.putBundle(f40575o, new Bundle());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0203, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.analytics.brandsafety.C5637x.f40562a, "handle stats reported response - stop if okay set to true. stopping process, discard next frames.");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m26580b(android.os.Bundle r28, boolean r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.C5637x.m26580b(android.os.Bundle, boolean, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26581b(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                m26581b(file2);
            }
        }
        file.delete();
    }

    /* renamed from: a */
    private static String m26573a(long j, String str) {
        return SafeDK.getInstance().m25125ah() + "videoFrameImage_" + str + "_" + j + BrandSafetyUtils.f38767a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m26577a(java.lang.String r9, android.os.Bundle r10, android.os.Bundle r11) {
        /*
            java.lang.String r0 = "VideoFrameManager"
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "report video frame upload event - frame file path= "
            r4 = 0
            r2[r4] = r3
            r3 = 1
            r2[r3] = r9
            com.safedk.android.utils.Logger.m26788d(r0, r2)
            java.lang.String r0 = "key_prefix"
            java.lang.String r0 = r10.getString(r0)
            java.lang.String r2 = "key"
            java.lang.String r2 = r10.getString(r2)
            java.lang.String r5 = "gcs_params"
            android.os.Bundle r10 = r10.getBundle(r5)
            r5 = 0
            if (r10 == 0) goto L2c
            java.lang.String r6 = "headers"
            android.os.Bundle r6 = r10.getBundle(r6)
            goto L2d
        L2c:
            r6 = r5
        L2d:
            if (r10 == 0) goto L36
            java.lang.String r7 = "upload_url"
            java.lang.String r10 = r10.getString(r7)
            goto L37
        L36:
            r10 = r5
        L37:
            java.lang.String r7 = "iurl"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r11.putString(r7, r8)
            com.safedk.android.analytics.brandsafety.FileUploadManager$b r7 = new com.safedk.android.analytics.brandsafety.FileUploadManager$b
            r7.<init>(r0, r2, r6, r10)
            com.safedk.android.a.c r10 = new com.safedk.android.a.c     // Catch: java.io.IOException -> L72
            com.safedk.android.SafeDK r0 = com.safedk.android.SafeDK.getInstance()     // Catch: java.io.IOException -> L72
            int r0 = r0.m25100L()     // Catch: java.io.IOException -> L72
            r10.<init>(r9, r5, r0, r7)     // Catch: java.io.IOException -> L72
            com.safedk.android.a.g$a r9 = r10.mo25153a()     // Catch: java.io.IOException -> L72
            java.lang.String r10 = "VideoFrameManager"
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch: java.io.IOException -> L70
            java.lang.String r2 = "report video frame upload event - image upload response= "
            r0[r4] = r2     // Catch: java.io.IOException -> L70
            r0[r3] = r9     // Catch: java.io.IOException -> L70
            com.safedk.android.utils.Logger.m26788d(r10, r0)     // Catch: java.io.IOException -> L70
            goto L81
        L70:
            r10 = move-exception
            goto L74
        L72:
            r10 = move-exception
            r9 = r5
        L74:
            java.lang.String r0 = "VideoFrameManager"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "report video frame upload event - exception= "
            r1[r4] = r2
            r1[r3] = r10
            com.safedk.android.utils.Logger.m26788d(r0, r1)
        L81:
            if (r9 == 0) goto L8a
            com.safedk.android.analytics.brandsafety.g r9 = com.safedk.android.analytics.brandsafety.C5620g.m26478a()
            com.safedk.android.analytics.AppLovinBridge.reportVideoFrameUploadEvent(r11, r9)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.C5637x.m26577a(java.lang.String, android.os.Bundle, android.os.Bundle):void");
    }

    /* renamed from: a */
    private static Bundle m26571a(String str, String str2, Bundle bundle, double d, int i, int i2) {
        Bundle bundle2 = new Bundle();
        try {
            bundle2.putLong(f40576p, BrandSafetyUtils.m25404c(str));
            bundle2.putString(f40567g, str2);
            bundle2.putBundle(f40575o, bundle);
            bundle2.putDouble(f40569i, d);
            bundle2.putInt(f40571k, i);
            bundle2.putInt(f40572l, i2);
            return bundle2;
        } catch (Exception e) {
            Logger.m26788d(f40562a, "generate report bundle - exception= ", e);
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m26567a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null || i <= 0 || i2 <= 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= i && height <= i2) {
            return bitmap;
        }
        float f = width;
        float f2 = height;
        float min = Math.min(i / f, i2 / f2);
        return Bitmap.createScaledBitmap(bitmap, Math.round(f * min), Math.round(f2 * min), true);
    }

    /* renamed from: a */
    private static int m26563a(MediaExtractor mediaExtractor) {
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && string.startsWith(f40564d)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static long m26566a(MediaExtractor mediaExtractor, long j) {
        long j2;
        long j3;
        int i = 0;
        long j4 = -1;
        do {
            long sampleTime = mediaExtractor.getSampleTime();
            if (sampleTime < 0) {
                break;
            }
            if (m26582b(mediaExtractor)) {
                if (sampleTime <= j) {
                    j4 = sampleTime;
                } else {
                    j3 = j4;
                    j2 = sampleTime;
                    break;
                }
            }
            mediaExtractor.advance();
            i++;
        } while (i <= f40565e);
        j2 = -1;
        j3 = j4;
        return m26565a(j, j3, j2);
    }

    /* renamed from: b */
    private static boolean m26582b(MediaExtractor mediaExtractor) {
        int sampleFlags = mediaExtractor.getSampleFlags() & 1;
        return (sampleFlags == 0 && sampleFlags == 0) ? false : true;
    }

    /* renamed from: a */
    private static long m26565a(long j, long j2, long j3) {
        if (j2 >= 0 || j3 >= 0) {
            return j2 < 0 ? j3 : (j3 >= 0 && Math.abs(j - j2) > Math.abs(j3 - j)) ? j3 : j2;
        }
        return -1L;
    }

    /* renamed from: c */
    private static MediaMetadataRetriever m26583c(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            return mediaMetadataRetriever;
        } catch (Exception e) {
            Logger.m26788d(f40562a, "get media metadata retriever - exception= ", e);
            return null;
        }
    }

    /* renamed from: a */
    private static Bitmap m26568a(MediaMetadataRetriever mediaMetadataRetriever, long j) {
        try {
            return mediaMetadataRetriever.getFrameAtTime(j, 2);
        } catch (Exception e) {
            Logger.m26788d(f40562a, "get closest key frame bitmap - exception= ", e);
            return null;
        }
    }

    /* renamed from: a */
    private static long m26564a(double d) {
        return (long) (d * 1000000.0d);
    }

    /* renamed from: c */
    private static void m26584c(MediaExtractor mediaExtractor) {
        if (mediaExtractor == null) {
            return;
        }
        try {
            mediaExtractor.release();
        } catch (Exception e) {
        }
    }
}
