package p000;

import android.text.Editable;

/* renamed from: TZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1300TZ extends Editable.Factory {

    /* renamed from: a */
    public static final Object f14795a = new Object();

    /* renamed from: b */
    public static volatile C1300TZ f14796b;

    /* renamed from: c */
    public static Class f14797c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f14797c;
        return cls != null ? new SX1(cls, charSequence) : super.newEditable(charSequence);
    }
}
