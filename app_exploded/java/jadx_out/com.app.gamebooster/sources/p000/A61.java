package p000;

import expo.modules.fetch.NativeResponse;
import okio.BufferedSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A61 extends AbstractC0017AF {

    /* renamed from: f */
    public BufferedSource f69f;

    /* renamed from: g */
    public /* synthetic */ Object f70g;

    /* renamed from: h */
    public final /* synthetic */ NativeResponse f71h;

    /* renamed from: i */
    public int f72i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A61(NativeResponse nativeResponse, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f71h = nativeResponse;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f70g = obj;
        this.f72i |= Integer.MIN_VALUE;
        return NativeResponse.m29226c(this.f71h, null, this);
    }
}
