package p000;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I21 extends Al2 {

    /* renamed from: a */
    public final ArrayList f6162a;

    /* renamed from: b */
    public final Map f6163b;

    public I21(ArrayList arrayList) {
        this.f6162a = arrayList;
        this.f6163b = AbstractC10949fW0.m29447t0(arrayList);
    }

    @Override // p000.Al2
    /* renamed from: a */
    public final boolean mo298a(C12352o41 c12352o41) {
        return this.f6163b.containsKey(c12352o41);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f6162a + ')';
    }
}
