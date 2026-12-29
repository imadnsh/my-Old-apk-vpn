package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: nk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7757nk implements ObjectEncoder {

    /* renamed from: a */
    public static final C7757nk f53419a = new C7757nk();

    /* renamed from: b */
    public static final FieldDescriptor f53420b = FieldDescriptor.m16548of("logRequest");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f53420b, ((C0576Ik) ((AbstractC7913pn) obj)).f6564a);
    }
}
