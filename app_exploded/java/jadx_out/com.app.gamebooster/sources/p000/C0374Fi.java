package p000;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import java.io.Serializable;

/* renamed from: Fi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0374Fi implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f4484a = 1;

    /* renamed from: b */
    public final /* synthetic */ String f4485b;

    /* renamed from: c */
    public final /* synthetic */ Object f4486c;

    /* renamed from: d */
    public final /* synthetic */ Object f4487d;

    /* renamed from: e */
    public final /* synthetic */ Serializable f4488e;

    /* renamed from: f */
    public final /* synthetic */ Object f4489f;

    public /* synthetic */ C0374Fi(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        this.f4486c = handleInvocationsFromAdViewer;
        this.f4485b = str;
        this.f4487d = str2;
        this.f4488e = str3;
        this.f4489f = adObject;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        CodedException unexpectedException;
        CodedException codedException;
        ExposedFunction invoke$lambda$0;
        switch (this.f4484a) {
            case 0:
                PromiseImpl promiseImpl = (PromiseImpl) this.f4486c;
                C0574Ii c0574Ii = (C0574Ii) this.f4487d;
                String str = this.f4485b;
                try {
                    c0574Ii.mo3655g((Object[]) this.f4488e, promiseImpl, (C6709hg) this.f4489f);
                    return Ti2.f14964a;
                } catch (Throwable th) {
                    try {
                        throw new FunctionCallException(c0574Ii.f46419a, str, !(th instanceof CodedException) ? th instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) th).mo29222a(), ((expo.modules.core.errors.CodedException) th).getMessage(), ((expo.modules.core.errors.CodedException) th).getCause()) : new UnexpectedException(th) : (CodedException) th);
                    } catch (Throwable th2) {
                        if (promiseImpl.f44523a) {
                            throw th2;
                        }
                        if (th2 instanceof CodedException) {
                            codedException = (CodedException) th2;
                        } else {
                            if (th2 instanceof expo.modules.core.errors.CodedException) {
                                expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th2;
                                unexpectedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
                            } else {
                                unexpectedException = new UnexpectedException(th2);
                            }
                            codedException = unexpectedException;
                        }
                        promiseImpl.mo8870f(codedException);
                    }
                }
            default:
                invoke$lambda$0 = HandleInvocationsFromAdViewer.invoke$lambda$0((HandleInvocationsFromAdViewer) this.f4486c, this.f4485b, (String) this.f4487d, (String) this.f4488e, (AdObject) this.f4489f);
                return invoke$lambda$0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0374Fi(PromiseImpl promiseImpl, C0574Ii c0574Ii, String str, Object[] objArr, C6709hg c6709hg) {
        this.f4486c = promiseImpl;
        this.f4487d = c0574Ii;
        this.f4485b = str;
        this.f4488e = objArr;
        this.f4489f = c6709hg;
    }
}
