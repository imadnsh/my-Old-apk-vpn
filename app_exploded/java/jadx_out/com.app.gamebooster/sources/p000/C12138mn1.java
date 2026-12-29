package p000;

import android.content.Context;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: mn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12138mn1 implements InterfaceC13314ty0 {

    /* renamed from: a */
    public final Context f52751a;

    public C12138mn1(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f52751a = context;
        new LinkedList();
    }

    @Override // p000.InterfaceC13314ty0
    /* renamed from: a */
    public final List mo4162a() {
        return Uv2.m7483R(C12138mn1.class);
    }

    @Override // p000.InterfaceC13314ty0
    /* renamed from: b */
    public final void mo32538b(E11 e11) {
        HashMap hashMap = e11.f3098a;
        if (((Kh2) hashMap.get(Kh2.class)) == null) {
            throw new IllegalStateException("Couldn't find implementation for ActivityProvider.");
        }
        Kh2 kh2 = (Kh2) hashMap.get(Kh2.class);
        kh2.getClass();
        WeakReference weakReference = new WeakReference(this);
        WeakHashMap weakHashMap = kh2.f8120b;
        weakHashMap.put(this, new C9510Px0(weakReference, 2));
        kh2.f8119a.addLifecycleEventListener((LifecycleEventListener) weakHashMap.get(this));
        AbstractC10379bz0.m10864p(this.f52751a.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0), "getSharedPreferences(...)");
    }
}
