package com.safedk.android.analytics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.adapty.internal.utils.HashingHelper;
import com.safedk.android.analytics.reporters.C5642a;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.safedk.android.analytics.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5521a extends Thread {

    /* renamed from: a */
    private static final String f38685a = "ANRDetector";

    /* renamed from: b */
    private static final int f38686b = 5000;

    /* renamed from: c */
    private static final Set<String> f38687c = new HashSet(Arrays.asList("com.android.internal.os.RuntimeInit$UncaughtHandler.uncaughtException", "com.android.internal.os.RuntimeInit$KillApplicationHandler.uncaughtException"));

    /* renamed from: d */
    private volatile int f38688d;

    /* renamed from: e */
    private Context f38689e;

    /* renamed from: f */
    private int f38690f;

    /* renamed from: g */
    private Handler f38691g;

    /* renamed from: h */
    private C5642a f38692h;

    /* renamed from: i */
    private String f38693i;

    /* renamed from: j */
    private boolean f38694j;

    /* renamed from: k */
    private final Runnable f38695k;

    public C5521a(Context context) {
        this(context, 5000, false);
    }

    public C5521a(Context context, boolean z) {
        this(context, 5000, z);
    }

    public C5521a(Context context, int i, boolean z) {
        this.f38688d = 0;
        this.f38695k = new Runnable() { // from class: com.safedk.android.analytics.a.1
            @Override // java.lang.Runnable
            public void run() {
                C5521a.this.f38688d = (C5521a.this.f38688d + 1) % Integer.MAX_VALUE;
            }
        };
        this.f38689e = context;
        this.f38690f = i;
        this.f38694j = z;
        this.f38691g = new Handler(Looper.getMainLooper());
        this.f38692h = new C5642a(context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
    }

    /* renamed from: a */
    private StackTraceElement[] m25233a() {
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    /* renamed from: a */
    private static String m25232a(StackTraceElement[] stackTraceElementArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.MD5);
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                messageDigest.update(stackTraceElement.toString().getBytes());
            }
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }
}
