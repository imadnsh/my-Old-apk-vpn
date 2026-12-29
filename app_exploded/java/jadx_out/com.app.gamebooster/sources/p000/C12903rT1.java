package p000;

import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* renamed from: rT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12903rT1 {

    /* renamed from: a */
    public final int f56171a;

    public /* synthetic */ C12903rT1(int i) {
        this.f56171a = i;
    }

    /* renamed from: a */
    public static final SharedObject m33828a(int i, C12722qK1 c12722qK1) {
        SharedObject sharedObject;
        C0473H9 c0473h9 = c12722qK1.f55448g;
        synchronized (c0473h9) {
            Pair pair = (Pair) ((LinkedHashMap) c0473h9.f5505d).get(new C12903rT1(i));
            sharedObject = pair != null ? (SharedObject) pair.f51157a : null;
        }
        return sharedObject;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12903rT1) {
            return this.f56171a == ((C12903rT1) obj).f56171a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56171a);
    }

    public final String toString() {
        return GD0.m2526h(this.f56171a, "SharedObjectId(value=", ")");
    }
}
