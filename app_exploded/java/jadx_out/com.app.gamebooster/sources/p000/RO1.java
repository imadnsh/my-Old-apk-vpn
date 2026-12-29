package p000;

import android.content.SharedPreferences;
import expo.modules.securestore.SecureStoreOptions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RO1 extends AbstractC0017AF {

    /* renamed from: f */
    public String f13088f;

    /* renamed from: g */
    public String f13089g;

    /* renamed from: h */
    public SecureStoreOptions f13090h;

    /* renamed from: i */
    public String f13091i;

    /* renamed from: j */
    public SharedPreferences f13092j;

    /* renamed from: k */
    public boolean f13093k;

    /* renamed from: l */
    public /* synthetic */ Object f13094l;

    /* renamed from: m */
    public final /* synthetic */ SO1 f13095m;

    /* renamed from: n */
    public int f13096n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RO1(SO1 so1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f13095m = so1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f13094l = obj;
        this.f13096n |= Integer.MIN_VALUE;
        return this.f13095m.m6699o(null, null, null, false, this);
    }
}
