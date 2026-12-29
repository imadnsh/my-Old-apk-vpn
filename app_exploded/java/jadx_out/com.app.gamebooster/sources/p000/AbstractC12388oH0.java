package p000;

/* renamed from: oH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12388oH0 extends AbstractC13693wH0 {
    /* renamed from: a */
    public abstract Object mo29760a();

    public final String toString() {
        String obj;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('(');
        if (this instanceof C12878rH0) {
            obj = "\"" + ((Object) ((C12878rH0) this).f56041a) + '\"';
        } else {
            obj = mo29760a().toString();
        }
        return GD0.m2531m(sb, obj, ')');
    }
}
