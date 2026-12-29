package p000;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZD1 implements InputConnection {

    /* renamed from: a */
    public final Q22 f19103a;

    /* renamed from: b */
    public final boolean f19104b;

    /* renamed from: c */
    public int f19105c;

    /* renamed from: d */
    public B82 f19106d;

    /* renamed from: e */
    public int f19107e;

    /* renamed from: f */
    public boolean f19108f;

    /* renamed from: g */
    public final ArrayList f19109g = new ArrayList();

    /* renamed from: h */
    public boolean f19110h = true;

    public ZD1(B82 b82, Q22 q22, boolean z) {
        this.f19103a = q22;
        this.f19104b = z;
        this.f19106d = b82;
    }

    /* renamed from: a */
    public final void m8861a(InterfaceC6572fZ interfaceC6572fZ) {
        this.f19105c++;
        try {
            this.f19109g.add(interfaceC6572fZ);
        } finally {
            m8862b();
        }
    }

    /* renamed from: b */
    public final boolean m8862b() {
        int i = this.f19105c - 1;
        this.f19105c = i;
        if (i == 0) {
            ArrayList arrayList = this.f19109g;
            if (!arrayList.isEmpty()) {
                ((Q82) this.f19103a.f12171a).f12266e.invoke(AbstractC8207tz.m34826v1(arrayList));
                arrayList.clear();
            }
        }
        return this.f19105c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        this.f19105c++;
        return true;
    }

    /* renamed from: c */
    public final void m8863c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.f19110h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f19109g.clear();
        this.f19105c = 0;
        this.f19110h = false;
        ArrayList arrayList = ((Q82) this.f19103a.f12171a).f12270i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (AbstractC10379bz0.m10859k(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.f19110h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.f19110h;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f19110h;
        return z ? this.f19104b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.f19110h;
        if (z) {
            m8861a(new C0078BA(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        m8861a(new C1355UQ(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        m8861a(new C1418VQ(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m8862b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        m8861a(new C10733e80());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        B82 b82 = this.f19106d;
        return TextUtils.getCapsMode(b82.f882a.f59823b, C13512v92.m35091f(b82.f883b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.f19108f = z;
        if (z) {
            this.f19107e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return Y51.m8415V(this.f19106d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (C13512v92.m35088c(this.f19106d.f883b)) {
            return null;
        }
        return AbstractC13019s81.m34071N(this.f19106d).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return AbstractC13019s81.m34073P(this.f19106d, i).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return AbstractC13019s81.m34074Q(this.f19106d, i).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.f19110h;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    m8861a(new C10779eS1(0, this.f19106d.f882a.f59823b.length()));
                    break;
                case R.id.cut:
                    m8863c(277);
                    return false;
                case R.id.copy:
                    m8863c(278);
                    return false;
                case R.id.paste:
                    m8863c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.f19110h;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                    default:
                        AbstractC6925S.m30769z("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        break;
                }
                ((Q82) this.f19103a.f12171a).f12267f.invoke(new C9984Yr0(i2));
            }
            i2 = 1;
            ((Q82) this.f19103a.f12171a).f12267f.invoke(new C9984Yr0(i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f19110h;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestCursorUpdates(int r10) {
        /*
            r9 = this;
            boolean r0 = r9.f19110h
            if (r0 == 0) goto L77
            r0 = r10 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r3 = r10 & 2
            if (r3 == 0) goto L13
            r3 = r2
            goto L14
        L13:
            r3 = r1
        L14:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L4d
            r5 = r10 & 16
            if (r5 == 0) goto L20
            r5 = r2
            goto L21
        L20:
            r5 = r1
        L21:
            r6 = r10 & 8
            if (r6 == 0) goto L27
            r6 = r2
            goto L28
        L27:
            r6 = r1
        L28:
            r7 = r10 & 4
            if (r7 == 0) goto L2e
            r7 = r2
            goto L2f
        L2e:
            r7 = r1
        L2f:
            r8 = 34
            if (r4 < r8) goto L38
            r10 = r10 & 32
            if (r10 == 0) goto L38
            r1 = r2
        L38:
            if (r5 != 0) goto L4a
            if (r6 != 0) goto L4a
            if (r7 != 0) goto L4a
            if (r1 != 0) goto L4a
            if (r4 < r8) goto L47
            r10 = r2
            r1 = r10
        L44:
            r5 = r1
        L45:
            r6 = r5
            goto L50
        L47:
            r10 = r1
            r1 = r2
            goto L44
        L4a:
            r10 = r1
            r1 = r7
            goto L50
        L4d:
            r10 = r1
            r5 = r2
            goto L45
        L50:
            Q22 r4 = r9.f19103a
            java.lang.Object r4 = r4.f12171a
            Q82 r4 = (p000.Q82) r4
            aI r4 = r4.f12273l
            java.lang.Object r7 = r4.f19928c
            monitor-enter(r7)
            r4.f19931f = r5     // Catch: java.lang.Throwable -> L6f
            r4.f19932g = r6     // Catch: java.lang.Throwable -> L6f
            r4.f19933h = r1     // Catch: java.lang.Throwable -> L6f
            r4.f19934i = r10     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L71
            r4.f19930e = r2     // Catch: java.lang.Throwable -> L6f
            B82 r10 = r4.f19935j     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L71
            r4.m9237a()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r10 = move-exception
            goto L75
        L71:
            r4.f19929d = r3     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r7)
            return r2
        L75:
            monitor-exit(r7)
            throw r10
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZD1.requestCursorUpdates(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((Q82) this.f19103a.f12171a).f12271j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.f19110h;
        if (z) {
            m8861a(new C10289bS1(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.f19110h;
        if (z) {
            m8861a(new C10452cS1(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.f19110h;
        if (!z) {
            return z;
        }
        m8861a(new C10779eS1(i, i2));
        return true;
    }
}
