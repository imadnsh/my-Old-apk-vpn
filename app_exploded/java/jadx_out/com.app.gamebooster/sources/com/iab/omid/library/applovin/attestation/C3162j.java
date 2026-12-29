package com.iab.omid.library.applovin.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.iab.omid.library.applovin.utils.C3194d;

/* renamed from: com.iab.omid.library.applovin.attestation.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3162j implements InterfaceC3163k {

    /* renamed from: d */
    private static volatile C3162j f27629d;

    /* renamed from: a */
    private volatile Boolean f27630a;

    /* renamed from: b */
    private volatile Boolean f27631b;

    /* renamed from: c */
    private final Context f27632c;

    private C3162j(Context context) {
        this.f27632c = context;
        m16884c();
    }

    /* renamed from: a */
    public static C3162j m16881a(Context context) {
        if (f27629d == null) {
            synchronized (C3162j.class) {
                try {
                    if (f27629d == null) {
                        f27629d = new C3162j(context);
                    }
                } finally {
                }
            }
        }
        return f27629d;
    }

    /* renamed from: b */
    public boolean m16883b() {
        boolean hasSystemFeature;
        if (this.f27631b != null) {
            return this.f27631b.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f27631b == null) {
                    if (m16884c()) {
                        try {
                            PackageManager packageManager = this.f27632c.getPackageManager();
                            if (packageManager == null) {
                                C3194d.m17067b("PackageManager is null when checking attestation capability");
                                this.f27631b = Boolean.FALSE;
                            } else {
                                hasSystemFeature = packageManager.hasSystemFeature("com.amazon.privacypass");
                                this.f27631b = Boolean.valueOf(hasSystemFeature);
                            }
                        } catch (SecurityException e) {
                            C3194d.m17066a("Security exception when checking attestation capability", e);
                            this.f27631b = Boolean.FALSE;
                            return false;
                        } catch (Exception e2) {
                            C3194d.m17066a("Unexpected error when checking attestation capability", e2);
                            this.f27631b = Boolean.FALSE;
                            return false;
                        }
                    } else {
                        this.f27631b = Boolean.FALSE;
                    }
                    return false;
                }
                hasSystemFeature = this.f27631b.booleanValue();
                return hasSystemFeature;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public boolean m16884c() {
        boolean z;
        if (this.f27630a != null) {
            return this.f27630a.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f27630a != null) {
                    z = this.f27630a.booleanValue();
                } else {
                    z = this.f27632c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30;
                    this.f27630a = Boolean.valueOf(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.iab.omid.library.applovin.attestation.InterfaceC3163k
    /* renamed from: a */
    public boolean mo16882a() {
        return m16884c();
    }
}
