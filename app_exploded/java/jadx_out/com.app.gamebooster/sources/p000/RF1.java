package p000;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RF1 {

    /* renamed from: a */
    public final String f12970a;

    /* renamed from: b */
    public final Field f12971b;

    /* renamed from: c */
    public final String f12972c;

    /* renamed from: d */
    public final /* synthetic */ Method f12973d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC12607pf2 f12974e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC12607pf2 f12975f;

    /* renamed from: g */
    public final /* synthetic */ boolean f12976g;

    /* renamed from: h */
    public final /* synthetic */ boolean f12977h;

    public RF1(String str, Field field, Method method, AbstractC12607pf2 abstractC12607pf2, AbstractC12607pf2 abstractC12607pf22, boolean z, boolean z2) {
        this.f12973d = method;
        this.f12974e = abstractC12607pf2;
        this.f12975f = abstractC12607pf22;
        this.f12976g = z;
        this.f12977h = z2;
        this.f12970a = str;
        this.f12971b = field;
        this.f12972c = field.getName();
    }

    /* renamed from: a */
    public final void m6311a(HC0 hc0, Object obj) {
        Object obj2;
        Method method = this.f12973d;
        if (method != null) {
            try {
                obj2 = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new JsonIOException(AbstractC8323vk.m35203n("Accessor ", NF1.m4911d(method, false), " threw exception"), e.getCause());
            }
        } else {
            obj2 = this.f12971b.get(obj);
        }
        if (obj2 == obj) {
            return;
        }
        hc0.mo1834g(this.f12970a);
        this.f12974e.write(hc0, obj2);
    }
}
