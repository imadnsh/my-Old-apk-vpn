package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* renamed from: Wb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CallableC9843Wb0 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f17033a;

    /* renamed from: b */
    public final /* synthetic */ String f17034b;

    /* renamed from: c */
    public final /* synthetic */ Context f17035c;

    /* renamed from: d */
    public final /* synthetic */ int f17036d;

    /* renamed from: e */
    public final /* synthetic */ Object f17037e;

    public /* synthetic */ CallableC9843Wb0(String str, Context context, Object obj, int i, int i2) {
        this.f17033a = i2;
        this.f17034b = str;
        this.f17035c = context;
        this.f17037e = obj;
        this.f17036d = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f17033a) {
            case 0:
                Object[] objArr = {(C9681Tb0) this.f17037e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return AbstractC10005Zb0.m9016b(this.f17034b, this.f17035c, Collections.unmodifiableList(arrayList), this.f17036d);
            default:
                try {
                    return AbstractC10005Zb0.m9016b(this.f17034b, this.f17035c, (ArrayList) this.f17037e, this.f17036d);
                } catch (Throwable unused) {
                    return new C9951Yb0(-3);
                }
        }
    }
}
