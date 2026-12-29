package p000;

import android.app.Activity;
import android.app.KeyguardManager;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.exceptions.CryptoFailedException;
import io.sentry.android.core.AbstractC6925S;
import java.nio.charset.Charset;
import java.security.Key;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: mI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C12063mI1 extends AbstractC0677K8 implements InterfaceC11737kI1 {

    /* renamed from: A */
    public Throwable f52314A;

    /* renamed from: B */
    public final AbstractC0459Gw f52315B;

    /* renamed from: C */
    public final ExecutorService f52316C;

    /* renamed from: D */
    public C0482HH f52317D;

    /* renamed from: E */
    public final ReentrantLock f52318E;

    /* renamed from: F */
    public final Condition f52319F;

    /* renamed from: G */
    public final String f52320G;

    /* renamed from: w */
    public final ReactApplicationContext f52321w;

    /* renamed from: x */
    public final C7632lo f52322x;

    /* renamed from: y */
    public C0259Dw f52323y;

    /* renamed from: z */
    public C0323Ew f52324z;

    public C12063mI1(ReactApplicationContext reactApplicationContext, InterfaceC0388Fw interfaceC0388Fw, C7632lo c7632lo) {
        this.f52321w = reactApplicationContext;
        this.f52322x = c7632lo;
        this.f52315B = (AbstractC0459Gw) interfaceC0388Fw;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        AbstractC10379bz0.m10864p(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f52316C = newSingleThreadExecutor;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f52318E = reentrantLock;
        this.f52319F = reentrantLock.newCondition();
        this.f52320G = C12063mI1.class.getSimpleName();
    }

    /* renamed from: G0 */
    public final C0941O5 m32442G0(FragmentActivity fragmentActivity) {
        C0941O5 c0941o5 = new C0941O5(fragmentActivity, this.f52316C, this);
        c0941o5.m5159k(this.f52322x, null);
        return c0941o5;
    }

    /* renamed from: H0 */
    public final FragmentActivity m32443H0() {
        Activity currentActivity = this.f52321w.getCurrentActivity();
        FragmentActivity fragmentActivity = currentActivity instanceof FragmentActivity ? (FragmentActivity) currentActivity : null;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        throw new NullPointerException("Not assigned current activity");
    }

    /* renamed from: I0 */
    public void mo32444I0(C0259Dw c0259Dw) {
        this.f52323y = c0259Dw;
    }

    /* renamed from: J0 */
    public void mo32445J0(C0323Ew c0323Ew) {
        this.f52324z = c0323Ew;
    }

    /* renamed from: K0 */
    public void mo32446K0(Throwable th) {
        this.f52314A = th;
    }

    /* renamed from: L0 */
    public void mo32447L0() {
        FragmentActivity m32443H0 = m32443H0();
        if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            m32442G0(m32443H0);
        } else {
            m32443H0.runOnUiThread(new RunnableC10740eA1(this, 8));
            m32448M0();
        }
    }

    /* renamed from: M0 */
    public final void m32448M0() {
        if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new AssertionException("method should not be executed from MAIN thread");
        }
        String str = this.f52320G;
        Log.i(str, "blocking thread. waiting for done UI operation.");
        try {
            ReentrantLock reentrantLock = this.f52318E;
            reentrantLock.lock();
            try {
                this.f52319F.await();
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (InterruptedException unused) {
        }
        Log.i(str, "unblocking thread.");
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: V */
    public void mo4056V(int i, CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "errString");
        CryptoFailedException cryptoFailedException = new CryptoFailedException("code: " + i + ", msg: " + ((Object) charSequence));
        C0482HH c0482hh = this.f52317D;
        EnumC1086QH enumC1086QH = c0482hh != null ? c0482hh.f5602e : null;
        int i2 = enumC1086QH == null ? -1 : AbstractC11900lI1.f51458a[enumC1086QH.ordinal()];
        if (i2 == -1) {
            AbstractC6925S.m30751h(this.f52320G, "No operation context available");
        } else if (i2 == 1) {
            mo31907g(null, cryptoFailedException);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mo31903a(null, cryptoFailedException);
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: X */
    public void mo4058X(C7493jo c7493jo) {
        String str = this.f52320G;
        AbstractC10379bz0.m10865q(c7493jo, "result");
        try {
            C0482HH c0482hh = this.f52317D;
            if (c0482hh == null) {
                throw new NullPointerException("Crypto context is not assigned yet.");
            }
            int i = AbstractC11900lI1.f51458a[c0482hh.f5602e.ordinal()];
            if (i == -1) {
                AbstractC6925S.m30751h(str, "No operation context available");
                return;
            }
            AbstractC0459Gw abstractC0459Gw = this.f52315B;
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                C0482HH c0482hh2 = this.f52317D;
                AbstractC10379bz0.m10862n(c0482hh2);
                Key key = c0482hh2.f5599b;
                C0482HH c0482hh3 = this.f52317D;
                AbstractC10379bz0.m10862n(c0482hh3);
                String mo2816f = abstractC0459Gw.mo2816f(key, c0482hh3.f5601d);
                C0482HH c0482hh4 = this.f52317D;
                AbstractC10379bz0.m10862n(c0482hh4);
                Key key2 = c0482hh4.f5599b;
                C0482HH c0482hh5 = this.f52317D;
                AbstractC10379bz0.m10862n(c0482hh5);
                mo31903a(new C0259Dw(mo2816f, abstractC0459Gw.mo2816f(key2, c0482hh5.f5600c)), null);
                return;
            }
            C0482HH c0482hh6 = this.f52317D;
            AbstractC10379bz0.m10862n(c0482hh6);
            Key key3 = c0482hh6.f5599b;
            C0482HH c0482hh7 = this.f52317D;
            AbstractC10379bz0.m10862n(c0482hh7);
            byte[] bArr = c0482hh7.f5601d;
            Charset charset = AbstractC6595fw.f45310a;
            byte[] mo2818h = abstractC0459Gw.mo2818h(new String(bArr, charset), key3);
            C0482HH c0482hh8 = this.f52317D;
            AbstractC10379bz0.m10862n(c0482hh8);
            Key key4 = c0482hh8.f5599b;
            C0482HH c0482hh9 = this.f52317D;
            AbstractC10379bz0.m10862n(c0482hh9);
            mo31907g(new C0323Ew(mo2818h, abstractC0459Gw.mo2818h(new String(c0482hh9.f5600c, charset), key4), abstractC0459Gw), null);
        } catch (Throwable th) {
            C0482HH c0482hh10 = this.f52317D;
            EnumC1086QH enumC1086QH = c0482hh10 != null ? c0482hh10.f5602e : null;
            int i2 = enumC1086QH == null ? -1 : AbstractC11900lI1.f51458a[enumC1086QH.ordinal()];
            if (i2 == -1) {
                AbstractC6925S.m30751h(str, "No operation context available");
            } else if (i2 == 1) {
                mo31907g(null, th);
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                mo31903a(null, th);
            }
        }
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: a */
    public final void mo31903a(C0259Dw c0259Dw, Throwable th) {
        ReentrantLock reentrantLock = this.f52318E;
        reentrantLock.lock();
        try {
            mo32444I0(c0259Dw);
            mo32446K0(th);
            this.f52319F.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: b */
    public final void mo31904b(C0482HH c0482hh) {
        this.f52317D = c0482hh;
        ReactApplicationContext reactApplicationContext = this.f52321w;
        Object systemService = reactApplicationContext.getSystemService("keyguard");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        if (((KeyguardManager) systemService).isKeyguardSecure() && (Build.VERSION.SDK_INT < 28 ? reactApplicationContext.checkSelfPermission("android.permission.USE_FINGERPRINT") == 0 : reactApplicationContext.checkSelfPermission("android.permission.USE_BIOMETRIC") == 0)) {
            mo32447L0();
            return;
        }
        CryptoFailedException cryptoFailedException = new CryptoFailedException("Could not start biometric Authentication. No permissions granted.");
        int ordinal = c0482hh.f5602e.ordinal();
        if (ordinal == 0) {
            mo31907g(null, cryptoFailedException);
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            mo31903a(null, cryptoFailedException);
        }
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: c */
    public C0259Dw mo31905c() {
        return this.f52323y;
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: e */
    public C0323Ew mo31906e() {
        return this.f52324z;
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: g */
    public final void mo31907g(C0323Ew c0323Ew, Throwable th) {
        ReentrantLock reentrantLock = this.f52318E;
        reentrantLock.lock();
        try {
            mo32445J0(c0323Ew);
            mo32446K0(th);
            this.f52319F.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000.InterfaceC11737kI1
    public Throwable getError() {
        return this.f52314A;
    }
}
