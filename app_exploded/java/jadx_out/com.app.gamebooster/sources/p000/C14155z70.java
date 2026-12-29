package p000;

import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: z70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14155z70 extends AbstractC1925b1 {

    /* renamed from: c */
    public final ArrayDeque f61634c;

    /* renamed from: d */
    public final /* synthetic */ B70 f61635d;

    public C14155z70(B70 b70) {
        this.f61635d = b70;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f61634c = arrayDeque;
        File file = (File) b70.f868b;
        if (file.isDirectory()) {
            arrayDeque.push(m36282b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new C13830x70(file));
        } else {
            this.f21621a = 2;
        }
    }

    @Override // p000.AbstractC1925b1
    /* renamed from: a */
    public final void mo10531a() {
        File file;
        File mo99a;
        while (true) {
            ArrayDeque arrayDeque = this.f61634c;
            A70 a70 = (A70) arrayDeque.peek();
            if (a70 == null) {
                file = null;
                break;
            }
            mo99a = a70.mo99a();
            if (mo99a == null) {
                arrayDeque.pop();
            } else if (mo99a.equals(a70.f73a) || !mo99a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(m36282b(mo99a));
            }
        }
        file = mo99a;
        if (file == null) {
            this.f21621a = 2;
        } else {
            this.f21622b = file;
            this.f21621a = 1;
        }
    }

    /* renamed from: b */
    public final AbstractC13504v70 m36282b(File file) {
        int ordinal = ((C70) this.f61635d.f869c).ordinal();
        if (ordinal == 0) {
            return new C13993y70(file);
        }
        if (ordinal == 1) {
            return new C13667w70(file);
        }
        throw new NoWhenBranchMatchedException();
    }
}
