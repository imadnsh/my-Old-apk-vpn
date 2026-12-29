package p000;

import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import expo.modules.securestore.AuthenticationException;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import kotlin.jvm.functions.Function2;

/* renamed from: kk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7554kk extends P32 implements Function2 {

    /* renamed from: f */
    public int f51090f;

    /* renamed from: g */
    public final /* synthetic */ C0495HS f51091g;

    /* renamed from: h */
    public final /* synthetic */ Cipher f51092h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7554kk(C0495HS c0495hs, Cipher cipher, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51091g = c0495hs;
        this.f51092h = cipher;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7554kk(this.f51091g, this.f51092h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7554kk) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f51090f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f51090f = 1;
            C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(this));
            C0495HS c0495hs = this.f51091g;
            C0941O5 c0941o5 = new C0941O5((FragmentActivity) c0495hs.f5793a, (Executor) c0495hs.f5794b, new C7628lk(c0495hs, c10112aL1));
            C7632lo c7632lo = (C7632lo) c0495hs.f5795c;
            C1320Ts c1320Ts = new C1320Ts(this.f51092h);
            if (c7632lo == null) {
                throw new IllegalArgumentException("PromptInfo cannot be null.");
            }
            int i2 = c7632lo.f51838f;
            if (i2 == 0) {
                i2 = 15;
            }
            if ((i2 & 255) == 255) {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            }
            if (Build.VERSION.SDK_INT < 30 && FB1.m2163m0(i2)) {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
            }
            c0941o5.m5159k(c7632lo, c1320Ts);
            obj = c10112aL1.m9239b();
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        C7493jo c7493jo = (C7493jo) obj;
        if (c7493jo != null) {
            return c7493jo;
        }
        throw new AuthenticationException("Couldn't get the authentication result");
    }
}
