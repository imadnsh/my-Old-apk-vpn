package p000;

import android.content.ClipDescription;
import android.content.ClipboardManager;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: ly */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7645ly {

    /* renamed from: a */
    public boolean f51978a = true;

    /* renamed from: b */
    public long f51979b = -1;

    /* renamed from: c */
    public final ClipboardManagerOnPrimaryClipChangedListenerC7577ky f51980c;

    /* renamed from: d */
    public final ClipboardManager f51981d;

    /* JADX WARN: Type inference failed for: r0v2, types: [ky] */
    public C7645ly(final C8071ry c8071ry) {
        Object m34972o;
        this.f51980c = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: ky
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public final void onPrimaryClipChanged() {
                ClipDescription primaryClipDescription;
                C8071ry c8071ry2 = C8071ry.this;
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) c8071ry2.m32571b().f46451b.f55442a.get();
                if (reactApplicationContext != null ? reactApplicationContext.hasActiveReactInstance() : false) {
                    C7645ly c7645ly = this;
                    ClipboardManager clipboardManager = c7645ly.f51981d;
                    if (!c7645ly.f51978a) {
                        clipboardManager = null;
                    }
                    if (clipboardManager == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null || c7645ly.f51979b == primaryClipDescription.getTimestamp()) {
                        return;
                    }
                    c7645ly.f51979b = primaryClipDescription.getTimestamp();
                    EnumC6681hF enumC6681hF = EnumC6681hF.f46190b;
                    String str = AbstractC8137sy.f57397a;
                    if (!(primaryClipDescription.hasMimeType("text/plain") || primaryClipDescription.hasMimeType("text/html"))) {
                        enumC6681hF = null;
                    }
                    EnumC6681hF enumC6681hF2 = EnumC6681hF.f46191c;
                    if (!primaryClipDescription.hasMimeType("text/html")) {
                        enumC6681hF2 = null;
                    }
                    List m32302u0 = AbstractC7626li.m32302u0(new EnumC6681hF[]{enumC6681hF, enumC6681hF2, primaryClipDescription.hasMimeType("image/*") ? EnumC6681hF.f46192d : null});
                    ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m32302u0, 10));
                    Iterator it = m32302u0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((EnumC6681hF) it.next()).f46194a);
                    }
                    c8071ry2.m32572c(C10987fk0.m29569i(new Pair("contentTypes", arrayList)), "onClipboardChanged");
                }
            }
        };
        try {
            m34972o = c8071ry.m34043e();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        this.f51981d = (ClipboardManager) (m34972o instanceof C11411iI1 ? null : m34972o);
    }
}
