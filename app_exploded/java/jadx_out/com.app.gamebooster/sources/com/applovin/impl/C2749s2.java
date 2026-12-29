package com.applovin.impl;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.security.SecureRandom;

/* renamed from: com.applovin.impl.s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2749s2 {

    /* renamed from: a */
    private final C2782l f25410a;

    /* renamed from: b */
    private final C2803p f25411b;

    /* renamed from: com.applovin.impl.s2$a */
    public static class a implements ServiceConnection {

        /* renamed from: a */
        private final C2803p f25412a;

        /* renamed from: b */
        private final C2852x4 f25413b;

        public a(C2803p c2803p, C2852x4 c2852x4) {
            this.f25412a = c2803p;
            this.f25413b = c2852x4;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C2803p.m15039a()) {
                this.f25412a.m15050a("LicenseVerificationManager", "License service connected: " + componentName);
            }
            int nextInt = new SecureRandom().nextInt();
            b bVar = new b(this.f25412a, this.f25413b, nextInt, new RunnableC2495D(this, 1));
            Parcel obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                obtain.writeLong(nextInt);
                obtain.writeString(C2782l.m14609p().getPackageName());
                obtain.writeStrongBinder(bVar);
                if (iBinder.transact(1, obtain, null, 1)) {
                } else {
                    throw new RemoteException("transact() returned false");
                }
            } catch (Exception e) {
                if (C2803p.m15039a()) {
                    this.f25412a.m15051a("LicenseVerificationManager", "Failed to check license", e);
                }
                m14060a();
                this.f25413b.m15671a((Object) e);
            } finally {
                obtain.recycle();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            IllegalStateException illegalStateException = new IllegalStateException("License service disconnected");
            if (C2803p.m15039a()) {
                this.f25412a.m15057k("LicenseVerificationManager", illegalStateException.getMessage());
            }
            this.f25413b.m15671a((Object) illegalStateException);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14060a() {
            try {
                C2782l.m14609p().unbindService(this);
            } catch (Exception e) {
                if (C2803p.m15039a()) {
                    this.f25412a.m15055d("LicenseVerificationManager", "Failed to unbind license service", e);
                }
            }
        }
    }

    /* renamed from: com.applovin.impl.s2$b */
    public static final class b extends Binder {

        /* renamed from: a */
        private final C2803p f25414a;

        /* renamed from: b */
        private final C2852x4 f25415b;

        /* renamed from: c */
        private final int f25416c;

        /* renamed from: d */
        private final Runnable f25417d;

        public b(C2803p c2803p, C2852x4 c2852x4, int i, Runnable runnable) {
            this.f25414a = c2803p;
            this.f25415b = c2852x4;
            this.f25416c = i;
            this.f25417d = runnable;
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return "com.android.vending.licensing.ILicenseResultListener";
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            try {
                parcel.enforceInterface("com.android.vending.licensing.ILicenseResultListener");
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                if (C2803p.m15039a()) {
                    this.f25414a.m15050a("LicenseVerificationManager", "Verified with code " + readInt);
                }
                this.f25415b.m15676b(C2812t2.m15095a().m15105b(readString).m15102a(readString2).m15104b(readInt).m15101a(this.f25416c).m15103a());
                if (parcel2 != null) {
                    parcel2.writeNoException();
                }
                this.f25417d.run();
                return true;
            } catch (Throwable th) {
                try {
                    if (C2803p.m15039a()) {
                        this.f25414a.m15051a("LicenseVerificationManager", "Exception handling verifyLicense callback", th);
                    }
                    this.f25415b.m15671a((Object) new Exception(th));
                    this.f25417d.run();
                    return false;
                } catch (Throwable th2) {
                    this.f25417d.run();
                    throw th2;
                }
            }
        }
    }

    public C2749s2(C2782l c2782l) {
        this.f25410a = c2782l;
        this.f25411b = c2782l.m14635Q();
    }

    /* renamed from: a */
    public C2852x4 m14059a(long j) {
        C2852x4 c2852x4 = new C2852x4("verify_license");
        if (j > 0) {
            C2706o6.m13614a(j, c2852x4, new Exception("License Verification Timed Out"), "verify_license_timeout", this.f25410a);
        }
        try {
            if (!C2782l.m14609p().bindService(new Intent("com.android.vending.licensing.ILicensingService").setPackage("com.android.vending"), new a(this.f25411b, c2852x4), 1)) {
                Exception exc = new Exception("Failed to bind to license service");
                if (C2803p.m15039a()) {
                    this.f25411b.m15057k("LicenseVerificationManager", exc.getMessage());
                }
                c2852x4.m15671a((Object) exc);
            }
            return c2852x4;
        } catch (Exception e) {
            if (C2803p.m15039a()) {
                this.f25411b.m15051a("LicenseVerificationManager", "Failed to verify license", e);
            }
            c2852x4.m15671a((Object) e);
            return c2852x4;
        }
    }
}
