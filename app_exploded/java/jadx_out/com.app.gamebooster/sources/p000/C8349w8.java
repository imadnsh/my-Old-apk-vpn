package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: w8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8349w8 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f59544f;

    /* renamed from: g */
    public final /* synthetic */ AndroidComposeView f59545g;

    /* renamed from: h */
    public int f59546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8349w8(AndroidComposeView androidComposeView, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f59545g = androidComposeView;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f59544f = obj;
        this.f59546h |= Integer.MIN_VALUE;
        this.f59545g.m9529H(null, this);
        return EnumC1281TG.f14601a;
    }
}
