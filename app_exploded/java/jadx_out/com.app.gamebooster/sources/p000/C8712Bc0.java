package p000;

import android.graphics.drawable.Animatable;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;

/* renamed from: Bc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8712Bc0 implements InterfaceC0545IF {

    /* renamed from: a */
    public final ArrayList f1174a = new ArrayList(2);

    @Override // p000.InterfaceC0545IF
    /* renamed from: a */
    public final void mo695a(Object obj, String str) {
        ArrayList arrayList = this.f1174a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) arrayList.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo695a(obj, str);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m696b(InterfaceC0545IF interfaceC0545IF) {
        this.f1174a.add(interfaceC0545IF);
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: c */
    public final synchronized void mo697c(String str, Throwable th) {
        int size = this.f1174a.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) this.f1174a.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo697c(str, th);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: d */
    public final synchronized void mo698d(String str) {
        int size = this.f1174a.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) this.f1174a.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo698d(str);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onRelease", e);
            }
        }
    }

    /* renamed from: e */
    public final synchronized void m699e(String str, Exception exc) {
        AbstractC6925S.m30752i("FdingControllerListener", str, exc);
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: j */
    public final synchronized void mo700j(String str, Object obj, Animatable animatable) {
        int size = this.f1174a.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) this.f1174a.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo700j(str, obj, animatable);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: l */
    public final synchronized void mo701l(Object obj, String str) {
        int size = this.f1174a.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) this.f1174a.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo701l(obj, str);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // p000.InterfaceC0545IF
    /* renamed from: p */
    public final void mo702p(String str, Throwable th) {
        ArrayList arrayList = this.f1174a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC0545IF interfaceC0545IF = (InterfaceC0545IF) arrayList.get(i);
                if (interfaceC0545IF != null) {
                    interfaceC0545IF.mo702p(str, th);
                }
            } catch (Exception e) {
                m699e("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }
}
