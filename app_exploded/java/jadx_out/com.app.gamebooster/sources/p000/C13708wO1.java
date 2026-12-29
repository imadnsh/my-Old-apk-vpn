package p000;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* renamed from: wO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13708wO1 implements TextWatcher {

    /* renamed from: a */
    public final /* synthetic */ C8359wI f59711a;

    public C13708wO1(C8359wI c8359wI) {
        this.f59711a = c8359wI;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C8359wI c8359wI = this.f59711a;
        Editable text = c8359wI.f5730p.getText();
        c8359wI.f5722b0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        c8359wI.m3095w(!isEmpty);
        int i4 = 8;
        if (c8359wI.f5720W && !c8359wI.f5713P && isEmpty) {
            c8359wI.f5735u.setVisibility(8);
            i4 = 0;
        }
        c8359wI.f5737w.setVisibility(i4);
        c8359wI.m3091s();
        c8359wI.m3094v();
        if (c8359wI.f5708K != null && !TextUtils.equals(charSequence, c8359wI.f5721a0)) {
            DO1 do1 = c8359wI.f5708K;
            String charSequence2 = charSequence.toString();
            C13545vO1 c13545vO1 = (C13545vO1) ((C0941O5) do1).f10640b;
            c13545vO1.m35133r(new C14059yb0(charSequence2, c13545vO1.f59044m, c13545vO1.getId(), 5, false));
        }
        c8359wI.f5721a0 = charSequence.toString();
    }
}
