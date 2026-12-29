package p000;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.NoPermissionException;
import expo.modules.clipboard.PasteFailureException;
import expo.modules.kotlin.exception.CodedException;
import java.io.File;

/* renamed from: py */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7928py extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f55233f;

    /* renamed from: g */
    public int f55234g;

    /* renamed from: h */
    public /* synthetic */ Object[] f55235h;

    /* renamed from: i */
    public final /* synthetic */ C8071ry f55236i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7928py(InterfaceC8489yF interfaceC8489yF, C8071ry c8071ry, int i) {
        super(3, interfaceC8489yF);
        this.f55233f = i;
        this.f55236i = c8071ry;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object[] objArr = (Object[]) obj2;
        InterfaceC8489yF interfaceC8489yF = (InterfaceC8489yF) obj3;
        switch (this.f55233f) {
            case 0:
                C7928py c7928py = new C7928py(interfaceC8489yF, this.f55236i, 0);
                c7928py.f55235h = objArr;
                return c7928py.invokeSuspend(Ti2.f14964a);
            default:
                C7928py c7928py2 = new C7928py(interfaceC8489yF, this.f55236i, 1);
                c7928py2.f55235h = objArr;
                return c7928py2.invokeSuspend(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ClipData.Item m34042d;
        switch (this.f55233f) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.f55234g;
                try {
                    if (i == 0) {
                        AbstractC13426uh0.m34954S(obj);
                        GetImageOptions getImageOptions = (GetImageOptions) this.f55235h[0];
                        C8071ry c8071ry = this.f55236i;
                        ClipboardManager m34043e = c8071ry.m34043e();
                        ClipDescription primaryClipDescription = c8071ry.m34043e().getPrimaryClipDescription();
                        if (!(primaryClipDescription != null ? primaryClipDescription.hasMimeType("image/*") : false)) {
                            m34043e = null;
                        }
                        Uri uri = (m34043e == null || (m34042d = C8071ry.m34042d(c8071ry, m34043e)) == null) ? null : m34042d.getUri();
                        if (uri == null) {
                            return null;
                        }
                        ReactApplicationContext m34044f = c8071ry.m34044f();
                        this.f55234g = 1;
                        obj = IK1.m3483h0(m34044f, uri, getImageOptions, this);
                        if (obj == enumC1281TG) {
                            return enumC1281TG;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                    }
                    return ((C9282Lr0) obj).m4557a();
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (th instanceof CodedException) {
                        throw th;
                    }
                    throw (th instanceof SecurityException ? new NoPermissionException("App has no permission to read this clipboard item", th) : new PasteFailureException("Failed to get image from clipboard", th));
                }
            default:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                int i2 = this.f55234g;
                C8071ry c8071ry2 = this.f55236i;
                try {
                    if (i2 == 0) {
                        AbstractC13426uh0.m34954S(obj);
                        String str = (String) this.f55235h[0];
                        ReactApplicationContext m34044f2 = c8071ry2.m34044f();
                        File file = (File) c8071ry2.f56596c.getValue();
                        this.f55234g = 1;
                        obj = IK1.m3471T(m34044f2, str, file, this);
                        if (obj == enumC1281TG2) {
                            return enumC1281TG2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                    }
                    c8071ry2.m34043e().setPrimaryClip((ClipData) obj);
                    return Ti2.f14964a;
                } finally {
                }
        }
    }
}
