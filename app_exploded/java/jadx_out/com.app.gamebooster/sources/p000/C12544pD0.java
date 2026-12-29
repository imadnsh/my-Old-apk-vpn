package p000;

import java.lang.reflect.Field;

/* renamed from: pD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12544pD0 extends IK1 {

    /* renamed from: f */
    public final Field f54641f;

    public C12544pD0(Field field) {
        AbstractC10379bz0.m10865q(field, "field");
        this.f54641f = field;
    }

    @Override // p000.IK1
    /* renamed from: Q */
    public final String mo3505Q() {
        StringBuilder sb = new StringBuilder();
        Field field = this.f54641f;
        String name = field.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        sb.append(JC0.m3754a(name));
        sb.append("()");
        Class<?> type = field.getType();
        AbstractC10379bz0.m10864p(type, "getType(...)");
        sb.append(AbstractC10426cF1.m11012b(type));
        return sb.toString();
    }
}
