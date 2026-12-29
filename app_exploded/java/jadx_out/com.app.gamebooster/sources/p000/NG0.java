package p000;

import com.oblador.keychain.KeychainModule;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NG0 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f10045f;

    /* renamed from: g */
    public final /* synthetic */ KeychainModule f10046g;

    /* renamed from: h */
    public int f10047h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NG0(KeychainModule keychainModule, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f10046g = keychainModule;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object decryptCredentials;
        this.f10045f = obj;
        this.f10047h |= Integer.MIN_VALUE;
        decryptCredentials = this.f10046g.decryptCredentials(null, null, null, null, this);
        return decryptCredentials;
    }
}
