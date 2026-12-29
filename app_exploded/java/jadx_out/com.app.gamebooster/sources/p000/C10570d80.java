package p000;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;

/* renamed from: d80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10570d80 extends FingerprintManager.AuthenticationCallback {

    /* renamed from: a */
    public final /* synthetic */ C13132sr2 f43167a;

    public C10570d80(C13132sr2 c13132sr2) {
        this.f43167a = c13132sr2;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((C7764no) ((C0495HS) this.f43167a.f57279b).f5795c).mo30116a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((C7764no) ((C0495HS) this.f43167a.f57279b).f5795c).f53455a;
        if (weakReference.get() == null || !((C7914po) weakReference.get()).f55092k) {
            return;
        }
        C7914po c7914po = (C7914po) weakReference.get();
        if (c7914po.f55099r == null) {
            c7914po.f55099r = new C13330u31();
        }
        C7914po.m33427f(c7914po.f55099r, Boolean.TRUE);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((C7764no) ((C0495HS) this.f43167a.f57279b).f5795c).f53455a;
        if (weakReference.get() != null) {
            C7914po c7914po = (C7914po) weakReference.get();
            if (c7914po.f55098q == null) {
                c7914po.f55098q = new C13330u31();
            }
            C7914po.m33427f(c7914po.f55098q, charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAuthenticationSucceeded(android.hardware.fingerprint.FingerprintManager.AuthenticationResult r4) {
        /*
            r3 = this;
            android.hardware.fingerprint.FingerprintManager$CryptoObject r4 = r4.getCryptoObject()
            r0 = 0
            if (r4 != 0) goto L8
            goto L38
        L8:
            javax.crypto.Cipher r1 = r4.getCipher()
            if (r1 == 0) goto L18
            jU r1 = new jU
            javax.crypto.Cipher r4 = r4.getCipher()
            r1.<init>(r4)
            goto L39
        L18:
            java.security.Signature r1 = r4.getSignature()
            if (r1 == 0) goto L28
            jU r1 = new jU
            java.security.Signature r4 = r4.getSignature()
            r1.<init>(r4)
            goto L39
        L28:
            javax.crypto.Mac r1 = r4.getMac()
            if (r1 == 0) goto L38
            jU r1 = new jU
            javax.crypto.Mac r4 = r4.getMac()
            r1.<init>(r4)
            goto L39
        L38:
            r1 = r0
        L39:
            sr2 r4 = r3.f43167a
            r4.getClass()
            if (r1 != 0) goto L41
            goto L64
        L41:
            java.lang.Object r2 = r1.f50021c
            javax.crypto.Cipher r2 = (javax.crypto.Cipher) r2
            if (r2 == 0) goto L4d
            Ts r0 = new Ts
            r0.<init>(r2)
            goto L64
        L4d:
            java.lang.Object r2 = r1.f50020b
            java.security.Signature r2 = (java.security.Signature) r2
            if (r2 == 0) goto L59
            Ts r0 = new Ts
            r0.<init>(r2)
            goto L64
        L59:
            java.lang.Object r1 = r1.f50022d
            javax.crypto.Mac r1 = (javax.crypto.Mac) r1
            if (r1 == 0) goto L64
            Ts r0 = new Ts
            r0.<init>(r1)
        L64:
            jo r1 = new jo
            r2 = 2
            r1.<init>(r0, r2)
            java.lang.Object r4 = r4.f57279b
            HS r4 = (p000.C0495HS) r4
            java.lang.Object r4 = r4.f5795c
            no r4 = (p000.C7764no) r4
            r4.mo30117b(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10570d80.onAuthenticationSucceeded(android.hardware.fingerprint.FingerprintManager$AuthenticationResult):void");
    }
}
