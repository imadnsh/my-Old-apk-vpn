package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺰ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4820 extends AbstractC4768 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: ﻏ */
    public WeakReference f34282;

    /* renamed from: ﻐ */
    public WeakReference f34283;

    /* renamed from: ﻛ */
    public final WeakHashMap f34284 = new WeakHashMap();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            synchronized (AbstractC4768.class) {
                try {
                    if (this.f34283 == null) {
                        this.f34283 = new WeakReference(activity);
                        AbstractC3865n.m20536(new C4836(activity));
                        AbstractC4768.class.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = m21017().iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityCreated(activity, bundle);
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("UyxWkvCSUhlyJVqJ8pJ7PH0zTZX/m2wjcTJPmfKb\n", "FEA58JH+HnA=\n"), StringFog.decrypt("dRUvpRUedHAQCDOLBEp0aFkTJIkVW3xqVQM=\n", "MGddymc+HR4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f34179);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityDestroyed(activity);
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("mtLelZPr3i2729KOkev3CLTNxZKc4uAXuMzHnpHi\n", "3b6x9/KHkkQ=\n"), StringFog.decrypt("4Fiu1EwXqHOFRbL6XUOoa8xepf9bRLVvylO53w==\n", "pSrcuz43wR0=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f34179);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityPaused(activity);
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("BvZ7Q/3qaQ0n/3dY/+pAKCjpYETy41c3JOhiSP/j\n", "QZoUIZyGJWQ=\n"), StringFog.decrypt("zz3vgZsM/FCqIPOvilj8SOM75L6IWeZb7g==\n", "ik+d7ukslT4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ArrayList arrayList;
        try {
            this.f34283 = new WeakReference(activity);
            AbstractC3865n.m20536(new C4836(activity));
            synchronized (this) {
                arrayList = new ArrayList(this.f34179);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityResumed(activity);
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("AuHXm5TDfD4j6NuAlsNVGyz+zJybykIEIP/OkJbK\n", "RY24+fWvMFc=\n"), StringFog.decrypt("DcWnchiFS+Bo2LtcCdFL+CHDrE8P1lfjLdM=\n", "SLfVHWqlIo4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f34179);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivitySaveInstanceState(activity, bundle);
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("nkXGCxZHB6+/TMoQFEcuirBa3QwZTjmVvFvfABRO\n", "2SmpaXcrS8Y=\n"), StringFog.decrypt("HS29nlwYx1d4MKGwTUzHTzErtqJPTstwNiy7kEBby2osPruU\n", "WF/P8S44rjk=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            if (this.f34283 == null) {
                this.f34283 = new WeakReference(activity);
                AbstractC3865n.m20536(new C4836(activity));
            }
            synchronized (this) {
                this.f34284.put(activity, Boolean.TRUE);
            }
            Iterator it = m21017().iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityStarted(activity);
            }
            if (activity.getLocalClassName().equals(StringFog.decrypt("ASPJsd71Vksbf8Cx2/deRgc+isrF8ktGMiDF5s7pb00NNN3eyO9WSQs43Q==\n", "Ykykn6ubPz8=\n"))) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f34284.size() == 1 && !this.f34180) {
                        m21031(activity);
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("nwhg89U4eQu+AWzo1zhQLrEXe/TaMUcxvRZ5+Ncx\n", "2GQPkbRUNWI=\n"), StringFog.decrypt("XKzID3M9lfg5sdQhYmmV4HCqwzN1fI7ifLo=\n", "Gd66YAEd/JY=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i;
        try {
            Iterator it = m21017().iterator();
            while (it.hasNext()) {
                ((InterfaceC4190) it.next()).onActivityStopped(activity);
            }
            this.f34180 = activity.isChangingConfigurations();
            synchronized (this) {
                try {
                    if (!this.f34284.containsKey(activity) || activity.getLocalClassName().equals(StringFog.decrypt("arE/QRGM11tw7TZBFI7fVmysfDoKi8pWWbIzFgGQ7l1mpisuB5bXWWCqKw==\n", "Cd5Sb2Tivi8=\n"))) {
                        i = -1;
                    } else {
                        this.f34284.remove(activity);
                        i = this.f34284.size();
                    }
                } finally {
                }
            }
            if (i <= -1 || i != 0 || this.f34180) {
                return;
            }
            m21032(activity);
        } catch (Exception e) {
            AbstractC4831.m21035(StringFog.decrypt("0RfzhJmlCJHwHv+fm6UhtP8I6IOWrDar8wnqj5us\n", "lnuc5vjJRPg=\n"), StringFog.decrypt("xUAnjWVZzVSgXTujdA3NTOlGLLFjFtRK5VY=\n", "gDJV4hd5pDo=\n"), (Throwable) e, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﻛ */
    public final synchronized boolean mo21016() {
        return this.f34284.size() > 0;
    }

    /* renamed from: ﾇ */
    public final void m21031(Activity activity) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f34179);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC4190) it.next()).mo20601(activity);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﾒ */
    public final synchronized void mo21019(Application application, Activity activity) {
        try {
            if (this.f34282 == null) {
                this.f34282 = new WeakReference(application);
                if (activity != null) {
                    this.f34283 = new WeakReference(activity);
                    AbstractC3865n.m20536(new C4836(activity));
                    synchronized (this) {
                        this.f34284.put(activity, Boolean.TRUE);
                    }
                }
                application.registerActivityLifecycleCallbacks(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﾒ */
    public final Activity mo21018() {
        WeakReference weakReference = this.f34283;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* renamed from: ﾒ */
    public final void m21032(Activity activity) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f34179);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC4190) it.next()).mo20602(activity);
        }
    }
}
