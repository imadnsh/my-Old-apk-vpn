package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: ok */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7828ok implements ObjectEncoder {

    /* renamed from: a */
    public static final C7828ok f54242a = new C7828ok();

    /* renamed from: b */
    public static final FieldDescriptor f54243b = FieldDescriptor.m16548of("clientType");

    /* renamed from: c */
    public static final FieldDescriptor f54244c = FieldDescriptor.m16548of("androidClientInfo");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        C0651Jk c0651Jk = (C0651Jk) ((AbstractC1134Qx) obj);
        c0651Jk.getClass();
        objectEncoderContext2.add(f54243b, EnumC1065Px.f12060a);
        objectEncoderContext2.add(f54244c, c0651Jk.f7365a);
    }
}
