package p000;

import expo.modules.securestore.NullKeyException;
import expo.modules.securestore.SecureStoreOptions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PO1 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f11551f;

    /* renamed from: g */
    public int f11552g;

    /* renamed from: h */
    public /* synthetic */ Object[] f11553h;

    /* renamed from: i */
    public final /* synthetic */ SO1 f11554i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PO1(InterfaceC8489yF interfaceC8489yF, SO1 so1, int i) {
        super(3, interfaceC8489yF);
        this.f11551f = i;
        this.f11554i = so1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object[] objArr = (Object[]) obj2;
        InterfaceC8489yF interfaceC8489yF = (InterfaceC8489yF) obj3;
        switch (this.f11551f) {
            case 0:
                PO1 po1 = new PO1(interfaceC8489yF, this.f11554i, 0);
                po1.f11553h = objArr;
                return po1.invokeSuspend(Ti2.f14964a);
            default:
                PO1 po12 = new PO1(interfaceC8489yF, this.f11554i, 1);
                po12.f11553h = objArr;
                return po12.invokeSuspend(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        switch (this.f11551f) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.f11552g;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    Object[] objArr = this.f11553h;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[2];
                    String str = (String) obj3;
                    String str2 = (String) obj2;
                    if (str == null) {
                        throw new NullKeyException();
                    }
                    this.f11552g = 1;
                    if (this.f11554i.m6699o(str, str2, secureStoreOptions, false, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                return Ti2.f14964a;
            default:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                int i2 = this.f11552g;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    return obj;
                }
                AbstractC13426uh0.m34954S(obj);
                Object[] objArr2 = this.f11553h;
                Object obj4 = objArr2[0];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[1];
                this.f11552g = 1;
                Object m6688d = SO1.m6688d(this.f11554i, (String) obj4, secureStoreOptions2, this);
                return m6688d == enumC1281TG2 ? enumC1281TG2 : m6688d;
        }
    }
}
