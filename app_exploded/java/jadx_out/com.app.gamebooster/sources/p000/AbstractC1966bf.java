package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* renamed from: bf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1966bf {

    /* renamed from: a */
    public static final DQ1 f21908a = new DQ1(new ExecutorC8284v9(1));

    /* renamed from: b */
    public static int f21909b = -100;

    /* renamed from: c */
    public static LQ0 f21910c = null;

    /* renamed from: d */
    public static LQ0 f21911d = null;

    /* renamed from: e */
    public static Boolean f21912e = null;

    /* renamed from: f */
    public static boolean f21913f = false;

    /* renamed from: g */
    public static final C6646gi f21914g = new C6646gi(0);

    /* renamed from: h */
    public static final Object f21915h = new Object();

    /* renamed from: i */
    public static final Object f21916i = new Object();

    /* renamed from: c */
    public static boolean m10679c(Context context) {
        if (f21912e == null) {
            try {
                int i = AbstractServiceC8116sg.f57133a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC8116sg.class), AbstractC8053rg.m33873a() | 128).metaData;
                if (bundle != null) {
                    f21912e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f21912e = Boolean.FALSE;
            }
        }
        return f21912e.booleanValue();
    }

    /* renamed from: f */
    public static void m10680f(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of) {
        synchronized (f21915h) {
            try {
                C6646gi c6646gi = f21914g;
                c6646gi.getClass();
                C1505Wh c1505Wh = new C1505Wh(c6646gi);
                while (c1505Wh.hasNext()) {
                    AbstractC1966bf abstractC1966bf = (AbstractC1966bf) ((WeakReference) c1505Wh.next()).get();
                    if (abstractC1966bf == layoutInflaterFactory2C7823of || abstractC1966bf == null) {
                        c1505Wh.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: m */
    public static void m10681m(int i) {
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (f21909b != i) {
            f21909b = i;
            synchronized (f21915h) {
                try {
                    C6646gi c6646gi = f21914g;
                    c6646gi.getClass();
                    C1505Wh c1505Wh = new C1505Wh(c6646gi);
                    while (c1505Wh.hasNext()) {
                        AbstractC1966bf abstractC1966bf = (AbstractC1966bf) ((WeakReference) c1505Wh.next()).get();
                        if (abstractC1966bf != null) {
                            ((LayoutInflaterFactory2C7823of) abstractC1966bf).m33042o(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public abstract void mo10682a();

    /* renamed from: b */
    public abstract void mo10683b();

    /* renamed from: d */
    public abstract void mo10684d();

    /* renamed from: e */
    public abstract void mo10685e();

    /* renamed from: g */
    public abstract boolean mo10686g(int i);

    /* renamed from: j */
    public abstract void mo10687j(int i);

    /* renamed from: k */
    public abstract void mo10688k(View view);

    /* renamed from: l */
    public abstract void mo10689l(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: n */
    public abstract void mo10690n(CharSequence charSequence);
}
