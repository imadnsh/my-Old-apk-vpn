package p000;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* renamed from: dO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6429dO {

    /* renamed from: a */
    public long f43322a;

    /* renamed from: b */
    public int f43323b;

    /* renamed from: c */
    public int f43324c;

    /* renamed from: d */
    public final Cloneable f43325d;

    /* renamed from: e */
    public final Cloneable f43326e;

    /* renamed from: f */
    public final Object f43327f;

    /* renamed from: g */
    public Object f43328g;

    /* JADX WARN: Type inference failed for: r2v7, types: [byte[], java.lang.Cloneable] */
    public C6429dO(int i) {
        switch (i) {
            case 1:
                this.f43325d = new SparseLongArray();
                this.f43326e = new SparseBooleanArray();
                this.f43327f = new ArrayList();
                this.f43328g = new ST0((Object) null);
                this.f43323b = -1;
                this.f43324c = -1;
                break;
            default:
                this.f43325d = new byte[8];
                this.f43326e = new ArrayDeque();
                this.f43327f = new Sl2();
                break;
        }
    }

    /* renamed from: a */
    public void m28810a(MotionEvent motionEvent) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.f43325d;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j = this.f43322a;
                this.f43322a = 1 + j;
                sparseLongArray.put(pointerId, j);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j2 = this.f43322a;
            this.f43322a = 1 + j2;
            sparseLongArray.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                ((SparseBooleanArray) this.f43326e).put(pointerId2, true);
            }
        }
    }

    /* renamed from: b */
    public void m28811b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f43323b && source == this.f43324c) {
            return;
        }
        this.f43323b = toolType;
        this.f43324c = source;
        ((SparseBooleanArray) this.f43326e).clear();
        ((SparseLongArray) this.f43325d).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0126  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C9076Hw0 m28812c(android.view.MotionEvent r46, androidx.compose.p003ui.platform.AndroidComposeView r47) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6429dO.m28812c(android.view.MotionEvent, androidx.compose.ui.platform.AndroidComposeView):Hw0");
    }

    /* renamed from: d */
    public long m28813d(InterfaceC12520p50 interfaceC12520p50, int i) {
        interfaceC12520p50.readFully((byte[]) this.f43325d, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (r0[i2] & 255);
        }
        return j;
    }

    /* renamed from: e */
    public void m28814e(MotionEvent motionEvent) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f43326e;
        SparseLongArray sparseLongArray = (SparseLongArray) this.f43325d;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int keyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i = 0;
                while (true) {
                    if (i >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(keyAt);
                        break;
                    } else if (motionEvent.getPointerId(i) == keyAt) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
