package p000;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.securestore.AuthenticationException;
import expo.modules.securestore.DeleteException;
import expo.modules.securestore.NullKeyException;
import expo.modules.securestore.SecureStoreOptions;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OO1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f10876a;

    /* renamed from: b */
    public final /* synthetic */ SO1 f10877b;

    public /* synthetic */ OO1(SO1 so1, int i) {
        this.f10876a = i;
        this.f10877b = so1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        C11437iV1 c11437iV1;
        switch (this.f10876a) {
            case 0:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                Object obj2 = objArr[0];
                SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
                String str = (String) obj2;
                try {
                    this.f10877b.m6691f(str, secureStoreOptions);
                    return Ti2.f14964a;
                } catch (CodedException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new DeleteException(e2.getMessage(), str, secureStoreOptions.getKeychainService(), e2);
                }
            case 1:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                Object obj3 = objArr2[0];
                Object obj4 = objArr2[1];
                SecureStoreOptions secureStoreOptions2 = (SecureStoreOptions) objArr2[2];
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                if (str2 == null) {
                    throw new NullKeyException();
                }
                AbstractC13263th0.m34699T(C12505p00.f54523a, new MO1(this.f10877b, str2, str3, secureStoreOptions2, null));
                return Ti2.f14964a;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr3, "<destruct>");
                Object obj5 = objArr3[0];
                SecureStoreOptions secureStoreOptions3 = (SecureStoreOptions) objArr3[1];
                return (String) AbstractC13263th0.m34699T(C12505p00.f54523a, new NO1(this.f10877b, (String) obj5, secureStoreOptions3, null));
            default:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                try {
                    c11437iV1 = this.f10877b.f13856f;
                } catch (AuthenticationException unused) {
                    z = false;
                }
                if (c11437iV1 == null) {
                    AbstractC10379bz0.m10851d0("authenticationHelper");
                    throw null;
                }
                c11437iV1.m30297c();
                z = true;
                return Boolean.valueOf(z);
        }
    }
}
