package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: qB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12702qB1 {

    /* renamed from: a */
    public List f55388a;

    /* renamed from: b */
    public ReactApplicationContext f55389b;

    /* renamed from: a */
    public final DefaultTurboModuleManagerDelegate m33500a() {
        ReactApplicationContext reactApplicationContext = this.f55389b;
        if (reactApplicationContext == null) {
            throw new IllegalArgumentException("The ReactApplicationContext must be provided to create ReactPackageTurboModuleManagerDelegate");
        }
        List list = this.f55388a;
        if (list == null) {
            throw new IllegalArgumentException("A set of ReactPackages must be provided to create ReactPackageTurboModuleManagerDelegate");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C7957qQ) this).f55510c.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0((Iterable) ((Function1) it.next()).invoke(reactApplicationContext), arrayList);
        }
        return new DefaultTurboModuleManagerDelegate(reactApplicationContext, list, arrayList, null);
    }
}
