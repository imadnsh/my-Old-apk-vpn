package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Iterator;

/* renamed from: Fm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0378Fm implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ Iterator f4510a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0515Hm f4511b;

    /* renamed from: c */
    public final /* synthetic */ ReactApplicationContext f4512c;

    public C0378Fm(Iterator it, AbstractC0515Hm abstractC0515Hm, ReactApplicationContext reactApplicationContext) {
        this.f4510a = it;
        this.f4511b = abstractC0515Hm;
        this.f4512c = reactApplicationContext;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0449Gm(this.f4510a, this.f4511b, this.f4512c);
    }
}
