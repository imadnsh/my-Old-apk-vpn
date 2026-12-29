package p000;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.functions.Function1;

/* renamed from: gZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6636gZ implements TextWatcher {

    /* renamed from: a */
    public final /* synthetic */ YE1 f45649a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f45650b;

    public C6636gZ(YE1 ye1, C7507k0 c7507k0) {
        this.f45649a = ye1;
        this.f45650b = c7507k0;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf = String.valueOf(charSequence);
        YE1 ye1 = this.f45649a;
        if (valueOf.equals(ye1.f18428a)) {
            return;
        }
        ye1.f18428a = valueOf;
        this.f45650b.invoke(valueOf);
    }
}
