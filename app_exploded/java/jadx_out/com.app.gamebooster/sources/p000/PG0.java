package p000;

import com.oblador.keychain.KeychainModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PG0 extends AbstractC0017AF {

    /* renamed from: f */
    public String f11457f;

    /* renamed from: g */
    public InterfaceC0388Fw f11458g;

    /* renamed from: h */
    public /* synthetic */ Object f11459h;

    /* renamed from: i */
    public final /* synthetic */ KeychainModule f11460i;

    /* renamed from: j */
    public int f11461j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PG0(KeychainModule keychainModule, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f11460i = keychainModule;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object migrateCipherStorage;
        this.f11459h = obj;
        this.f11461j |= Integer.MIN_VALUE;
        migrateCipherStorage = this.f11460i.migrateCipherStorage(null, null, null, null, null, this);
        return migrateCipherStorage;
    }
}
