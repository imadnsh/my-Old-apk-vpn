package p000;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: pz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12666pz1 implements TextWatcher {

    /* renamed from: a */
    public final /* synthetic */ C13155sz1 f55243a;

    public C12666pz1(C13155sz1 c13155sz1) {
        this.f55243a = c13155sz1;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        AbstractC10379bz0.m10865q(editable, "s");
        C13155sz1 c13155sz1 = this.f55243a;
        if (c13155sz1.f57473i || (copyOnWriteArrayList = c13155sz1.f57477m) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        AbstractC10379bz0.m10865q(charSequence, "s");
        C13155sz1 c13155sz1 = this.f55243a;
        if (c13155sz1.f57473i || (copyOnWriteArrayList = c13155sz1.f57477m) == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        AbstractC10379bz0.m10865q(charSequence, "s");
        QwertyKeyListener qwertyKeyListener = C13155sz1.f57456O;
        C13155sz1 c13155sz1 = this.f55243a;
        if (!c13155sz1.f57473i && (copyOnWriteArrayList = c13155sz1.f57477m) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((TextWatcher) it.next()).onTextChanged(charSequence, i, i2, i3);
            }
        }
        c13155sz1.m34528k();
        c13155sz1.m34525h();
    }
}
