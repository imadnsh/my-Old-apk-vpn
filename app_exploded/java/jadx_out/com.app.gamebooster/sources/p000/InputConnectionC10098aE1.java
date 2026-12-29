package p000;

import android.R;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: aE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class InputConnectionC10098aE1 implements InputConnection {

    /* renamed from: a */
    public final Ow2 f19895a;

    /* renamed from: b */
    public final boolean f19896b;

    /* renamed from: c */
    public final C10768eN0 f19897c;

    /* renamed from: d */
    public final C12694q82 f19898d;

    /* renamed from: e */
    public final Bn2 f19899e;

    /* renamed from: f */
    public int f19900f;

    /* renamed from: g */
    public B82 f19901g;

    /* renamed from: h */
    public int f19902h;

    /* renamed from: i */
    public boolean f19903i;

    /* renamed from: j */
    public final ArrayList f19904j = new ArrayList();

    /* renamed from: k */
    public boolean f19905k = true;

    public InputConnectionC10098aE1(B82 b82, Ow2 ow2, boolean z, C10768eN0 c10768eN0, C12694q82 c12694q82, Bn2 bn2) {
        this.f19895a = ow2;
        this.f19896b = z;
        this.f19897c = c10768eN0;
        this.f19898d = c12694q82;
        this.f19899e = bn2;
        this.f19901g = b82;
    }

    /* renamed from: a */
    public final void m9234a(InterfaceC6572fZ interfaceC6572fZ) {
        this.f19900f++;
        try {
            this.f19904j.add(interfaceC6572fZ);
        } finally {
            m9235b();
        }
    }

    /* renamed from: b */
    public final boolean m9235b() {
        int i = this.f19900f - 1;
        this.f19900f = i;
        if (i == 0) {
            ArrayList arrayList = this.f19904j;
            if (!arrayList.isEmpty()) {
                ((C10931fN0) this.f19895a.f11278a).f44933c.invoke(AbstractC8207tz.m34826v1(arrayList));
                arrayList.clear();
            }
        }
        return this.f19900f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        this.f19900f++;
        return true;
    }

    /* renamed from: c */
    public final void m9236c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.f19905k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f19904j.clear();
        this.f19900f = 0;
        this.f19905k = false;
        ArrayList arrayList = ((C10931fN0) this.f19895a.f11278a).f44940j;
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
        boolean z = this.f19905k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.f19905k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f19905k;
        return z ? this.f19896b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.f19905k;
        if (z) {
            m9234a(new C0078BA(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        m9234a(new C1355UQ(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        m9234a(new C1418VQ(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m9235b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        m9234a(new C10733e80());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        B82 b82 = this.f19901g;
        return TextUtils.getCapsMode(b82.f882a.f59823b, C13512v92.m35091f(b82.f883b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.f19903i = z;
        if (z) {
            this.f19902h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return AbstractC12776qh2.m33639h(this.f19901g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (C13512v92.m35088c(this.f19901g.f883b)) {
            return null;
        }
        return AbstractC13019s81.m34071N(this.f19901g).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return AbstractC13019s81.m34073P(this.f19901g, i).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return AbstractC13019s81.m34074Q(this.f19901g, i).f59823b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.f19905k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    m9234a(new C10779eS1(0, this.f19901g.f882a.f59823b.length()));
                    break;
                case R.id.cut:
                    m9236c(277);
                    return false;
                case R.id.copy:
                    m9236c(278);
                    return false;
                case R.id.paste:
                    m9236c(279);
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
        boolean z = this.f19905k;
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
                ((C10931fN0) this.f19895a.f11278a).f44934d.invoke(new C9984Yr0(i2));
            }
            i2 = 1;
            ((C10931fN0) this.f19895a.f11278a).f44934d.invoke(new C9984Yr0(i2));
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e2  */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r20, java.util.concurrent.Executor r21, java.util.function.IntConsumer r22) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.InputConnectionC10098aE1.performHandwritingGesture(android.view.inputmethod.HandwritingGesture, java.util.concurrent.Executor, java.util.function.IntConsumer):void");
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f19905k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        C10768eN0 c10768eN0;
        C8380wd c8380wd;
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity2;
        RectF deletionArea;
        int granularity3;
        RectF selectionArea;
        int granularity4;
        Z82 z82;
        if (Build.VERSION.SDK_INT >= 34 && (c10768eN0 = this.f19897c) != null && (c8380wd = c10768eN0.f44056j) != null) {
            C10901f92 m29106d = c10768eN0.m29106d();
            if (c8380wd.equals((m29106d == null || (z82 = m29106d.f44681a.f43865a) == null) ? null : z82.f19049a)) {
                boolean m33591p = AbstractC12771qg0.m33591p(previewableHandwritingGesture);
                C12694q82 c12694q82 = this.f19898d;
                if (m33591p) {
                    SelectGesture m34400p = AbstractC13106sj0.m34400p(previewableHandwritingGesture);
                    if (c12694q82 != null) {
                        selectionArea = m34400p.getSelectionArea();
                        C11403iE1 m10776O = AbstractC10369bv2.m10776O(selectionArea);
                        granularity4 = m34400p.getGranularity();
                        long m34332H = AbstractC13100sh0.m34332H(c10768eN0, m10776O, granularity4 != 1 ? 0 : 1);
                        C10768eN0 c10768eN02 = c12694q82.f55338d;
                        if (c10768eN02 != null) {
                            c10768eN02.m29108f(m34332H);
                        }
                        C10768eN0 c10768eN03 = c12694q82.f55338d;
                        if (c10768eN03 != null) {
                            c10768eN03.m29107e(C13512v92.f58875b);
                        }
                        if (!C13512v92.m35088c(m34332H)) {
                            c12694q82.m33497t(false);
                            c12694q82.m33494q(EnumC12453oj0.f54236a);
                        }
                    }
                } else if (AbstractC13106sj0.m34382B(previewableHandwritingGesture)) {
                    DeleteGesture m34394j = AbstractC13106sj0.m34394j(previewableHandwritingGesture);
                    if (c12694q82 != null) {
                        deletionArea = m34394j.getDeletionArea();
                        C11403iE1 m10776O2 = AbstractC10369bv2.m10776O(deletionArea);
                        granularity3 = m34394j.getGranularity();
                        long m34332H2 = AbstractC13100sh0.m34332H(c10768eN0, m10776O2, granularity3 != 1 ? 0 : 1);
                        C10768eN0 c10768eN04 = c12694q82.f55338d;
                        if (c10768eN04 != null) {
                            c10768eN04.m29107e(m34332H2);
                        }
                        C10768eN0 c10768eN05 = c12694q82.f55338d;
                        if (c10768eN05 != null) {
                            c10768eN05.m29108f(C13512v92.f58875b);
                        }
                        if (!C13512v92.m35088c(m34332H2)) {
                            c12694q82.m33497t(false);
                            c12694q82.m33494q(EnumC12453oj0.f54236a);
                        }
                    }
                } else if (AbstractC13106sj0.m34383C(previewableHandwritingGesture)) {
                    SelectRangeGesture m34401q = AbstractC13106sj0.m34401q(previewableHandwritingGesture);
                    if (c12694q82 != null) {
                        selectionStartArea = m34401q.getSelectionStartArea();
                        C11403iE1 m10776O3 = AbstractC10369bv2.m10776O(selectionStartArea);
                        selectionEndArea = m34401q.getSelectionEndArea();
                        C11403iE1 m10776O4 = AbstractC10369bv2.m10776O(selectionEndArea);
                        granularity2 = m34401q.getGranularity();
                        long m34361i = AbstractC13100sh0.m34361i(c10768eN0, m10776O3, m10776O4, granularity2 != 1 ? 0 : 1);
                        C10768eN0 c10768eN06 = c12694q82.f55338d;
                        if (c10768eN06 != null) {
                            c10768eN06.m29108f(m34361i);
                        }
                        C10768eN0 c10768eN07 = c12694q82.f55338d;
                        if (c10768eN07 != null) {
                            c10768eN07.m29107e(C13512v92.f58875b);
                        }
                        if (!C13512v92.m35088c(m34361i)) {
                            c12694q82.m33497t(false);
                            c12694q82.m33494q(EnumC12453oj0.f54236a);
                        }
                    }
                } else if (AbstractC13106sj0.m34384D(previewableHandwritingGesture)) {
                    DeleteRangeGesture m34395k = AbstractC13106sj0.m34395k(previewableHandwritingGesture);
                    if (c12694q82 != null) {
                        deletionStartArea = m34395k.getDeletionStartArea();
                        C11403iE1 m10776O5 = AbstractC10369bv2.m10776O(deletionStartArea);
                        deletionEndArea = m34395k.getDeletionEndArea();
                        C11403iE1 m10776O6 = AbstractC10369bv2.m10776O(deletionEndArea);
                        granularity = m34395k.getGranularity();
                        long m34361i2 = AbstractC13100sh0.m34361i(c10768eN0, m10776O5, m10776O6, granularity != 1 ? 0 : 1);
                        C10768eN0 c10768eN08 = c12694q82.f55338d;
                        if (c10768eN08 != null) {
                            c10768eN08.m29107e(m34361i2);
                        }
                        C10768eN0 c10768eN09 = c12694q82.f55338d;
                        if (c10768eN09 != null) {
                            c10768eN09.m29108f(C13512v92.f58875b);
                        }
                        if (!C13512v92.m35088c(m34361i2)) {
                            c12694q82.m33497t(false);
                            c12694q82.m33494q(EnumC12453oj0.f54236a);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new C1013PB(c12694q82, 1));
                }
                return true;
            }
        }
        return false;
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
            boolean r0 = r9.f19905k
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
            Ow2 r4 = r9.f19895a
            java.lang.Object r4 = r4.f11278a
            fN0 r4 = (p000.C10931fN0) r4
            ZM0 r4 = r4.f44943m
            java.lang.Object r7 = r4.f19210c
            monitor-enter(r7)
            r4.f19213f = r5     // Catch: java.lang.Throwable -> L6f
            r4.f19214g = r6     // Catch: java.lang.Throwable -> L6f
            r4.f19215h = r1     // Catch: java.lang.Throwable -> L6f
            r4.f19216i = r10     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L71
            r4.f19212e = r2     // Catch: java.lang.Throwable -> L6f
            B82 r10 = r4.f19217j     // Catch: java.lang.Throwable -> L6f
            if (r10 == 0) goto L71
            r4.m8950a()     // Catch: java.lang.Throwable -> L6f
            goto L71
        L6f:
            r10 = move-exception
            goto L75
        L71:
            r4.f19211d = r3     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r7)
            return r2
        L75:
            monitor-exit(r7)
            throw r10
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.InputConnectionC10098aE1.requestCursorUpdates(int):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((C10931fN0) this.f19895a.f11278a).f44941k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.f19905k;
        if (z) {
            m9234a(new C10289bS1(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.f19905k;
        if (z) {
            m9234a(new C10452cS1(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.f19905k;
        if (!z) {
            return z;
        }
        m9234a(new C10779eS1(i, i2));
        return true;
    }
}
