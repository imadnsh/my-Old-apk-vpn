package p000;

import android.text.Editable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O00 extends Q92 {

    /* renamed from: a */
    public final /* synthetic */ Q00 f10592a;

    public O00(Q00 q00) {
        this.f10592a = q00;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f10592a.m5799b().mo3701a();
    }

    @Override // p000.Q92, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f10592a.m5799b().mo6154b();
    }
}
