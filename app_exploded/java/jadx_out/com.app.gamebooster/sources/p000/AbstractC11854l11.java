package p000;

import java.lang.reflect.Field;
import java.util.List;

/* renamed from: l11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11854l11 implements InterfaceC10876f11 {
    public static final int $stable = 0;
    private C10537cx0 _inspectorValues;

    /* renamed from: c */
    public final C10537cx0 m32122c() {
        C10537cx0 c10537cx0 = this._inspectorValues;
        if (c10537cx0 != null) {
            return c10537cx0;
        }
        C10537cx0 c10537cx02 = new C10537cx0();
        c10537cx02.f42949a = IF1.f6249a.mo3768b(getClass()).mo8168i();
        inspectableProperties(c10537cx02);
        this._inspectorValues = c10537cx02;
        return c10537cx02;
    }

    public abstract AbstractC11039g11 create();

    public final InterfaceC12571pQ1 getInspectableElements() {
        return m32122c().f42951c;
    }

    public final String getNameFallback() {
        return m32122c().f42949a;
    }

    public final Object getValueOverride() {
        return m32122c().f42950b;
    }

    public void inspectableProperties(C10537cx0 c10537cx0) {
        List m32275M0 = AbstractC7626li.m32275M0(getClass().getDeclaredFields(), new C12101mb0(6));
        int size = m32275M0.size();
        for (int i = 0; i < size; i++) {
            Field field = (Field) m32275M0.get(i);
            if (!field.getDeclaringClass().isAssignableFrom(AbstractC11854l11.class)) {
                try {
                    field.setAccessible(true);
                    c10537cx0.f42951c.m33063c(field.get(this), field.getName());
                } catch (IllegalAccessException | SecurityException unused) {
                }
            }
        }
    }

    public abstract void update(AbstractC11039g11 abstractC11039g11);
}
