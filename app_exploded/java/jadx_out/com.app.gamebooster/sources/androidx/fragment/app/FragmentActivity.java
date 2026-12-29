package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import com.safedk.android.utils.Logger;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000.AbstractC11752kQ0;
import p000.AbstractC11922lT1;
import p000.C10313bd0;
import p000.C12270nd0;
import p000.DL1;
import p000.EN0;
import p000.FN0;
import p000.InterfaceC0082BE;
import p000.InterfaceC10011Zd1;
import p000.InterfaceC1660Z3;
import p000.ZN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class FragmentActivity extends ComponentActivity implements InterfaceC1660Z3 {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final ZN0 mFragmentLifecycleRegistry;
    final C10313bd0 mFragments;
    boolean mResumed;
    boolean mStopped;

    public FragmentActivity() {
        this.mFragments = new C10313bd0(new C1826s(this));
        this.mFragmentLifecycleRegistry = new ZN0(this, true);
        this.mStopped = true;
        m9800e();
    }

    /* renamed from: f */
    public static boolean m9797f(AbstractC1831x abstractC1831x) {
        FN0 fn0 = FN0.f4190c;
        boolean z = false;
        for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : abstractC1831x.f21046c.m9787f()) {
            if (abstractComponentCallbacksC1822o != null) {
                if (abstractComponentCallbacksC1822o.getHost() != null) {
                    z |= m9797f(abstractComponentCallbacksC1822o.getChildFragmentManager());
                }
                C1804C c1804c = abstractComponentCallbacksC1822o.mViewLifecycleOwner;
                if (c1804c != null) {
                    c1804c.m9792b();
                    if (c1804c.f20944e.f19234d.compareTo(FN0.f4191d) >= 0) {
                        ZN0 zn0 = abstractComponentCallbacksC1822o.mViewLifecycleOwner.f20944e;
                        zn0.m8952d("setCurrentState");
                        zn0.m8954f(fn0);
                        z = true;
                    }
                }
                if (abstractComponentCallbacksC1822o.mLifecycleRegistry.f19234d.compareTo(FN0.f4191d) >= 0) {
                    ZN0 zn02 = abstractComponentCallbacksC1822o.mLifecycleRegistry;
                    zn02.m8952d("setCurrentState");
                    zn02.m8954f(fn0);
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: safedk_ComponentActivity_startActivityForResult_e42adb0e2f1f6ab5a31f68e8cb5ca256 */
    public static void m9798x8af6037f(ComponentActivity p0, Intent p1, int p2, Bundle p3) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2, p3);
    }

    /* renamed from: safedk_FragmentActivity_startActivityFromFragment_dcf4af1d9e5a02f1688849cf4a367b73 */
    public static void m9799xa4c04634(FragmentActivity p0, AbstractComponentCallbacksC1822o p1, Intent p2, int p3, Bundle p4) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/FragmentActivity;->startActivityFromFragment(Landroidx/fragment/app/o;Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p2 == null) {
            return;
        }
        p0.startActivityFromFragment(p1, p2, p3, p4);
    }

    public static void safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(AbstractComponentCallbacksC1822o p0, Intent p1, int p2, Bundle p3) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2, p3);
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f21896a.f22653d.f21049f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                AbstractC11752kQ0.m31918a(this).m32992b(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.f21896a.f22653d.m9894v(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: e */
    public final void m9800e() {
        getSavedStateRegistry().m1859c(LIFECYCLE_TAG, new DL1() { // from class: androidx.fragment.app.p
            @Override // p000.DL1
            /* renamed from: a */
            public final Bundle mo155a() {
                String str = FragmentActivity.LIFECYCLE_TAG;
                FragmentActivity fragmentActivity = FragmentActivity.this;
                fragmentActivity.markFragmentsCreated();
                fragmentActivity.mFragmentLifecycleRegistry.m8953e(EN0.ON_STOP);
                return new Bundle();
            }
        });
        final int i = 0;
        addOnConfigurationChangedListener(new InterfaceC0082BE(this) { // from class: androidx.fragment.app.q

            /* renamed from: b */
            public final /* synthetic */ FragmentActivity f21017b;

            {
                this.f21017b = this;
            }

            @Override // p000.InterfaceC0082BE
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        this.f21017b.mFragments.m10677a();
                        break;
                    default:
                        this.f21017b.mFragments.m10677a();
                        break;
                }
            }
        });
        final int i2 = 1;
        addOnNewIntentListener(new InterfaceC0082BE(this) { // from class: androidx.fragment.app.q

            /* renamed from: b */
            public final /* synthetic */ FragmentActivity f21017b;

            {
                this.f21017b = this;
            }

            @Override // p000.InterfaceC0082BE
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        this.f21017b.mFragments.m10677a();
                        break;
                    default:
                        this.f21017b.mFragments.m10677a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new InterfaceC10011Zd1() { // from class: androidx.fragment.app.r
            @Override // p000.InterfaceC10011Zd1
            /* renamed from: a */
            public final void mo6071a(ComponentActivity componentActivity) {
                C1826s c1826s = FragmentActivity.this.mFragments.f21896a;
                c1826s.f22653d.m9867b(c1826s, c1826s, null);
            }
        });
    }

    public AbstractC1831x getSupportFragmentManager() {
        return this.mFragments.f21896a.f22653d;
    }

    @Deprecated
    public AbstractC11752kQ0 getSupportLoaderManager() {
        return AbstractC11752kQ0.m31918a(this);
    }

    public void markFragmentsCreated() {
        AbstractC1831x supportFragmentManager;
        do {
            supportFragmentManager = getSupportFragmentManager();
            FN0 fn0 = FN0.f4188a;
        } while (m9797f(supportFragmentManager));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m10677a();
        super.onActivityResult(i, i2, intent);
    }

    @Deprecated
    public void onAttachFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_CREATE);
        C12270nd0 c12270nd0 = this.mFragments.f21896a.f22653d;
        c12270nd0.f21035H = false;
        c12270nd0.f21036I = false;
        c12270nd0.f21042O.f21076f = false;
        c12270nd0.m9893u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f21896a.f22653d.m9884l();
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.f21896a.f22653d.m9882j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f21896a.f22653d.m9893u(5);
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m10677a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m10677a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f21896a.f22653d.m9898z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_RESUME);
        C12270nd0 c12270nd0 = this.mFragments.f21896a.f22653d;
        c12270nd0.f21035H = false;
        c12270nd0.f21036I = false;
        c12270nd0.f21042O.f21076f = false;
        c12270nd0.m9893u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m10677a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            C12270nd0 c12270nd0 = this.mFragments.f21896a.f22653d;
            c12270nd0.f21035H = false;
            c12270nd0.f21036I = false;
            c12270nd0.f21042O.f21076f = false;
            c12270nd0.m9893u(4);
        }
        this.mFragments.f21896a.f22653d.m9898z(true);
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_START);
        C12270nd0 c12270nd02 = this.mFragments.f21896a.f22653d;
        c12270nd02.f21035H = false;
        c12270nd02.f21036I = false;
        c12270nd02.f21042O.f21076f = false;
        c12270nd02.m9893u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m10677a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        C12270nd0 c12270nd0 = this.mFragments.f21896a.f22653d;
        c12270nd0.f21036I = true;
        c12270nd0.f21042O.f21076f = true;
        c12270nd0.m9893u(4);
        this.mFragmentLifecycleRegistry.m8953e(EN0.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC11922lT1 abstractC11922lT1) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(AbstractC11922lT1 abstractC11922lT1) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            m9798x8af6037f(this, intent, -1, bundle);
        } else {
            safedk_o_startActivityForResult_95f9f7801c36dfcb140409e6cdbe5e5a(abstractComponentCallbacksC1822o, intent, i, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            abstractComponentCallbacksC1822o.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    @Override // p000.InterfaceC1660Z3
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Intent intent, int i) {
        m9799xa4c04634(this, abstractComponentCallbacksC1822o, intent, i, null);
    }

    public FragmentActivity(int i) {
        super(0);
        this.mFragments = new C10313bd0(new C1826s(this));
        this.mFragmentLifecycleRegistry = new ZN0(this, true);
        this.mStopped = true;
        m9800e();
    }
}
