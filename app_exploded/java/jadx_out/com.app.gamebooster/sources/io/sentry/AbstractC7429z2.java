package io.sentry;

import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.sentry.z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC7429z2 {

    /* renamed from: a */
    public final CopyOnWriteArraySet f49534a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public final CopyOnWriteArraySet f49535b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public String f49536c = null;

    /* renamed from: d */
    public String f49537d = null;

    /* renamed from: a */
    public void mo30656a(String str) {
        this.f49534a.add(str);
        this.f49535b.remove(str);
    }

    /* renamed from: b */
    public void mo30657b(boolean z) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f49535b;
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.f49534a;
        if (z) {
            copyOnWriteArraySet2.add("android.widget.ImageView");
            copyOnWriteArraySet.remove("android.widget.ImageView");
        } else {
            copyOnWriteArraySet.add("android.widget.ImageView");
            copyOnWriteArraySet2.remove("android.widget.ImageView");
        }
    }

    /* renamed from: c */
    public void mo30658c(boolean z) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f49535b;
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.f49534a;
        if (z) {
            copyOnWriteArraySet2.add("android.widget.TextView");
            copyOnWriteArraySet.remove("android.widget.TextView");
        } else {
            copyOnWriteArraySet.add("android.widget.TextView");
            copyOnWriteArraySet2.remove("android.widget.TextView");
        }
    }

    /* renamed from: d */
    public abstract void mo30659d();
}
