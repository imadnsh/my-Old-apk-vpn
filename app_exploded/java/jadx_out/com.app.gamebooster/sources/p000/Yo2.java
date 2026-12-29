package p000;

import android.net.Uri;
import android.os.Build;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Yo2 {
    /* renamed from: a */
    public static final LinkedHashSet m8694a(byte[] bArr) {
        ObjectInputStream objectInputStream;
        AbstractC10379bz0.m10865q(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } finally {
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            int readInt = objectInputStream.readInt();
            for (int i = 0; i < readInt; i++) {
                Uri parse = Uri.parse(objectInputStream.readUTF());
                boolean readBoolean = objectInputStream.readBoolean();
                AbstractC10379bz0.m10864p(parse, "uri");
                linkedHashSet.add(new C7792oE(readBoolean, parse));
            }
            objectInputStream.close();
            byteArrayInputStream.close();
            return linkedHashSet;
        } finally {
        }
    }

    /* renamed from: b */
    public static final XN0 m8695b(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(2131362652);
            XN0 xn0 = tag instanceof XN0 ? (XN0) tag : null;
            if (xn0 != null) {
                return xn0;
            }
            Object m8273b = Xo2.m8273b(view);
            view = m8273b instanceof View ? (View) m8273b : null;
        }
        return null;
    }

    /* renamed from: c */
    public static final int m8696c(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(GD0.m2526h(i, "Could not convert ", " to BackoffPolicy"));
    }

    /* renamed from: d */
    public static final int m8697d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT < 30 || i != 5) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Could not convert ", " to NetworkType"));
        }
        return 6;
    }

    /* renamed from: e */
    public static final int m8698e(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(GD0.m2526h(i, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    /* renamed from: f */
    public static final Vu2 m8699f(int i) {
        if (i == 0) {
            return Vu2.f16571a;
        }
        if (i == 1) {
            return Vu2.f16572b;
        }
        if (i == 2) {
            return Vu2.f16573c;
        }
        if (i == 3) {
            return Vu2.f16574d;
        }
        if (i == 4) {
            return Vu2.f16575e;
        }
        if (i == 5) {
            return Vu2.f16576f;
        }
        throw new IllegalArgumentException(GD0.m2526h(i, "Could not convert ", " to State"));
    }

    /* renamed from: g */
    public static final void m8700g(View view, XN0 xn0) {
        AbstractC10379bz0.m10865q(view, "<this>");
        view.setTag(2131362652, xn0);
    }

    /* renamed from: h */
    public static final int m8701h(Vu2 vu2) {
        AbstractC10379bz0.m10865q(vu2, "state");
        int ordinal = vu2.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                i = 3;
                if (ordinal != 3) {
                    i = 4;
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return 5;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        return i;
    }
}
