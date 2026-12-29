package p000;

import android.net.Uri;
import android.util.Base64;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* renamed from: wJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8360wJ extends AbstractC14198zQ0 {

    /* renamed from: c */
    public final /* synthetic */ int f59630c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8360wJ(Executor executor, C9076Hw0 c9076Hw0, int i) {
        super(executor, c9076Hw0);
        this.f59630c = i;
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: d */
    public final F00 mo34229d(C9120Ir0 c9120Ir0) {
        boolean equals;
        byte[] bytes;
        switch (this.f59630c) {
            case 0:
                String uri = c9120Ir0.f6636b.toString();
                if (!uri.substring(0, 5).equals("data:")) {
                    throw new IllegalArgumentException();
                }
                int indexOf = uri.indexOf(44);
                String substring = uri.substring(indexOf + 1, uri.length());
                String substring2 = uri.substring(0, indexOf);
                if (substring2.contains(";")) {
                    equals = substring2.split(";")[r5.length - 1].equals("base64");
                } else {
                    equals = false;
                }
                if (equals) {
                    bytes = Base64.decode(substring, 0);
                } else {
                    String decode = Uri.decode(substring);
                    decode.getClass();
                    bytes = decode.getBytes();
                }
                return m36310c(bytes.length, new ByteArrayInputStream(bytes));
            default:
                AbstractC10379bz0.m10865q(c9120Ir0, "imageRequest");
                String file = c9120Ir0.m3683b().toString();
                return m36310c((int) c9120Ir0.m3683b().length(), AbstractC7152a.m31039i(new FileInputStream(file), file));
        }
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: e */
    public final String mo34230e() {
        switch (this.f59630c) {
            case 0:
                return "DataFetchProducer";
            default:
                return "LocalFileFetchProducer";
        }
    }
}
