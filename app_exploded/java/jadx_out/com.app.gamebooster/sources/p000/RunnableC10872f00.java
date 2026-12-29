package p000;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* renamed from: f00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC10872f00 extends AbstractC0842MZ implements Runnable {

    /* renamed from: a */
    public final WeakReference f44557a;

    public RunnableC10872f00(EditText editText) {
        this.f44557a = new WeakReference(editText);
    }

    @Override // p000.AbstractC0842MZ
    /* renamed from: b */
    public final void mo2574b() {
        Handler handler;
        EditText editText = (EditText) this.f44557a.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C11035g00.m29678a((EditText) this.f44557a.get(), 1);
    }
}
