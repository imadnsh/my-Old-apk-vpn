package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.iab.omid.library.vungle.utils.C3264d;

/* renamed from: com.iab.omid.library.vungle.attestation.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3230j implements InterfaceC3231k {

    /* renamed from: d */
    private static volatile C3230j f27797d;

    /* renamed from: a */
    private volatile Boolean f27798a;

    /* renamed from: b */
    private volatile Boolean f27799b;

    /* renamed from: c */
    private final Context f27800c;

    private C3230j(Context context) {
        this.f27800c = context;
        m17196c();
    }

    /* renamed from: a */
    public static C3230j m17193a(Context context) {
        if (f27797d == null) {
            synchronized (C3230j.class) {
                try {
                    if (f27797d == null) {
                        f27797d = new C3230j(context);
                    }
                } finally {
                }
            }
        }
        return f27797d;
    }

    /* renamed from: b */
    public boolean m17195b() {
        boolean hasSystemFeature;
        if (this.f27799b != null) {
            return this.f27799b.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f27799b == null) {
                    if (m17196c()) {
                        try {
                            PackageManager packageManager = this.f27800c.getPackageManager();
                            if (packageManager == null) {
                                C3264d.m17392b("PackageManager is null when checking attestation capability");
                                this.f27799b = Boolean.FALSE;
                            } else {
                                hasSystemFeature = packageManager.hasSystemFeature("com.amazon.privacypass");
                                this.f27799b = Boolean.valueOf(hasSystemFeature);
                            }
                        } catch (SecurityException e) {
                            C3264d.m17391a("Security exception when checking attestation capability", e);
                            this.f27799b = Boolean.FALSE;
                            return false;
                        } catch (Exception e2) {
                            C3264d.m17391a("Unexpected error when checking attestation capability", e2);
                            this.f27799b = Boolean.FALSE;
                            return false;
                        }
                    } else {
                        this.f27799b = Boolean.FALSE;
                    }
                    return false;
                }
                hasSystemFeature = this.f27799b.booleanValue();
                return hasSystemFeature;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public boolean m17196c() {
        boolean z;
        if (this.f27798a != null) {
            return this.f27798a.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f27798a != null) {
                    z = this.f27798a.booleanValue();
                } else {
                    z = this.f27800c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30;
                    this.f27798a = Boolean.valueOf(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.iab.omid.library.vungle.attestation.InterfaceC3231k
    /* renamed from: a */
    public boolean mo17194a() {
        return m17196c();
    }
}
