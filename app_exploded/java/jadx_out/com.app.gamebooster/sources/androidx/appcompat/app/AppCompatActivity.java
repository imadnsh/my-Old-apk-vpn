package androidx.appcompat.app;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p000.AbstractC0572Ig;
import p000.AbstractC0677K8;
import p000.AbstractC11188gw2;
import p000.AbstractC11321hm2;
import p000.AbstractC13263th0;
import p000.AbstractC1966bf;
import p000.AbstractC6578ff;
import p000.C1043Pe;
import p000.C1109Qe;
import p000.C13168t32;
import p000.C7972qf;
import p000.C8290vF;
import p000.C90;
import p000.DQ1;
import p000.InterfaceC1432Ve;
import p000.LQ0;
import p000.LayoutInflaterFactory2C7823of;
import p000.RunnableC7937q6;
import p000.ST0;
import p000.XH1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AppCompatActivity extends FragmentActivity implements InterfaceC1432Ve {

    /* renamed from: b */
    public LayoutInflaterFactory2C7823of f20385b;

    public AppCompatActivity() {
        getSavedStateRegistry().m1859c("androidx:appcompat", new C1043Pe(this));
        addOnContextAvailableListener(new C1109Qe(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        layoutInflaterFactory2C7823of.m33049x();
        ((ViewGroup) layoutInflaterFactory2C7823of.f54130B.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C7823of.f54166m.m31701a(layoutInflaterFactory2C7823of.f54165l.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        int i = 1;
        layoutInflaterFactory2C7823of.f54144P = true;
        int i2 = layoutInflaterFactory2C7823of.f54148T;
        if (i2 == -100) {
            i2 = AbstractC1966bf.f21909b;
        }
        int m33035D = layoutInflaterFactory2C7823of.m33035D(i2, context);
        if (AbstractC1966bf.m10679c(context) && AbstractC1966bf.m10679c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (AbstractC1966bf.f21916i) {
                    try {
                        LQ0 lq0 = AbstractC1966bf.f21910c;
                        if (lq0 == null) {
                            if (AbstractC1966bf.f21911d == null) {
                                AbstractC1966bf.f21911d = LQ0.m4340a(AbstractC13263th0.m34697R(context));
                            }
                            if (!AbstractC1966bf.f21911d.f8684a.f9321a.isEmpty()) {
                                AbstractC1966bf.f21910c = AbstractC1966bf.f21911d;
                            }
                        } else if (!lq0.equals(AbstractC1966bf.f21911d)) {
                            LQ0 lq02 = AbstractC1966bf.f21910c;
                            AbstractC1966bf.f21911d = lq02;
                            AbstractC13263th0.m34693N(context, lq02.f8684a.f9321a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!AbstractC1966bf.f21913f) {
                AbstractC1966bf.f21908a.execute(new RunnableC7937q6(context, i));
            }
        }
        LQ0 m33030q = LayoutInflaterFactory2C7823of.m33030q(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C7823of.m33031u(context, m33035D, m33030q, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof C8290vF) {
            try {
                ((C8290vF) context).m35102a(LayoutInflaterFactory2C7823of.m33031u(context, m33035D, m33030q, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (LayoutInflaterFactory2C7823of.f54128k0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (configuration3.diff(configuration4) != 0) {
                    float f = configuration3.fontScale;
                    float f2 = configuration4.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i3 = configuration3.mcc;
                    int i4 = configuration4.mcc;
                    if (i3 != i4) {
                        configuration.mcc = i4;
                    }
                    int i5 = configuration3.mnc;
                    int i6 = configuration4.mnc;
                    if (i5 != i6) {
                        configuration.mnc = i6;
                    }
                    AbstractC6578ff.m29501a(configuration3, configuration4, configuration);
                    int i7 = configuration3.touchscreen;
                    int i8 = configuration4.touchscreen;
                    if (i7 != i8) {
                        configuration.touchscreen = i8;
                    }
                    int i9 = configuration3.keyboard;
                    int i10 = configuration4.keyboard;
                    if (i9 != i10) {
                        configuration.keyboard = i10;
                    }
                    int i11 = configuration3.keyboardHidden;
                    int i12 = configuration4.keyboardHidden;
                    if (i11 != i12) {
                        configuration.keyboardHidden = i12;
                    }
                    int i13 = configuration3.navigation;
                    int i14 = configuration4.navigation;
                    if (i13 != i14) {
                        configuration.navigation = i14;
                    }
                    int i15 = configuration3.navigationHidden;
                    int i16 = configuration4.navigationHidden;
                    if (i15 != i16) {
                        configuration.navigationHidden = i16;
                    }
                    int i17 = configuration3.orientation;
                    int i18 = configuration4.orientation;
                    if (i17 != i18) {
                        configuration.orientation = i18;
                    }
                    int i19 = configuration3.screenLayout & 15;
                    int i20 = configuration4.screenLayout & 15;
                    if (i19 != i20) {
                        configuration.screenLayout |= i20;
                    }
                    int i21 = configuration3.screenLayout & 192;
                    int i22 = configuration4.screenLayout & 192;
                    if (i21 != i22) {
                        configuration.screenLayout |= i22;
                    }
                    int i23 = configuration3.screenLayout & 48;
                    int i24 = configuration4.screenLayout & 48;
                    if (i23 != i24) {
                        configuration.screenLayout |= i24;
                    }
                    int i25 = configuration3.screenLayout & 768;
                    int i26 = configuration4.screenLayout & 768;
                    if (i25 != i26) {
                        configuration.screenLayout |= i26;
                    }
                    int i27 = configuration3.colorMode & 3;
                    int i28 = configuration4.colorMode & 3;
                    if (i27 != i28) {
                        configuration.colorMode |= i28;
                    }
                    int i29 = configuration3.colorMode & 12;
                    int i30 = configuration4.colorMode & 12;
                    if (i29 != i30) {
                        configuration.colorMode |= i30;
                    }
                    int i31 = configuration3.uiMode & 15;
                    int i32 = configuration4.uiMode & 15;
                    if (i31 != i32) {
                        configuration.uiMode |= i32;
                    }
                    int i33 = configuration3.uiMode & 48;
                    int i34 = configuration4.uiMode & 48;
                    if (i33 != i34) {
                        configuration.uiMode |= i34;
                    }
                    int i35 = configuration3.screenWidthDp;
                    int i36 = configuration4.screenWidthDp;
                    if (i35 != i36) {
                        configuration.screenWidthDp = i36;
                    }
                    int i37 = configuration3.screenHeightDp;
                    int i38 = configuration4.screenHeightDp;
                    if (i37 != i38) {
                        configuration.screenHeightDp = i38;
                    }
                    int i39 = configuration3.smallestScreenWidthDp;
                    int i40 = configuration4.smallestScreenWidthDp;
                    if (i39 != i40) {
                        configuration.smallestScreenWidthDp = i40;
                    }
                    int i41 = configuration3.densityDpi;
                    int i42 = configuration4.densityDpi;
                    if (i41 != i42) {
                        configuration.densityDpi = i42;
                    }
                }
            }
            Configuration m33031u = LayoutInflaterFactory2C7823of.m33031u(context, m33035D, m33030q, configuration, true);
            C8290vF c8290vF = new C8290vF(context, 2132017914);
            c8290vF.m35102a(m33031u);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c8290vF.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC0572Ig.m3643u(theme);
                    } else {
                        synchronized (C90.f1663f) {
                            if (!C90.f1665h) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    C90.f1664g = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                }
                                C90.f1665h = true;
                            }
                            Method method = C90.f1664g;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException e2) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                    C90.f1664g = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = c8290vF;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        AbstractC0677K8 m9375h = m9375h();
        if (getWindow().hasFeature(0)) {
            if (m9375h == null || !m9375h.mo4071v()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0677K8 m9375h = m9375h();
        if (keyCode == 82 && m9375h != null && m9375h.mo4062b0(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        layoutInflaterFactory2C7823of.m33049x();
        return layoutInflaterFactory2C7823of.f54165l.findViewById(i);
    }

    /* renamed from: g */
    public final AbstractC1966bf m9374g() {
        if (this.f20385b == null) {
            DQ1 dq1 = AbstractC1966bf.f21908a;
            this.f20385b = new LayoutInflaterFactory2C7823of(this, null, this, this);
        }
        return this.f20385b;
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        if (layoutInflaterFactory2C7823of.f54169p == null) {
            layoutInflaterFactory2C7823of.m33033B();
            AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
            layoutInflaterFactory2C7823of.f54169p = new C13168t32(abstractC0677K8 != null ? abstractC0677K8.mo4053O() : layoutInflaterFactory2C7823of.f54164k);
        }
        return layoutInflaterFactory2C7823of.f54169p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = AbstractC11321hm2.f46589a;
        return super.getResources();
    }

    /* renamed from: h */
    public final AbstractC0677K8 m9375h() {
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        layoutInflaterFactory2C7823of.m33033B();
        return layoutInflaterFactory2C7823of.f54168o;
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        m9374g().mo10683b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        if (layoutInflaterFactory2C7823of.f54135G && layoutInflaterFactory2C7823of.f54129A) {
            layoutInflaterFactory2C7823of.m33033B();
            AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
            if (abstractC0677K8 != null) {
                abstractC0677K8.mo4059Y();
            }
        }
        C7972qf m33567a = C7972qf.m33567a();
        Context context = layoutInflaterFactory2C7823of.f54164k;
        synchronized (m33567a) {
            XH1 xh1 = m33567a.f55706a;
            synchronized (xh1) {
                ST0 st0 = (ST0) xh1.f17552b.get(context);
                if (st0 != null) {
                    st0.m6719a();
                }
            }
        }
        layoutInflaterFactory2C7823of.f54147S = new Configuration(layoutInflaterFactory2C7823of.f54164k.getResources().getConfiguration());
        layoutInflaterFactory2C7823of.m33042o(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m9374g().mo10685e();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent m29870B;
        if (!super.onMenuItemSelected(i, menuItem)) {
            AbstractC0677K8 m9375h = m9375h();
            if (menuItem.getItemId() != 16908332 || m9375h == null || (m9375h.mo4052E() & 4) == 0 || (m29870B = AbstractC11188gw2.m29870B(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(m29870B)) {
                navigateUpTo(m29870B);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent m29870B2 = AbstractC11188gw2.m29870B(this);
            if (m29870B2 == null) {
                m29870B2 = AbstractC11188gw2.m29870B(this);
            }
            if (m29870B2 != null) {
                ComponentName component = m29870B2.getComponent();
                if (component == null) {
                    component = m29870B2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent m29871C = AbstractC11188gw2.m29871C(this, component);
                    while (m29871C != null) {
                        arrayList.add(size, m29871C);
                        m29871C = AbstractC11188gw2.m29871C(this, m29871C.getComponent());
                    }
                    arrayList.add(m29870B2);
                } catch (PackageManager.NameNotFoundException e) {
                    AbstractC6925S.m30751h("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C7823of) m9374g()).m33049x();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        layoutInflaterFactory2C7823of.m33033B();
        AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
        if (abstractC0677K8 != null) {
            abstractC0677K8.mo4068r0(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ((LayoutInflaterFactory2C7823of) m9374g()).m33042o(true, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) m9374g();
        layoutInflaterFactory2C7823of.m33033B();
        AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
        if (abstractC0677K8 != null) {
            abstractC0677K8.mo4068r0(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m9374g().mo10690n(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        AbstractC0677K8 m9375h = m9375h();
        if (getWindow().hasFeature(0)) {
            if (m9375h == null || !m9375h.mo4063c0()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        initializeViewTreeOwners();
        m9374g().mo10687j(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((LayoutInflaterFactory2C7823of) m9374g()).f54149U = i;
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void supportInvalidateOptionsMenu() {
        m9374g().mo10683b();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        m9374g().mo10688k(view);
    }

    public AppCompatActivity(int i) {
        super(0);
        getSavedStateRegistry().m1859c("androidx:appcompat", new C1043Pe(this));
        addOnContextAvailableListener(new C1109Qe(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        m9374g().mo10689l(view, layoutParams);
    }
}
