package p000;

import android.os.Trace;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: u11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13324u11 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ JNIDeallocator f58151a;

    /* renamed from: b */
    public final /* synthetic */ JSDecoratorsBridgingObject f58152b;

    /* renamed from: c */
    public final /* synthetic */ C13650w11 f58153c;

    /* renamed from: d */
    public final /* synthetic */ C6709hg f58154d;

    public C13324u11(JNIDeallocator jNIDeallocator, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, C13650w11 c13650w11, C6709hg c6709hg) {
        this.f58151a = jNIDeallocator;
        this.f58152b = jSDecoratorsBridgingObject;
        this.f58153c = c13650w11;
        this.f58154d = c6709hg;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2 = (String) obj;
        Tn2 tn2 = (Tn2) obj2;
        AbstractC10379bz0.m10865q(str2, "key");
        AbstractC10379bz0.m10865q(tn2, "definition");
        List list = tn2.f14992e;
        if (!list.isEmpty()) {
            JNIDeallocator jNIDeallocator = this.f58151a;
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = this.f58152b;
            C12672q11 c12672q11 = this.f58153c.f59470b;
            C6709hg c6709hg = this.f58154d;
            AbstractC13263th0.m34717h("[ExpoModulesCore] Attaching view prototype");
            try {
                JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(jNIDeallocator);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC6518em) it.next()).mo3654a(c6709hg, jSDecoratorsBridgingObject2, c12672q11.f55264a);
                }
                if (str2.hashCode() == 764185466 && str2.equals("DEFAULT_MODULE_VIEW")) {
                    str = c12672q11.f55264a;
                    jSDecoratorsBridgingObject.registerObject(str, jSDecoratorsBridgingObject2);
                    Trace.endSection();
                }
                str = c12672q11.f55264a + "_" + tn2.f14988a;
                jSDecoratorsBridgingObject.registerObject(str, jSDecoratorsBridgingObject2);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        return Ti2.f14964a;
    }
}
