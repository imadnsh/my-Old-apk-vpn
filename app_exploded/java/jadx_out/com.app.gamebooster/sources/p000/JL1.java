package p000;

import android.app.Application;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class JL1 {

    /* renamed from: a */
    public static final List f7061a = Uv2.m7484S(Application.class, C13865xL1.class);

    /* renamed from: b */
    public static final List f7062b = Uv2.m7483R(C13865xL1.class);

    /* renamed from: a */
    public static final Constructor m3788a(Class cls, List list) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        AbstractC10379bz0.m10865q(list, InAppPurchaseMetaData.KEY_SIGNATURE);
        C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getConstructors());
        while (m33297y.hasNext()) {
            Constructor constructor = (Constructor) m33297y.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC10379bz0.m10864p(parameterTypes, "getParameterTypes(...)");
            List m32278P0 = AbstractC7626li.m32278P0(parameterTypes);
            if (list.equals(m32278P0)) {
                return constructor;
            }
            if (list.size() == m32278P0.size() && m32278P0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final AbstractC12305no2 m3789b(Class cls, Constructor constructor, Object... objArr) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        try {
            return (AbstractC12305no2) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Failed to access "), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(AbstractC9327Mm1.m4811r("A ", " cannot be instantiated.", cls), e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "An exception happened in constructor of "), e3.getCause());
        }
    }
}
