package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.permissions.PermissionsModule;

/* renamed from: ln1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11975ln1 implements Callback {

    /* renamed from: a */
    public final /* synthetic */ Promise f51829a;

    /* renamed from: b */
    public final /* synthetic */ PermissionsModule f51830b;

    /* renamed from: c */
    public final /* synthetic */ String f51831c;

    public C11975ln1(Promise promise, PermissionsModule permissionsModule, String str) {
        this.f51829a = promise;
        this.f51830b = permissionsModule;
        this.f51831c = str;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        String str;
        String str2;
        String str3;
        AbstractC10379bz0.m10865q(objArr, "args");
        Object obj = objArr[0];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        int length = iArr.length;
        PermissionsModule permissionsModule = this.f51830b;
        Promise promise = this.f51829a;
        if (length != 0 && iArr[0] == 0) {
            str3 = permissionsModule.GRANTED;
            promise.resolve(str3);
            return;
        }
        Object obj2 = objArr[1];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        if (((InterfaceC10507cn1) obj2).shouldShowRequestPermissionRationale(this.f51831c)) {
            str2 = permissionsModule.DENIED;
            promise.resolve(str2);
        } else {
            str = permissionsModule.NEVER_ASK_AGAIN;
            promise.resolve(str);
        }
    }
}
