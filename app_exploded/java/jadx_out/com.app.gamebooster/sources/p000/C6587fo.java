package p000;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.C1808a;
import androidx.fragment.app.FragmentActivity;
import com.ironsource.C5126m4;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.Executor;

/* renamed from: fo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6587fo extends AbstractComponentCallbacksC1822o {

    /* renamed from: a */
    public final Handler f45208a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public C7914po f45209b;

    public static void safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(AbstractComponentCallbacksC1822o p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public final void dismiss() {
        this.f45209b.f55091j = false;
        m29633i();
        if (!this.f45209b.f55093l && isAdded()) {
            AbstractC1831x parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C1808a c1808a = new C1808a(parentFragmentManager);
            c1808a.m9809k(this);
            c1808a.m9806h(true, true);
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : context.getResources().getStringArray(2130903044)) {
                    if (str.equals(str2)) {
                        C7914po c7914po = this.f45209b;
                        c7914po.f55094m = true;
                        this.f45208a.postDelayed(new RunnableC6520eo(c7914po, 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public final void m29632h(int i) {
        if (i == 3 || !this.f45209b.f55095n) {
            if (m29635k()) {
                this.f45209b.f55090i = i;
                if (i == 1) {
                    m29638n(10, AbstractC1609YI.m8531m(10, getContext()));
                }
            }
            C7914po c7914po = this.f45209b;
            if (c7914po.f55087f == null) {
                c7914po.f55087f = new C11197gz2(7, (char) 0);
            }
            C11197gz2 c11197gz2 = c7914po.f55087f;
            CancellationSignal cancellationSignal = (CancellationSignal) c11197gz2.f45979b;
            if (cancellationSignal != null) {
                try {
                    AbstractC7989qu.m33723a(cancellationSignal);
                } catch (NullPointerException e) {
                    AbstractC6925S.m30752i("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                c11197gz2.f45979b = null;
            }
            C7923pu c7923pu = (C7923pu) c11197gz2.f45980c;
            if (c7923pu != null) {
                try {
                    c7923pu.m33439a();
                } catch (NullPointerException e2) {
                    AbstractC6925S.m30752i("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                c11197gz2.f45980c = null;
            }
        }
    }

    /* renamed from: i */
    public final void m29633i() {
        this.f45209b.f55091j = false;
        if (isAdded()) {
            AbstractC1831x parentFragmentManager = getParentFragmentManager();
            C10406c80 c10406c80 = (C10406c80) parentFragmentManager.m9848E("androidx.biometric.FingerprintDialogFragment");
            if (c10406c80 != null) {
                if (c10406c80.isAdded()) {
                    c10406c80.dismissAllowingStateLoss();
                    return;
                }
                C1808a c1808a = new C1808a(parentFragmentManager);
                c1808a.m9809k(c10406c80);
                c1808a.m9806h(true, true);
            }
        }
    }

    /* renamed from: j */
    public final boolean m29634j() {
        return Build.VERSION.SDK_INT <= 28 && FB1.m2163m0(this.f45209b.m33428a());
    }

    /* renamed from: k */
    public final boolean m29635k() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            FragmentActivity activity = getActivity();
            if (activity != null && this.f45209b.f55085d != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : activity.getResources().getStringArray(2130903043)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : activity.getResources().getStringArray(2130903042)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context context = getContext();
            return context == null || context.getPackageManager() == null || !AbstractC10335bk1.m10717a(context.getPackageManager());
        }
        return true;
    }

    /* renamed from: l */
    public final void m29636l() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            AbstractC6925S.m30751h("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager m8175a = XG0.m8175a(activity);
        if (m8175a == null) {
            m29637m(12, getString(2131951886));
            return;
        }
        C7632lo c7632lo = this.f45209b.f55084c;
        CharSequence charSequence = c7632lo != null ? c7632lo.f51833a : null;
        CharSequence charSequence2 = c7632lo != null ? c7632lo.f51834b : null;
        CharSequence charSequence3 = c7632lo != null ? c7632lo.f51835c : null;
        if (charSequence2 == null) {
            charSequence2 = charSequence3;
        }
        Intent m8678a = AbstractC1642Yn.m8678a(m8175a, charSequence, charSequence2);
        if (m8678a == null) {
            m29637m(14, getString(2131951885));
            return;
        }
        this.f45209b.f55093l = true;
        if (m29635k()) {
            m29633i();
        }
        m8678a.setFlags(134742016);
        safedk_o_startActivityForResult_aa9268bd83b65f322a05c1af917b5d3a(this, m8678a, 1);
    }

    /* renamed from: m */
    public final void m29637m(int i, CharSequence charSequence) {
        m29638n(i, charSequence);
        dismiss();
    }

    /* renamed from: n */
    public final void m29638n(int i, CharSequence charSequence) {
        C7914po c7914po = this.f45209b;
        if (c7914po.f55093l) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!c7914po.f55092k) {
            AbstractC6925S.m30769z("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        c7914po.f55092k = false;
        Executor executor = c7914po.f55082a;
        if (executor == null) {
            executor = new ExecutorC2042co(1);
        }
        executor.execute(new RunnableC1444Vn(this, i, charSequence, 0));
    }

    /* renamed from: o */
    public final void m29639o(C7493jo c7493jo) {
        C7914po c7914po = this.f45209b;
        if (c7914po.f55092k) {
            c7914po.f55092k = false;
            Executor executor = c7914po.f55082a;
            if (executor == null) {
                executor = new ExecutorC2042co(1);
            }
            executor.execute(new RunnableC12605pf0(this, false, c7493jo, 26));
        } else {
            AbstractC6925S.m30769z("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        dismiss();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            this.f45209b.f55093l = false;
            if (i2 == -1) {
                m29639o(new C7493jo(null, 1));
            } else {
                m29637m(10, getString(2131951887));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        AbstractC10379bz0.m10865q(activity, "owner");
        C13286to2 viewModelStore = activity.getViewModelStore();
        InterfaceC12960ro2 defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
        AbstractC8161tH defaultViewModelCreationExtras = activity.getDefaultViewModelCreationExtras();
        AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(defaultViewModelProviderFactory, "factory");
        AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, "defaultCreationExtras");
        RQ1 rq1 = new RQ1(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        XD0 m34068K = AbstractC13019s81.m34068K(C7914po.class);
        String mo8167h = m34068K.mo8167h();
        if (mo8167h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C7914po c7914po = (C7914po) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
        this.f45209b = c7914po;
        if (c7914po.f55096o == null) {
            c7914po.f55096o = new C13330u31();
        }
        c7914po.f55096o.m6703d(this, new C1575Xn(this, 0));
        C7914po c7914po2 = this.f45209b;
        if (c7914po2.f55097p == null) {
            c7914po2.f55097p = new C13330u31();
        }
        c7914po2.f55097p.m6703d(this, new C1575Xn(this, 1));
        C7914po c7914po3 = this.f45209b;
        if (c7914po3.f55098q == null) {
            c7914po3.f55098q = new C13330u31();
        }
        c7914po3.f55098q.m6703d(this, new C1575Xn(this, 2));
        C7914po c7914po4 = this.f45209b;
        if (c7914po4.f55099r == null) {
            c7914po4.f55099r = new C13330u31();
        }
        c7914po4.f55099r.m6703d(this, new C1575Xn(this, 3));
        C7914po c7914po5 = this.f45209b;
        if (c7914po5.f55100s == null) {
            c7914po5.f55100s = new C13330u31();
        }
        c7914po5.f55100s.m6703d(this, new C1575Xn(this, 4));
        C7914po c7914po6 = this.f45209b;
        if (c7914po6.f55102u == null) {
            c7914po6.f55102u = new C13330u31();
        }
        c7914po6.f55102u.m6703d(this, new C1575Xn(this, 5));
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && FB1.m2163m0(this.f45209b.m33428a())) {
            C7914po c7914po = this.f45209b;
            c7914po.f55095n = true;
            this.f45208a.postDelayed(new RunnableC6520eo(c7914po, 2), 250L);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.f45209b.f55093l) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            m29632h(0);
        }
    }

    /* renamed from: p */
    public final void m29640p(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(2131951802);
        }
        this.f45209b.m33431d(2);
        this.f45209b.m33430c(charSequence);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29641q() {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6587fo.m29641q():void");
    }
}
