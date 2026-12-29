package p000;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.permissions.PermissionsModule;
import java.util.ArrayList;

/* renamed from: kn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11812kn1 implements Callback {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f51139a;

    /* renamed from: b */
    public final /* synthetic */ WritableNativeMap f51140b;

    /* renamed from: c */
    public final /* synthetic */ PermissionsModule f51141c;

    /* renamed from: d */
    public final /* synthetic */ Promise f51142d;

    public C11812kn1(ArrayList arrayList, WritableNativeMap writableNativeMap, PermissionsModule permissionsModule, Promise promise) {
        this.f51139a = arrayList;
        this.f51140b = writableNativeMap;
        this.f51141c = permissionsModule;
        this.f51142d = promise;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        String str;
        String str2;
        String str3;
        AbstractC10379bz0.m10865q(objArr, "args");
        int i = 0;
        Object obj = objArr[0];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        Object obj2 = objArr[1];
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        InterfaceC10507cn1 interfaceC10507cn1 = (InterfaceC10507cn1) obj2;
        ArrayList arrayList = this.f51139a;
        int size = arrayList.size();
        while (true) {
            WritableNativeMap writableNativeMap = this.f51140b;
            if (i >= size) {
                this.f51142d.resolve(writableNativeMap);
                return;
            }
            Object obj3 = arrayList.get(i);
            AbstractC10379bz0.m10864p(obj3, "get(...)");
            String str4 = (String) obj3;
            int length = iArr.length;
            PermissionsModule permissionsModule = this.f51141c;
            if (length > i && iArr[i] == 0) {
                str3 = permissionsModule.GRANTED;
                writableNativeMap.putString(str4, str3);
            } else if (interfaceC10507cn1.shouldShowRequestPermissionRationale(str4)) {
                str2 = permissionsModule.DENIED;
                writableNativeMap.putString(str4, str2);
            } else {
                str = permissionsModule.NEVER_ASK_AGAIN;
                writableNativeMap.putString(str4, str);
            }
            i++;
        }
    }
}
