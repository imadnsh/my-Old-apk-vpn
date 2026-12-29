package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Uc2 implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ Tc2 f15599a;

    public Uc2(Tc2 tc2) {
        this.f15599a = tc2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Method method;
        Tc2 tc2 = this.f15599a;
        AbstractC10379bz0.m10865q(componentName, "name");
        AbstractC10379bz0.m10865q(iBinder, "service");
        try {
            Class<?> cls = Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
            Tc2.f14846m.getClass();
            Method[] methods = cls.getMethods();
            AbstractC10379bz0.m10864p(methods, "getMethods(...)");
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && AbstractC10379bz0.m10859k(parameterTypes[0], IBinder.class)) {
                    break;
                } else {
                    i++;
                }
            }
            AbstractC10379bz0.m10862n(method);
            method.setAccessible(true);
            tc2.f14855g = method.invoke(null, iBinder);
            if (tc2.f14860l) {
                return;
            }
            new Thread(new RunnableC10740eA1(tc2, 25)).start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC10379bz0.m10865q(componentName, "name");
        Tc2.f14847n = -99;
        this.f15599a.f14855g = null;
    }
}
