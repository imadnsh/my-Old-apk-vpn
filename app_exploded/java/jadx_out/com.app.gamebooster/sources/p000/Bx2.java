package p000;

import android.os.AsyncTask;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Bx2 extends AsyncTask {

    /* renamed from: a */
    public C12555pI1 f1444a;

    /* renamed from: b */
    public final C11254hL1 f1445b;

    public Bx2(C11254hL1 c11254hL1) {
        this.f1445b = c11254hL1;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        C12555pI1 c12555pI1 = this.f1444a;
        if (c12555pI1 != null) {
            c12555pI1.f54708d = null;
            c12555pI1.m33195d();
        }
    }
}
