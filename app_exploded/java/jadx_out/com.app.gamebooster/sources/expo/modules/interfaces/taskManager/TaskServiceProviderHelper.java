package expo.modules.interfaces.taskManager;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.B62;
import p000.C12101mb0;
import p000.F40;
import p000.InterfaceC9699Tj1;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LB62;", "getTaskServiceImpl", "(Landroid/content/Context;)LB62;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TaskServiceProviderHelper {
    static {
        new TaskServiceProviderHelper();
    }

    private TaskServiceProviderHelper() {
    }

    public final B62 getTaskServiceImpl(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Method method = F40.class.getMethod("getPackageList", null);
        if (method != null) {
            Object invoke = method.invoke(null, null);
            List list = invoke instanceof List ? (List) invoke : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof InterfaceC9699Tj1) {
                        arrayList.add(obj);
                    }
                }
                List m34819o1 = AbstractC8207tz.m34819o1(new C12101mb0(23), arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = m34819o1.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (AbstractC8207tz.m34797S0(arrayList2) != null) {
                    throw new ClassCastException();
                }
            }
        }
        return null;
    }
}
