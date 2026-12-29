package p000;

import java.text.BreakIterator;

/* renamed from: pi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12614pi0 extends AbstractC6490eM {

    /* renamed from: l */
    public final BreakIterator f54983l;

    public C12614pi0(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f54983l = characterInstance;
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: e0 */
    public final int mo29101e0(int i) {
        return this.f54983l.following(i);
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: i0 */
    public final int mo29102i0(int i) {
        return this.f54983l.preceding(i);
    }
}
