package p000;

import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;

/* renamed from: oI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12391oI1 extends C12063mI1 {

    /* renamed from: H */
    public C0259Dw f53901H;

    /* renamed from: I */
    public C0323Ew f53902I;

    /* renamed from: J */
    public Throwable f53903J;

    /* renamed from: K */
    public C0941O5 f53904K;

    /* renamed from: L */
    public boolean f53905L;

    @Override // p000.C12063mI1
    /* renamed from: I0 */
    public final void mo32444I0(C0259Dw c0259Dw) {
        this.f53901H = c0259Dw;
    }

    @Override // p000.C12063mI1
    /* renamed from: J0 */
    public final void mo32445J0(C0323Ew c0323Ew) {
        this.f53902I = c0323Ew;
    }

    @Override // p000.C12063mI1
    /* renamed from: K0 */
    public final void mo32446K0(Throwable th) {
        this.f53903J = th;
    }

    @Override // p000.C12063mI1
    /* renamed from: L0 */
    public final void mo32447L0() {
        FragmentActivity m32443H0 = m32443H0();
        if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            this.f53904K = m32442G0(m32443H0);
        } else {
            m32443H0.runOnUiThread(new RunnableC12226nI1(this, 0));
            m32448M0();
        }
    }

    /* renamed from: N0 */
    public final void m32959N0() {
        Log.d(this.f52320G, "Retrying biometric authentication.");
        FragmentActivity m32443H0 = m32443H0();
        if (AbstractC10379bz0.m10859k(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            this.f53904K = m32442G0(m32443H0);
        } else {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
            m32443H0.runOnUiThread(new RunnableC12226nI1(this, 1));
        }
    }

    @Override // p000.C12063mI1, p000.AbstractC0677K8
    /* renamed from: V */
    public final void mo4056V(int i, CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "errString");
        if (!this.f53905L) {
            super.mo4056V(i, charSequence);
            return;
        }
        this.f53904K = null;
        this.f53905L = false;
        m32959N0();
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: W */
    public final void mo4057W() {
        String str = this.f52320G;
        Log.d(str, "Authentication failed: biometric not recognized.");
        if (this.f53904K != null) {
            this.f53905L = true;
            Log.d(str, "Cancelling authentication");
            C0941O5 c0941o5 = this.f53904K;
            if (c0941o5 == null) {
                return;
            }
            try {
                c0941o5.m5160l();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                this.f53904K = null;
            }
        }
    }

    @Override // p000.C12063mI1, p000.AbstractC0677K8
    /* renamed from: X */
    public final void mo4058X(C7493jo c7493jo) {
        AbstractC10379bz0.m10865q(c7493jo, "result");
        this.f53904K = null;
        this.f53905L = false;
        super.mo4058X(c7493jo);
    }

    @Override // p000.C12063mI1, p000.InterfaceC11737kI1
    /* renamed from: c */
    public final C0259Dw mo31905c() {
        return this.f53901H;
    }

    @Override // p000.C12063mI1, p000.InterfaceC11737kI1
    /* renamed from: e */
    public final C0323Ew mo31906e() {
        return this.f53902I;
    }

    @Override // p000.C12063mI1, p000.InterfaceC11737kI1
    public final Throwable getError() {
        return this.f53903J;
    }
}
