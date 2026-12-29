package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: rk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8057rk implements ObjectEncoder {

    /* renamed from: a */
    public static final C8057rk f56398a = new C8057rk();

    /* renamed from: b */
    public static final FieldDescriptor f56399b = FieldDescriptor.m16548of("networkType");

    /* renamed from: c */
    public static final FieldDescriptor f56400c = FieldDescriptor.m16548of("mobileSubtype");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        C1248Sk c1248Sk = (C1248Sk) ((P71) obj);
        objectEncoderContext2.add(f56399b, c1248Sk.f14096a);
        objectEncoderContext2.add(f56400c, c1248Sk.f14097b);
    }
}
