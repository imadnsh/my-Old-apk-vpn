package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: vF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8290vF extends ContextWrapper {

    /* renamed from: f */
    public static Configuration f58929f;

    /* renamed from: a */
    public int f58930a;

    /* renamed from: b */
    public Resources.Theme f58931b;

    /* renamed from: c */
    public LayoutInflater f58932c;

    /* renamed from: d */
    public Configuration f58933d;

    /* renamed from: e */
    public Resources f58934e;

    public C8290vF(Context context, int i) {
        super(context);
        this.f58930a = i;
    }

    /* renamed from: a */
    public final void m35102a(Configuration configuration) {
        if (this.f58934e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f58933d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f58933d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final void m35103b() {
        if (this.f58931b == null) {
            this.f58931b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f58931b.setTo(theme);
            }
        }
        this.f58931b.applyStyle(this.f58930a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f58934e == null) {
            Configuration configuration = this.f58933d;
            if (configuration != null) {
                if (f58929f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    f58929f = configuration2;
                }
                if (!configuration.equals(f58929f)) {
                    this.f58934e = createConfigurationContext(this.f58933d).getResources();
                }
            }
            this.f58934e = super.getResources();
        }
        return this.f58934e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f58932c == null) {
            this.f58932c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f58932c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f58931b;
        if (theme != null) {
            return theme;
        }
        if (this.f58930a == 0) {
            this.f58930a = 2132017915;
        }
        m35103b();
        return this.f58931b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.f58930a != i) {
            this.f58930a = i;
            m35103b();
        }
    }
}
