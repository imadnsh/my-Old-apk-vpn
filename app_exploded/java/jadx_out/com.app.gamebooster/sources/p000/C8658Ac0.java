package p000;

import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;

/* renamed from: Ac0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8658Ac0 {

    /* renamed from: a */
    public final ArrayList f366a = new ArrayList(2);

    /* renamed from: a */
    public final void m227a(String str, Throwable th, Q71 q71) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m227a(str, th, q71);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onFailure", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m228b(String str, Object obj, Q71 q71) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m228b(str, obj, q71);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* renamed from: c */
    public final void m229c(String str) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m229c(str);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* renamed from: d */
    public final void m230d(Object obj, String str) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m230d(obj, str);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* renamed from: e */
    public final void m231e(Q71 q71, String str) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m231e(q71, str);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onRelease", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* renamed from: f */
    public final void m232f(String str, Object obj, Q71 q71) {
        AbstractC10379bz0.m10865q(str, "id");
        ArrayList arrayList = this.f366a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                try {
                    ((C8658Ac0) arrayList.get(i)).m232f(str, obj, q71);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("FwdControllerListener2", "InternalListener exception in onSubmit", e);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }
}
