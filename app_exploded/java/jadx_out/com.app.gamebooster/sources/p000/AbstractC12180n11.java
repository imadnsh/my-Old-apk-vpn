package p000;

import android.os.Bundle;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JavaScriptModuleObject;
import java.util.LinkedHashMap;

/* renamed from: n11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12180n11 {

    /* renamed from: a */
    public C12722qK1 f52875a;

    /* renamed from: b */
    public final C13497v42 f52876b = AbstractC13019s81.m34078U(new C6552fG(this, 15));

    /* renamed from: a */
    public abstract C12672q11 mo438a();

    /* renamed from: b */
    public final C6709hg m32571b() {
        C12722qK1 c12722qK1 = this.f52875a;
        C6709hg c6709hg = c12722qK1 != null ? (C6709hg) c12722qK1.f55443b.get() : null;
        if (c6709hg != null) {
            return c6709hg;
        }
        throw new IllegalArgumentException("You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes.");
    }

    /* renamed from: c */
    public final void m32572c(Bundle bundle, String str) {
        String[] strArr;
        LinkedHashMap linkedHashMap;
        InterfaceC11367i20 interfaceC11367i20 = (InterfaceC11367i20) this.f52876b.getValue();
        if (interfaceC11367i20 != null) {
            C13650w11 c13650w11 = ((C13850xE0) interfaceC11367i20).f60236a;
            C13316ty2 c13316ty2 = c13650w11.f59470b.f55270g;
            if (c13316ty2 == null || (strArr = (String[]) c13316ty2.f58126a) == null || !AbstractC7626li.m32285d0(strArr, str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("Unsupported event: ", str, ".").toString());
            }
            if (bundle != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str2 : bundle.keySet()) {
                    linkedHashMap.put(str2, Y81.m8445p(2, bundle.get(str2)));
                }
            } else {
                linkedHashMap = null;
            }
            C12722qK1 c12722qK1 = c13650w11.f59469a.f52875a;
            if (c12722qK1 == null) {
                throw new IllegalArgumentException("The module wasn't created! You can't access the runtime context.");
            }
            JavaScriptModuleObject javaScriptModuleObject = c13650w11.f59471c ? (JavaScriptModuleObject) c13650w11.f59472d.getValue() : null;
            if (javaScriptModuleObject == null) {
                return;
            }
            try {
                JNIUtils.emitEvent(javaScriptModuleObject, c12722qK1.m33519a(), str, linkedHashMap);
            } catch (Exception e) {
                if (javaScriptModuleObject.m29247a()) {
                    throw e;
                }
            }
        }
    }
}
