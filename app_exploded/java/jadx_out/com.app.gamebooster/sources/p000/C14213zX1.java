package p000;

import android.app.UiModeManager;
import android.os.Build;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.media3.common.C1848C;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14213zX1 implements J00, InterfaceC7970qd, InterfaceC8000r3 {

    /* renamed from: a */
    public final Object f61867a;

    public /* synthetic */ C14213zX1(Object obj) {
        this.f61867a = obj;
    }

    /* renamed from: a */
    public JSONObject m36327a(View view) {
        int currentModeType;
        JSONObject m8087a = Wx2.m8087a(0, 0, 0, 0);
        UiModeManager uiModeManager = AbstractC11819kp2.f51176d;
        try {
            m8087a.put("noOutputDevice", Gx2.f5380a[AbstractC0804Lz.m4582A((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : Ks2.f8247a)] == 1);
            return m8087a;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with setting output device status", e);
            return m8087a;
        }
    }

    /* renamed from: b */
    public void m36328b(Exception exc) {
        C13177t62 c13177t62 = (C13177t62) this.f61867a;
        synchronized (c13177t62.f57551a) {
            try {
                if (c13177t62.f57552b) {
                    throw new IllegalStateException("Cannot set the error on a completed task.");
                }
                c13177t62.f57552b = true;
                c13177t62.f57555e = exc;
                c13177t62.f57551a.notifyAll();
                c13177t62.m34577e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC7970qd
    public InterfaceC11877l90 get(int i) {
        return ((C13347u90[]) this.f61867a)[i];
    }

    @Override // p000.J00
    /* renamed from: m */
    public boolean mo3362m(Object obj, File file, C8721Bg1 c8721Bg1) {
        InputStream inputStream = (InputStream) obj;
        C13210tK0 c13210tK0 = (C13210tK0) this.f61867a;
        byte[] bArr = (byte[]) c13210tK0.m34631f(byte[].class, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                fileOutputStream = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                c13210tK0.m34636k(bArr);
                return true;
            } catch (IOException e) {
                if (Log.isLoggable("StreamEncoder", 3)) {
                    Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                c13210tK0.m34636k(bArr);
                return false;
            }
        } catch (Throwable th) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            c13210tK0.m34636k(bArr);
            throw th;
        }
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        RQ1 rq1 = (RQ1) this.f61867a;
        int currentItem = ((Go2) view).getCurrentItem() - 1;
        Go2 go2 = (Go2) rq1.f13112d;
        if (go2.f5276r) {
            go2.m2794c(currentItem, true);
        }
        return true;
    }

    public /* synthetic */ C14213zX1(C7437iw c7437iw) {
        Dh2 dh2 = new Dh2(c7437iw);
        this.f61867a = C12703qB2.m33501a(new CY1(C12703qB2.m33501a(new C12555pI1(C12703qB2.m33501a(new C11250hJ1(dh2, C12703qB2.m33501a(new C13340u62(dh2)))), C12703qB2.m33501a(new Q22(dh2)), dh2, 18))));
    }

    public C14213zX1(int i) {
        switch (i) {
            case 3:
                this.f61867a = new SparseIntArray();
                break;
            default:
                this.f61867a = new C13177t62();
                break;
        }
    }

    public C14213zX1(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            C14051yX1 c14051yX1 = new C14051yX1(view, 28);
            c14051yX1.f61230d = view;
            this.f61867a = c14051yX1;
            return;
        }
        this.f61867a = new T41(view, 28);
    }

    public C14213zX1(WindowInsetsController windowInsetsController) {
        C14051yX1 c14051yX1 = new C14051yX1(null, 28);
        c14051yX1.f61231e = windowInsetsController;
        this.f61867a = c14051yX1;
    }

    public C14213zX1(AbstractC7902pd abstractC7902pd, float f, float f2) {
        int mo32239b = abstractC7902pd.mo32239b();
        C13347u90[] c13347u90Arr = new C13347u90[mo32239b];
        for (int i = 0; i < mo32239b; i++) {
            c13347u90Arr[i] = new C13347u90(f, f2, abstractC7902pd.mo32238a(i));
        }
        this.f61867a = c13347u90Arr;
    }
}
