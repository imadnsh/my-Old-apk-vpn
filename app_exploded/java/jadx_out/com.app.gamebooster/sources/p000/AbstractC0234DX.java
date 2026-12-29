package p000;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: DX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0234DX {

    /* renamed from: a */
    public static final Field f2716a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        f2716a = field;
    }
}
