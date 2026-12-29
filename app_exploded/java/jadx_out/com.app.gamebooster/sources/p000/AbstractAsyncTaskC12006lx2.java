package p000;

import android.os.AsyncTask;

/* renamed from: lx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractAsyncTaskC12006lx2 extends AsyncTask {

    /* renamed from: a */
    public C12555pI1 f51976a;

    /* renamed from: b */
    public final C11250hJ1 f51977b;

    public AbstractAsyncTaskC12006lx2(C11250hJ1 c11250hJ1) {
        this.f51977b = c11250hJ1;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        C12555pI1 c12555pI1 = this.f51976a;
        if (c12555pI1 != null) {
            c12555pI1.f54708d = null;
            c12555pI1.m33195d();
        }
    }
}
