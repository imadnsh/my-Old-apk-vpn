package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function1;

/* renamed from: lt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11993lt1 implements Promise {

    /* renamed from: a */
    public final /* synthetic */ C10319bf0 f51924a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC11830kt1 f51925b;

    /* JADX WARN: Multi-variable type inference failed */
    public C11993lt1(Function1 function1, InterfaceC11830kt1 interfaceC11830kt1) {
        this.f51924a = (C10319bf0) function1;
        this.f51925b = interfaceC11830kt1;
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        this.f51925b.reject(str, str2, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [bf0, kotlin.jvm.functions.Function1] */
    @Override // com.facebook.react.bridge.Promise
    public final void resolve(Object obj) {
        this.f51924a.invoke(obj);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        this.f51925b.reject(str, null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, Throwable th) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        this.f51925b.reject(str, str2, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(Throwable th) {
        AbstractC10379bz0.m10865q(th, "throwable");
        this.f51925b.reject("UnknownCode", null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(Throwable th, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(th, "throwable");
        AbstractC10379bz0.m10865q(writableMap, "userInfo");
        this.f51925b.reject("UnknownCode", null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        AbstractC10379bz0.m10865q(writableMap, "userInfo");
        this.f51925b.reject(str, null, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, Throwable th, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        AbstractC10379bz0.m10865q(writableMap, "userInfo");
        this.f51925b.reject(str, null, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        AbstractC10379bz0.m10865q(writableMap, "userInfo");
        this.f51925b.reject(str, str2, null);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str, String str2, Throwable th, WritableMap writableMap) {
        if (str == null) {
            str = "UnknownCode";
        }
        this.f51925b.reject(str, str2, th);
    }

    @Override // com.facebook.react.bridge.Promise
    public final void reject(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f51925b.reject("UnknownCode", str, null);
    }
}
