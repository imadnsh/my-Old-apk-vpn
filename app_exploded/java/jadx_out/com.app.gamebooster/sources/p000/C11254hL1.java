package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.IVoIPTestListener;
import com.speedchecker.android.sdk.Public.VoIPCallTaskResult;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: hL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11254hL1 implements Un2, Aw2, OnCompleteListener {

    /* renamed from: a */
    public Object f46234a;

    /* renamed from: b */
    public Object f46235b;

    public C11254hL1(int i) {
        switch (i) {
            case 4:
                this.f46234a = new C10900f91();
                this.f46235b = new YU0(16);
                break;
            default:
                this.f46234a = new XU0(1000L);
                this.f46235b = AbstractC10075a61.m9133D0(10, new C14084yj1(3));
                break;
        }
    }

    @Override // p000.Un2
    /* renamed from: R */
    public void mo9R(View view, String str, Object obj) {
        Object[] objArr;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(str, "propName");
        Xn2 xn2 = (Xn2) this.f46235b;
        ViewManager viewManager = (ViewManager) this.f46234a;
        xn2.getClass();
        AbstractC11979lo2 abstractC11979lo2 = (AbstractC11979lo2) xn2.f18000a.get(str);
        if (abstractC11979lo2 != null) {
            String str2 = abstractC11979lo2.f51849a;
            Integer num = abstractC11979lo2.f51852d;
            try {
                if (num == null) {
                    objArr = (Object[]) AbstractC11979lo2.f51845e.get();
                    objArr[0] = view;
                    objArr[1] = abstractC11979lo2.mo29842a(view.getContext(), obj);
                } else {
                    Object[] objArr2 = (Object[]) AbstractC11979lo2.f51846f.get();
                    objArr2[0] = view;
                    objArr2[1] = num;
                    objArr2[2] = abstractC11979lo2.mo29842a(view.getContext(), obj);
                    objArr = objArr2;
                }
                abstractC11979lo2.f51851c.invoke(viewManager, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                AbstractC13498v50.m35060f(ViewManager.class, "Error while updating prop " + str2, th);
                StringBuilder m4597n = AbstractC0804Lz.m4597n("Error while updating property '", str2, "' of a view managed by: ");
                m4597n.append(viewManager.getName());
                throw new JSApplicationIllegalArgumentException(m4597n.toString(), th);
            }
        }
    }

    @Override // p000.Un2
    /* renamed from: Y */
    public void mo6D(View view, String str, ReadableArray readableArray) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(str, "commandName");
        AbstractC10379bz0.m10865q(readableArray, "args");
    }

    @Override // p000.Aw2
    /* renamed from: a */
    public void mo392a(int i) {
        EDebug.m27038l("VoIPActivity::startVoIPTest(): progress: " + i);
        IVoIPTestListener iVoIPTestListener = ((RunnableC13310tw2) this.f46235b).f58089g;
        if (iVoIPTestListener != null) {
            iVoIPTestListener.onProgress(i);
        }
    }

    /* renamed from: b */
    public void m30039b() {
        int[] iArr = (int[]) this.f46234a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f46235b = null;
    }

    /* renamed from: c */
    public void m30040c(int i) {
        int[] iArr = (int[]) this.f46234a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.f46234a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f46234a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f46234a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* renamed from: d */
    public String m30041d(KF0 kf0) {
        String str;
        synchronized (((XU0) this.f46234a)) {
            str = (String) ((XU0) this.f46234a).m8214c(kf0);
        }
        if (str == null) {
            C11091gL1 c11091gL1 = (C11091gL1) ((C7473jU) this.f46235b).mo3940b();
            try {
                kf0.updateDiskCacheKey(c11091gL1.f45550a);
                byte[] digest = c11091gL1.f45550a.digest();
                char[] cArr = AbstractC10992fl2.f45182b;
                synchronized (cArr) {
                    for (int i = 0; i < digest.length; i++) {
                        byte b = digest[i];
                        int i2 = i * 2;
                        char[] cArr2 = AbstractC10992fl2.f45181a;
                        cArr[i2] = cArr2[(b & 255) >>> 4];
                        cArr[i2 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                ((C7473jU) this.f46235b).mo3939a(c11091gL1);
            }
        }
        synchronized (((XU0) this.f46234a)) {
            ((XU0) this.f46234a).m8216f(kf0, str);
        }
        return str;
    }

    /* renamed from: e */
    public void m30042e(int i, int i2) {
        int[] iArr = (int[]) this.f46234a;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        m30040c(i3);
        int[] iArr2 = (int[]) this.f46234a;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.f46234a, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.f46235b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C13241tZ1 c13241tZ1 = (C13241tZ1) ((ArrayList) this.f46235b).get(size);
            int i4 = c13241tZ1.f57808a;
            if (i4 >= i) {
                c13241tZ1.f57808a = i4 + i2;
            }
        }
    }

    /* renamed from: f */
    public void m30043f(int i, int i2) {
        int[] iArr = (int[]) this.f46234a;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        m30040c(i3);
        int[] iArr2 = (int[]) this.f46234a;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.f46234a;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f46235b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C13241tZ1 c13241tZ1 = (C13241tZ1) ((ArrayList) this.f46235b).get(size);
            int i4 = c13241tZ1.f57808a;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.f46235b).remove(size);
                } else {
                    c13241tZ1.f57808a = i4 - i2;
                }
            }
        }
    }

    /* renamed from: g */
    public void m30044g(RZ1 rz1, int i) {
        AbstractC10379bz0.m10865q(rz1, "workSpecId");
        ((InterfaceC13503v62) this.f46235b).m35079a(new T02((C12971rs1) this.f46234a, rz1, false, i));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C13358uC2 c13358uC2 = (C13358uC2) this.f46234a;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f46235b;
        synchronized (c13358uC2.f58289f) {
            c13358uC2.f58288e.remove(taskCompletionSource);
        }
    }

    @Override // p000.Aw2
    /* renamed from: a */
    public void mo393a(VoIPCallTaskResult voIPCallTaskResult) {
        ((VoIPCallTaskResult[]) this.f46234a)[0] = voIPCallTaskResult;
    }

    public C11254hL1(C12971rs1 c12971rs1, InterfaceC13503v62 interfaceC13503v62) {
        AbstractC10379bz0.m10865q(c12971rs1, "processor");
        AbstractC10379bz0.m10865q(interfaceC13503v62, "workTaskExecutor");
        this.f46234a = c12971rs1;
        this.f46235b = interfaceC13503v62;
    }
}
