.class public final Landroidx/compose/ui/platform/AndroidComposeView;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements LJj1;
.implements Lso1;
.implements LAJ1;
.implements LXW0;
.implements Landroidx/lifecycle/DefaultLifecycleObserver;
.implements LOg1;
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;
.implements Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;
.implements LRa0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00aa\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u00082\u00020\t2\u00020\n2\u00020\u000b:\u0005\u00c0\u0002\u001c\u00c1\u0002J\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001b\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u000c\u00a2\u0006\u0004\u0008\"\u0010#R*\u0010-\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0018\n\u0004\u0008%\u0010&\u0012\u0004\u0008+\u0010,\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R\u001a\u00103\u001a\u00020.8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R$\u0010B\u001a\u00020<2\u0006\u0010=\u001a\u00020<8\u0016@RX\u0096\u000e\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010AR+\u0010K\u001a\u00020C2\u0006\u0010D\u001a\u00020C8V@RX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\"\u0004\u0008I\u0010JR\u001a\u0010Q\u001a\u00020L8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010PR*\u0010Y\u001a\u00020R2\u0006\u0010=\u001a\u00020R8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR\u001a\u0010_\u001a\u00020Z8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008[\u0010\\\u001a\u0004\u0008]\u0010^R\u001a\u0010e\u001a\u00020`8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008a\u0010b\u001a\u0004\u0008c\u0010dR\u0017\u0010k\u001a\u00020f8\u0006\u00a2\u0006\u000c\n\u0004\u0008g\u0010h\u001a\u0004\u0008i\u0010jR \u0010r\u001a\u00020l8\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u0008m\u0010n\u0012\u0004\u0008q\u0010,\u001a\u0004\u0008o\u0010pR \u0010x\u001a\u0008\u0012\u0004\u0012\u00020l0s8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008t\u0010u\u001a\u0004\u0008v\u0010wR\u001a\u0010~\u001a\u00020y8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008z\u0010{\u001a\u0004\u0008|\u0010}R\u001f\u0010\u0084\u0001\u001a\u00020\u007f8\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u001a\u0006\u0008\u0082\u0001\u0010\u0083\u0001R \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001\"\u0006\u0008\u0090\u0001\u0010\u0091\u0001R \u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001\u001a\u0006\u0008\u0096\u0001\u0010\u0097\u0001R \u0010\u009e\u0001\u001a\u00030\u0099\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001R \u0010\u00a4\u0001\u001a\u00030\u009f\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R3\u0010\u00ab\u0001\u001a\u00030\u00a5\u00012\u0007\u0010D\u001a\u00030\u00a5\u00018F@FX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00a6\u0001\u0010F\u001a\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001\"\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R\"\u0010\u00b1\u0001\u001a\u0005\u0018\u00010\u00ac\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001\u001a\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R \u0010\u00b7\u0001\u001a\u00030\u00b2\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001\u001a\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001R \u0010\u00bd\u0001\u001a\u00030\u00b8\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001R \u0010\u00c3\u0001\u001a\u00030\u00be\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001\u001a\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R1\u0010\u00cc\u0001\u001a\u00030\u00c4\u00018V@\u0016X\u0096\u000e\u00a2\u0006\u001f\n\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001\u0012\u0005\u0008\u00cb\u0001\u0010,\u001a\u0006\u0008\u00c7\u0001\u0010\u00c8\u0001\"\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001R/\u0010\u00d2\u0001\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001e\n\u0006\u0008\u00cd\u0001\u0010\u00a6\u0001\u0012\u0005\u0008\u00d1\u0001\u0010,\u001a\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001\"\u0005\u0008\u00d0\u0001\u0010\u0016R5\u0010\u00d8\u0001\u001a\u0004\u0018\u00010\u001c2\u0008\u0010D\u001a\u0004\u0018\u00010\u001c8B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00d3\u0001\u0010F\u001a\u0006\u0008\u00d4\u0001\u0010\u00d5\u0001\"\u0006\u0008\u00d6\u0001\u0010\u00d7\u0001R\"\u0010\u00dc\u0001\u001a\u0004\u0018\u00010\u001c8FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00d9\u0001\u0010\u00da\u0001\u001a\u0006\u0008\u00db\u0001\u0010\u00d5\u0001R\'\u0010\u00e3\u0001\u001a\u00030\u00dd\u00018\u0016X\u0097\u0004\u00a2\u0006\u0017\n\u0006\u0008\u00de\u0001\u0010\u00df\u0001\u0012\u0005\u0008\u00e2\u0001\u0010,\u001a\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001R \u0010\u00e9\u0001\u001a\u00030\u00e4\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001\u001a\u0006\u0008\u00e7\u0001\u0010\u00e8\u0001R\'\u0010\u00f0\u0001\u001a\u00030\u00ea\u00018\u0016X\u0097\u0004\u00a2\u0006\u0017\n\u0006\u0008\u00eb\u0001\u0010\u00ec\u0001\u0012\u0005\u0008\u00ef\u0001\u0010,\u001a\u0006\u0008\u00ed\u0001\u0010\u00ee\u0001R3\u0010\u00f7\u0001\u001a\u00030\u00f1\u00012\u0007\u0010D\u001a\u00030\u00f1\u00018V@RX\u0096\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00f2\u0001\u0010F\u001a\u0006\u0008\u00f3\u0001\u0010\u00f4\u0001\"\u0006\u0008\u00f5\u0001\u0010\u00f6\u0001R3\u0010\u00fe\u0001\u001a\u00030\u00f8\u00012\u0007\u0010D\u001a\u00030\u00f8\u00018V@RX\u0096\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00f9\u0001\u0010F\u001a\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001\"\u0006\u0008\u00fc\u0001\u0010\u00fd\u0001R \u0010\u0084\u0002\u001a\u00030\u00ff\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0080\u0002\u0010\u0081\u0002\u001a\u0006\u0008\u0082\u0002\u0010\u0083\u0002R \u0010\u008a\u0002\u001a\u00030\u0085\u00028\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0086\u0002\u0010\u0087\u0002\u001a\u0006\u0008\u0088\u0002\u0010\u0089\u0002R \u0010\u0090\u0002\u001a\u00030\u008b\u00028\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u008c\u0002\u0010\u008d\u0002\u001a\u0006\u0008\u008e\u0002\u0010\u008f\u0002R \u0010\u0096\u0002\u001a\u00030\u0091\u00028\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0092\u0002\u0010\u0093\u0002\u001a\u0006\u0008\u0094\u0002\u0010\u0095\u0002R\u0017\u0010\u0099\u0002\u001a\u00020!8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009a\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009b\u0002\u0010\u009c\u0002R*\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u009e\u0002\u0010\u009f\u0002\u001a\u0006\u0008\u00a0\u0002\u0010\u00a1\u0002\"\u0005\u0008\u00a2\u0002\u0010\u001aR\u001a\u0010\u00a6\u0002\u001a\u0005\u0018\u00010\u00a3\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a4\u0002\u0010\u00a5\u0002R\u001a\u0010\u00aa\u0002\u001a\u0005\u0018\u00010\u00a7\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a8\u0002\u0010\u00a9\u0002R\u0018\u0010\u00ae\u0002\u001a\u00030\u00ab\u00028@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ac\u0002\u0010\u00ad\u0002R\u0017\u0010\u00b0\u0002\u001a\u00020\u00128VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00af\u0002\u0010\u00cf\u0001R\u0018\u0010\u00b2\u0002\u001a\u00030\u00c4\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b1\u0002\u0010\u00c8\u0001R\u0018\u0010\u00b6\u0002\u001a\u00030\u00b3\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b4\u0002\u0010\u00b5\u0002R\u0018\u0010\u00ba\u0002\u001a\u00030\u00b7\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b8\u0002\u0010\u00b9\u0002R\u0018\u0010\u00bc\u0002\u001a\u00030\u00c4\u00018@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bb\u0002\u0010\u00c8\u0001R\u0019\u0010\u00bf\u0002\u001a\u0004\u0018\u00010\u00008VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bd\u0002\u0010\u00be\u0002\u00a8\u0006\u00c2\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "Landroid/view/ViewGroup;",
        "LJj1;",
        "Lso1;",
        "",
        "LXW0;",
        "Landroidx/lifecycle/DefaultLifecycleObserver;",
        "LOg1;",
        "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;",
        "Landroid/view/ViewTreeObserver$OnScrollChangedListener;",
        "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;",
        "LRa0;",
        "",
        "getImportantForAutofill",
        "()I",
        "LiE1;",
        "getEmbeddedViewFocusRect",
        "()LiE1;",
        "",
        "intervalMillis",
        "LTi2;",
        "setAccessibilityEventBatchIntervalMillis",
        "(J)V",
        "LzJ1;",
        "handler",
        "setUncaughtExceptionHandler",
        "(LzJ1;)V",
        "Lkotlin/Function1;",
        "Lm8;",
        "callback",
        "setOnViewTreeOwnersAvailable",
        "(Lkotlin/jvm/functions/Function1;)V",
        "accessibilityId",
        "Landroid/view/View;",
        "findViewByAccessibilityIdTraversal",
        "(I)Landroid/view/View;",
        "LQu0;",
        "c",
        "LQu0;",
        "getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui",
        "()LQu0;",
        "setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui",
        "(LQu0;)V",
        "getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations",
        "()V",
        "primaryDirectionalMotionAxisOverride",
        "LwJ0;",
        "d",
        "LwJ0;",
        "getSharedDrawScope",
        "()LwJ0;",
        "sharedDrawScope",
        "LbO0;",
        "e",
        "LbO0;",
        "getFrameEndScheduler$ui",
        "()LbO0;",
        "setFrameEndScheduler$ui",
        "(LbO0;)V",
        "frameEndScheduler",
        "LsI1;",
        "value",
        "g",
        "LsI1;",
        "getRetainedValuesStore",
        "()LsI1;",
        "retainedValuesStore",
        "LcR;",
        "<set-?>",
        "j",
        "LV31;",
        "getDensity",
        "()LcR;",
        "setDensity",
        "(LcR;)V",
        "density",
        "LTa0;",
        "m",
        "LTa0;",
        "getFocusOwner",
        "()LTa0;",
        "focusOwner",
        "LHG;",
        "n",
        "LHG;",
        "getCoroutineContext",
        "()LHG;",
        "setCoroutineContext",
        "(LHG;)V",
        "coroutineContext",
        "Lm9;",
        "o",
        "Lm9;",
        "getDragAndDropManager",
        "()Lm9;",
        "dragAndDropManager",
        "LBn2;",
        "r",
        "LBn2;",
        "getViewConfiguration",
        "()LBn2;",
        "viewConfiguration",
        "LWw0;",
        "s",
        "LWw0;",
        "getInsetsListener",
        "()LWw0;",
        "insetsListener",
        "Landroidx/compose/ui/node/LayoutNode;",
        "t",
        "Landroidx/compose/ui/node/LayoutNode;",
        "getRoot",
        "()Landroidx/compose/ui/node/LayoutNode;",
        "getRoot$annotations",
        "root",
        "Lp31;",
        "u",
        "Lp31;",
        "getLayoutNodes",
        "()Lp31;",
        "layoutNodes",
        "LkE1;",
        "v",
        "LkE1;",
        "getRectManager",
        "()LkE1;",
        "rectManager",
        "LAJ1;",
        "w",
        "LAJ1;",
        "getRootForTest",
        "()LAJ1;",
        "rootForTest",
        "LTP1;",
        "x",
        "LTP1;",
        "getSemanticsOwner",
        "()LTP1;",
        "semanticsOwner",
        "LS8;",
        "z",
        "LS8;",
        "getContentCaptureManager$ui",
        "()LS8;",
        "setContentCaptureManager$ui",
        "(LS8;)V",
        "contentCaptureManager",
        "LU7;",
        "A",
        "LU7;",
        "getAccessibilityManager",
        "()LU7;",
        "accessibilityManager",
        "Lqi0;",
        "B",
        "Lqi0;",
        "getGraphicsContext",
        "()Lqi0;",
        "graphicsContext",
        "Lcl;",
        "C",
        "Lcl;",
        "getAutofillTree",
        "()Lcl;",
        "autofillTree",
        "Landroid/content/res/Configuration;",
        "J",
        "getConfiguration",
        "()Landroid/content/res/Configuration;",
        "setConfiguration",
        "(Landroid/content/res/Configuration;)V",
        "configuration",
        "La8;",
        "L",
        "La8;",
        "get_autofillManager$ui",
        "()La8;",
        "_autofillManager",
        "Lh8;",
        "N",
        "Lh8;",
        "getClipboardManager",
        "()Lh8;",
        "clipboardManager",
        "Lg8;",
        "O",
        "Lg8;",
        "getClipboard",
        "()Lg8;",
        "clipboard",
        "LMj1;",
        "P",
        "LMj1;",
        "getSnapshotObserver",
        "()LMj1;",
        "snapshotObserver",
        "",
        "Q",
        "Z",
        "getShowLayoutBounds",
        "()Z",
        "setShowLayoutBounds",
        "(Z)V",
        "getShowLayoutBounds$annotations",
        "showLayoutBounds",
        "d0",
        "getLastMatrixRecalculationAnimationTime$ui",
        "()J",
        "setLastMatrixRecalculationAnimationTime$ui",
        "getLastMatrixRecalculationAnimationTime$ui$annotations",
        "lastMatrixRecalculationAnimationTime",
        "g0",
        "get_viewTreeOwners",
        "()Lm8;",
        "set_viewTreeOwners",
        "(Lm8;)V",
        "_viewTreeOwners",
        "h0",
        "Ld02;",
        "getViewTreeOwners",
        "viewTreeOwners",
        "LO82;",
        "k0",
        "LO82;",
        "getTextInputService",
        "()LO82;",
        "getTextInputService$annotations",
        "textInputService",
        "LuX1;",
        "m0",
        "LuX1;",
        "getSoftwareKeyboardController",
        "()LuX1;",
        "softwareKeyboardController",
        "LAb0;",
        "n0",
        "LAb0;",
        "getFontLoader",
        "()LAb0;",
        "getFontLoader$annotations",
        "fontLoader",
        "LHb0;",
        "o0",
        "getFontFamilyResolver",
        "()LHb0;",
        "setFontFamilyResolver",
        "(LHb0;)V",
        "fontFamilyResolver",
        "LbJ0;",
        "p0",
        "getLayoutDirection",
        "()LbJ0;",
        "setLayoutDirection",
        "(LbJ0;)V",
        "layoutDirection",
        "Luj0;",
        "q0",
        "Luj0;",
        "getHapticFeedBack",
        "()Luj0;",
        "hapticFeedBack",
        "Lj11;",
        "s0",
        "Lj11;",
        "getModifierLocalManager",
        "()Lj11;",
        "modifierLocalManager",
        "LG92;",
        "t0",
        "LG92;",
        "getTextToolbar",
        "()LG92;",
        "textToolbar",
        "LTp1;",
        "J0",
        "LTp1;",
        "getPointerIconService",
        "()LTp1;",
        "pointerIconService",
        "getView",
        "()Landroid/view/View;",
        "view",
        "Ljt2;",
        "getWindowInfo",
        "()Ljt2;",
        "windowInfo",
        "uncaughtExceptionHandler",
        "LzJ1;",
        "getUncaughtExceptionHandler$ui",
        "()LzJ1;",
        "setUncaughtExceptionHandler$ui",
        "LYk;",
        "getAutofill",
        "()LYk;",
        "autofill",
        "Lbl;",
        "getAutofillManager",
        "()Lbl;",
        "autofillManager",
        "LDb;",
        "getAndroidViewsHandler$ui",
        "()LDb;",
        "androidViewsHandler",
        "getMeasureIteration",
        "measureIteration",
        "getHasPendingMeasureOrLayout",
        "hasPendingMeasureOrLayout",
        "Ldo1;",
        "getPlacementScope",
        "()Ldo1;",
        "placementScope",
        "LKw0;",
        "getInputModeManager",
        "()LKw0;",
        "inputModeManager",
        "getScrollCaptureInProgress$ui",
        "scrollCaptureInProgress",
        "getOutOfFrameExecutor",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "outOfFrameExecutor",
        "az0",
        "l8",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static K0:Ljava/lang/Class;

.field public static L0:Ljava/lang/reflect/Method;

.field public static M0:Ljava/lang/reflect/Method;

.field public static final N0:LE31;

.field public static O0:LG6;

.field public static P0:Ljava/lang/reflect/Method;


# instance fields
.field public final A:LU7;

.field public final A0:LW3;

.field public final B:LF9;

.field public final B0:Lj8;

.field public final C:Lcl;

.field public C0:Z

.field public final D:LE31;

.field public final D0:LSp;

.field public E:LE31;

.field public final E0:Lu8;

.field public F:Z

.field public final F0:Lat;

.field public G:Z

.field public G0:Z

.field public final H:LdO;

.field public final H0:Lty2;

.field public final I:Lsc;

.field public I0:Landroid/view/View;

.field public final J:LOl1;

.field public final J0:Ls8;

.field public final K:LTs;

.field public final L:La8;

.field public M:Z

.field public final N:Lh8;

.field public final O:Lg8;

.field public final P:LMj1;

.field public Q:Z

.field public R:LDb;

.field public S:LqE;

.field public T:Z

.field public final U:LkX0;

.field public V:J

.field public final W:[I

.field public a:J

.field public final a0:[F

.field public final b:Z

.field public final b0:[F

.field public c:LQu0;

.field public final c0:[F

.field public final d:LwJ0;

.field public d0:J

.field public e:LbO0;

.field public e0:Z

.field public f:LcO0;

.field public f0:J

.field public g:LsI1;

.field public final g0:LOl1;

.field public final h:LRh;

.field public final h0:LrR;

.field public final i:Lj8;

.field public i0:Lkotlin/jvm/functions/Function1;

.field public final j:LOl1;

.field public final j0:LQ82;

.field public final k:Landroid/view/View;

.field public final k0:LO82;

.field public final l:Z

.field public final l0:Ljava/util/concurrent/atomic/AtomicReference;

.field public final m:LVa0;

.field public final m0:LPQ;

.field public n:LHG;

.field public final n0:LX81;

.field public final o:Lm9;

.field public final o0:LOl1;

.field public final p:LQM0;

.field public final p0:LOl1;

.field public final q:Lwu;

.field public final q0:LpO;

.field public final r:Lqb;

.field public final r0:LLw0;

.field public final s:LWw0;

.field public final s0:Lj11;

.field public final t:Landroidx/compose/ui/node/LayoutNode;

.field public final t0:Lfb;

.field public final u:Lp31;

.field public u0:Landroid/view/MotionEvent;

.field public final v:LkE1;

.field public v0:J

.field public final w:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final w0:LPH1;

.field public final x:LTP1;

.field public final x0:LE31;

.field public final y:LC8;

.field public y0:F

.field public z:LS8;

.field public z0:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LE31;

    invoke-direct {v0}, LE31;-><init>()V

    sput-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->N0:LE31;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LHG;)V
    .locals 16

    move-object/from16 v2, p0

    move-object/from16 v8, p1

    invoke-direct/range {p0 .. p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->a:J

    const/4 v9, 0x1

    iput-boolean v9, v2, Landroidx/compose/ui/platform/AndroidComposeView;->b:Z

    new-instance v0, LwJ0;

    invoke-direct {v0}, LwJ0;-><init>()V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->d:LwJ0;

    sget-object v0, LTA1;->d:LTA1;

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->g:LsI1;

    new-instance v0, LRh;

    invoke-direct {v0}, LRh;-><init>()V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->h:LRh;

    new-instance v0, Lj8;

    const/4 v10, 0x0

    invoke-direct {v0, v2, v10}, Lj8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->i:Lj8;

    invoke-static {v8}, LpY0;->a(Landroid/content/Context;)LeR;

    move-result-object v0

    sget-object v11, LeZ;->h:LeZ;

    new-instance v1, LOl1;

    invoke-direct {v1, v0, v11}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->j:LOl1;

    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x23

    if-lt v12, v0, :cond_0

    move v13, v9

    goto :goto_0

    :cond_0
    move v13, v10

    :goto_0
    iput-boolean v13, v2, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    new-instance v0, Lw00;

    invoke-direct {v0}, Lg11;-><init>()V

    new-instance v1, LVa0;

    invoke-direct {v1, v2, v2}, LVa0;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/AndroidComposeView;)V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->m:LVa0;

    move-object/from16 v1, p2

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->n:LHG;

    new-instance v1, Lm9;

    new-instance v3, Lq8;

    invoke-direct {v1}, Lm9;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->o:Lm9;

    new-instance v1, LQM0;

    invoke-direct {v1}, LQM0;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    new-instance v1, Lwu;

    invoke-direct {v1}, Lwu;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->q:Lwu;

    new-instance v1, Lqb;

    invoke-static {v8}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v3

    invoke-direct {v1, v3}, Lqb;-><init>(Landroid/view/ViewConfiguration;)V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->r:Lqb;

    new-instance v1, LWw0;

    invoke-direct {v1}, LWw0;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->s:LWw0;

    new-instance v1, Landroidx/compose/ui/node/LayoutNode;

    const/4 v3, 0x3

    invoke-direct {v1, v3}, Landroidx/compose/ui/node/LayoutNode;-><init>(I)V

    sget-object v3, LBJ1;->c:LBJ1;

    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/LayoutNode;->f0(LnX0;)V

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getDensity()LcR;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/LayoutNode;->c0(LcR;)V

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewConfiguration()LBn2;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/LayoutNode;->h0(LBn2;)V

    new-instance v3, Lv8;

    invoke-direct {v3, v2}, Lv8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v4

    check-cast v4, LVa0;

    iget-object v4, v4, LVa0;->e:LUa0;

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getDragAndDropManager()Lm9;

    move-result-object v4

    iget-object v4, v4, Lm9;->c:Ll9;

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/LayoutNode;->g0(Lh11;)V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->t:Landroidx/compose/ui/node/LayoutNode;

    sget-object v1, Lxx0;->a:Lp31;

    new-instance v1, Lp31;

    invoke-direct {v1}, Lp31;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->u:Lp31;

    new-instance v1, LkE1;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    invoke-direct {v1}, LkE1;-><init>()V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->v:LkE1;

    iput-object v2, v2, Landroidx/compose/ui/platform/AndroidComposeView;->w:Landroidx/compose/ui/platform/AndroidComposeView;

    new-instance v1, LTP1;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v4

    invoke-direct {v1, v3, v0, v4}, LTP1;-><init>(Landroidx/compose/ui/node/LayoutNode;Lw00;Lp31;)V

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->x:LTP1;

    new-instance v14, LC8;

    invoke-direct {v14, v2}, LC8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    iput-object v14, v2, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    new-instance v15, LS8;

    new-instance v0, Lp8;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v1, 0x0

    const-class v3, LK8;

    const-string v4, "getContentCaptureSessionCompat"

    const-string v5, "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;"

    invoke-direct/range {v0 .. v7}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {v15, v2, v0}, LS8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Lp8;)V

    iput-object v15, v2, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    new-instance v0, LU7;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-string v1, "accessibility"

    invoke-virtual {v8, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->A:LU7;

    new-instance v0, LF9;

    invoke-direct {v0, v2}, LF9;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->B:LF9;

    new-instance v0, Lcl;

    invoke-direct {v0}, Lcl;-><init>()V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->C:Lcl;

    new-instance v0, LE31;

    invoke-direct {v0}, LE31;-><init>()V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->D:LE31;

    new-instance v0, LdO;

    invoke-direct {v0, v9}, LdO;-><init>(I)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->H:LdO;

    new-instance v0, Lsc;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lsc;->b:Ljava/lang/Object;

    new-instance v3, Lhk0;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    invoke-direct {v3, v1}, Lhk0;-><init>(LYI0;)V

    iput-object v3, v0, Lsc;->c:Ljava/lang/Object;

    new-instance v1, Lsr2;

    const/16 v3, 0x18

    invoke-direct {v1, v3}, Lsr2;-><init>(I)V

    iput-object v1, v0, Lsc;->d:Ljava/lang/Object;

    new-instance v1, Lkk0;

    invoke-direct {v1}, Lkk0;-><init>()V

    iput-object v1, v0, Lsc;->e:Ljava/lang/Object;

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->I:Lsc;

    new-instance v0, Landroid/content/res/Configuration;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->J:LOl1;

    new-instance v0, LTs;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getAutofillTree()Lcl;

    move-result-object v1

    invoke-direct {v0, v2, v1}, LTs;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Lcl;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    const-class v0, Landroid/view/autofill/AutofillManager;

    invoke-virtual {v8, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/autofill/AutofillManager;

    if-eqz v0, :cond_9

    new-instance v1, La8;

    move-object v3, v1

    new-instance v1, LT41;

    const/16 v4, 0x16

    invoke-direct {v1, v0, v4}, LT41;-><init>(Ljava/lang/Object;I)V

    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object v4

    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    move-object v0, v3

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, La8;-><init>(LT41;LTP1;Landroidx/compose/ui/platform/AndroidComposeView;LkE1;Ljava/lang/String;)V

    move-object v2, v3

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    new-instance v0, Lh8;

    invoke-direct {v0, v8}, Lh8;-><init>(Landroid/content/Context;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->N:Lh8;

    new-instance v0, Lg8;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getClipboardManager()Lh8;

    move-result-object v1

    invoke-direct {v0, v1}, Lg8;-><init>(Lh8;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->O:Lg8;

    new-instance v0, LMj1;

    new-instance v1, Ln8;

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3}, Ln8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    invoke-direct {v0, v1}, LMj1;-><init>(Ln8;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->P:LMj1;

    new-instance v0, LkX0;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-direct {v0, v1}, LkX0;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    const v0, 0x7fffffff

    int-to-long v0, v0

    const/16 v4, 0x20

    shl-long v4, v0, v4

    const-wide v6, 0xffffffffL

    and-long/2addr v0, v6

    or-long/2addr v0, v4

    iput-wide v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->V:J

    filled-new-array {v10, v10}, [I

    move-result-object v0

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->W:[I

    invoke-static {}, LVW0;->a()[F

    move-result-object v0

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->a0:[F

    invoke-static {}, LVW0;->a()[F

    move-result-object v1

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-static {}, LVW0;->a()[F

    move-result-object v1

    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->c0:[F

    const-wide/16 v4, -0x1

    iput-wide v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    const-wide v4, 0x7f8000007f800000L    # 1.404448428688076E306

    iput-wide v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    const/4 v1, 0x0

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v4

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->g0:LOl1;

    new-instance v4, Lu8;

    invoke-direct {v4, v2, v9}, Lu8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    invoke-static {v4}, Lje0;->t(Lte0;)LrR;

    move-result-object v4

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->h0:LrR;

    new-instance v4, LQ82;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v5

    invoke-direct {v4, v5, v2}, LQ82;-><init>(Landroid/view/View;Landroidx/compose/ui/platform/AndroidComposeView;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->j0:LQ82;

    new-instance v5, LO82;

    invoke-direct {v5, v4}, LO82;-><init>(LUo1;)V

    iput-object v5, v2, Landroidx/compose/ui/platform/AndroidComposeView;->k0:LO82;

    new-instance v4, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v4, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->l0:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v4, LPQ;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getTextInputService()LO82;

    move-result-object v5

    invoke-direct {v4, v5}, LPQ;-><init>(LO82;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->m0:LPQ;

    new-instance v4, LX81;

    const/16 v5, 0xb

    invoke-direct {v4, v5}, LX81;-><init>(I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->n0:LX81;

    invoke-static {v8}, LGz0;->I(Landroid/content/Context;)LJb0;

    move-result-object v4

    new-instance v5, LOl1;

    invoke-direct {v5, v4, v11}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v5, v2, Landroidx/compose/ui/platform/AndroidComposeView;->o0:LOl1;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result v4

    sget-object v5, LPa0;->a:[I

    if-eqz v4, :cond_2

    if-eq v4, v9, :cond_1

    move-object v4, v1

    goto :goto_1

    :cond_1
    sget-object v4, LbJ0;->b:LbJ0;

    goto :goto_1

    :cond_2
    sget-object v4, LbJ0;->a:LbJ0;

    :goto_1
    if-nez v4, :cond_3

    sget-object v4, LbJ0;->a:LbJ0;

    :cond_3
    invoke-static {v4}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v4

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->p0:LOl1;

    new-instance v4, LpO;

    invoke-direct {v4, v2, v9}, LpO;-><init>(Landroid/view/View;I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->q0:LpO;

    new-instance v4, LLw0;

    invoke-virtual {v2}, Landroid/view/View;->isInTouchMode()Z

    move-result v5

    if-eqz v5, :cond_4

    move v5, v9

    goto :goto_2

    :cond_4
    move v5, v3

    :goto_2
    new-instance v6, Ln8;

    invoke-direct {v6, v2, v10}, Ln8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    invoke-direct {v4, v5, v6}, LLw0;-><init>(ILn8;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->r0:LLw0;

    new-instance v4, Lj11;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v5, LX31;

    const/16 v6, 0x10

    new-array v7, v6, [LLl;

    invoke-direct {v5, v7}, LX31;-><init>([Ljava/lang/Object;)V

    new-instance v5, LX31;

    new-array v7, v6, [LFB1;

    invoke-direct {v5, v7}, LX31;-><init>([Ljava/lang/Object;)V

    new-instance v5, LX31;

    new-array v7, v6, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v5, v7}, LX31;-><init>([Ljava/lang/Object;)V

    new-instance v5, LX31;

    new-array v6, v6, [LFB1;

    invoke-direct {v5, v6}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->s0:Lj11;

    new-instance v4, Lfb;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v5, Lma;

    invoke-direct {v5, v4, v9}, Lma;-><init>(Ljava/lang/Object;I)V

    sget-object v5, LI92;->a:[LI92;

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->t0:Lfb;

    new-instance v4, LPH1;

    const/4 v5, 0x7

    invoke-direct {v4, v5}, LPH1;-><init>(I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->w0:LPH1;

    new-instance v4, LE31;

    invoke-direct {v4}, LE31;-><init>()V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    new-instance v4, LW3;

    const/4 v5, 0x4

    invoke-direct {v4, v2, v5}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->A0:LW3;

    new-instance v4, Lj8;

    invoke-direct {v4, v2, v9}, Lj8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->B0:Lj8;

    new-instance v4, LSp;

    new-instance v5, Ln8;

    invoke-direct {v5, v2, v9}, Ln8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    invoke-direct {v4, v8, v5}, LSp;-><init>(Landroid/content/Context;Ln8;)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->D0:LSp;

    new-instance v4, Lu8;

    invoke-direct {v4, v2, v10}, Lu8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    iput-object v4, v2, Landroidx/compose/ui/platform/AndroidComposeView;->E0:Lu8;

    const/16 v4, 0x1d

    if-ge v12, v4, :cond_5

    new-instance v5, LbA2;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v0, v5, LbA2;->a:Ljava/lang/Object;

    new-array v0, v3, [I

    iput-object v0, v5, LbA2;->b:Ljava/lang/Object;

    goto :goto_3

    :cond_5
    new-instance v5, Lbt;

    invoke-direct {v5}, Lbt;-><init>()V

    :goto_3
    iput-object v5, v2, Landroidx/compose/ui/platform/AndroidComposeView;->F0:Lat;

    iget-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    invoke-virtual {v2, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    invoke-virtual {v2, v10}, Landroid/view/View;->setWillNotDraw(Z)V

    invoke-virtual {v2, v9}, Landroid/view/View;->setFocusable(Z)V

    sget-object v0, LJ8;->a:LJ8;

    invoke-virtual {v0, v2, v9, v10}, LJ8;->a(Landroid/view/View;IZ)V

    invoke-virtual {v2, v9}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    invoke-virtual {v2, v10}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-static {v2, v14}, Lxn2;->q(Landroid/view/View;LC2;)V

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getDragAndDropManager()Lm9;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/view/View;->setOnDragListener(Landroid/view/View$OnDragListener;)V

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/LayoutNode;->c(LJj1;)V

    if-lt v12, v4, :cond_6

    sget-object v0, LE8;->a:LE8;

    invoke-virtual {v0, v2}, LE8;->a(Landroid/view/View;)V

    :cond_6
    if-eqz v13, :cond_7

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v3, v9, v9}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const v3, 0x7f0a01cb

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->k:Landroid/view/View;

    const/4 v3, -0x1

    invoke-virtual {v2, v0, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->addView(Landroid/view/View;I)V

    :cond_7
    const/16 v0, 0x1f

    if-lt v12, v0, :cond_8

    new-instance v1, Lty2;

    const/16 v0, 0x1a

    invoke-direct {v1, v0}, Lty2;-><init>(I)V

    :cond_8
    iput-object v1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->H0:Lty2;

    new-instance v0, Ls8;

    invoke-direct {v0, v2}, Ls8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V

    iput-object v0, v2, Landroidx/compose/ui/platform/AndroidComposeView;->J0:Ls8;

    return-void

    :cond_9
    const-string v0, "Autofill service could not be located."

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0
.end method

.method public static final b(Landroidx/compose/ui/platform/AndroidComposeView;ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V
    .locals 2

    iget-object p0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    iget-object v0, p0, LC8;->E:Ljava/lang/String;

    invoke-static {p3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, -0x1

    if-eqz v0, :cond_0

    iget-object p0, p0, LC8;->C:Ln31;

    invoke-virtual {p0, p1}, Ln31;->d(I)I

    move-result p0

    if-eq p0, v1, :cond_1

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, p3, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    return-void

    :cond_0
    iget-object v0, p0, LC8;->F:Ljava/lang/String;

    invoke-static {p3, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, LC8;->D:Ln31;

    invoke-virtual {p0, p1}, Ln31;->d(I)I

    move-result p0

    if-eq p0, v1, :cond_1

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, p3, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_1
    return-void
.end method

.method public static final synthetic c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/AndroidComposeView;)Z
    .locals 0

    invoke-super {p1, p0}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic d(Landroidx/compose/ui/platform/AndroidComposeView;Landroid/view/KeyEvent;)Z
    .locals 0

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/platform/AndroidComposeView;)Lm8;
    .locals 0

    invoke-direct {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->get_viewTreeOwners()Lm8;

    move-result-object p0

    return-object p0
.end method

.method public static f(Landroid/view/ViewGroup;)V
    .locals 4

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    instance-of v3, v2, Landroidx/compose/ui/platform/AndroidComposeView;

    if-eqz v3, :cond_0

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->v()V

    goto :goto_1

    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_1

    check-cast v2, Landroid/view/ViewGroup;

    invoke-static {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->f(Landroid/view/ViewGroup;)V

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static g(I)J
    .locals 4

    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v0

    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p0

    const/high16 v1, -0x80000000

    const/16 v2, 0x20

    const/4 v3, 0x0

    if-eq v0, v1, :cond_2

    if-eqz v0, :cond_1

    const/high16 v1, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_0

    int-to-long v0, p0

    shl-long v2, v0, v2

    or-long/2addr v0, v2

    return-wide v0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0

    :cond_1
    int-to-long v0, v3

    shl-long/2addr v0, v2

    const p0, 0x7fffffff

    int-to-long v2, p0

    or-long/2addr v0, v2

    return-wide v0

    :cond_2
    int-to-long v0, v3

    shl-long/2addr v0, v2

    int-to-long v2, p0

    or-long/2addr v0, v2

    return-wide v0
.end method

.method public static synthetic getFontLoader$annotations()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    return-void
.end method

.method public static synthetic getLastMatrixRecalculationAnimationTime$ui$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic getRoot$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic getShowLayoutBounds$annotations()V
    .locals 0

    return-void
.end method

.method public static synthetic getTextInputService$annotations()V
    .locals 0
    .annotation runtime LlR;
    .end annotation

    return-void
.end method

.method private final get_viewTreeOwners()Lm8;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->g0:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm8;

    return-object v0
.end method

.method public static h(ILandroid/view/View;)Landroid/view/View;
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/4 v2, 0x0

    if-ge v0, v1, :cond_2

    const-class v0, Landroid/view/View;

    const-string v1, "getAccessibilityViewId"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {p0, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->h(ILandroid/view/View;)Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-object v2
.end method

.method public static k(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 3

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->F()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p0

    iget-object v0, p0, LX31;->a:[Ljava/lang/Object;

    iget p0, p0, LX31;->c:I

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p0, :cond_0

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->k(Landroidx/compose/ui/node/LayoutNode;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static m(Landroid/view/MotionEvent;)Z
    .locals 8

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    const v1, 0x7fffffff

    and-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge v0, v4, :cond_0

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    and-int/2addr v0, v1

    if-ge v0, v4, :cond_0

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    and-int/2addr v0, v1

    if-ge v0, v4, :cond_0

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    and-int/2addr v0, v1

    if-ge v0, v4, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    if-nez v0, :cond_3

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v5

    move v6, v3

    :goto_1
    if-ge v6, v5, :cond_3

    invoke-virtual {p0, v6}, Landroid/view/MotionEvent;->getX(I)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    and-int/2addr v0, v1

    if-ge v0, v4, :cond_2

    invoke-virtual {p0, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    and-int/2addr v0, v1

    if-ge v0, v4, :cond_2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1d

    if-lt v0, v7, :cond_1

    sget-object v0, LZ11;->a:LZ11;

    invoke-virtual {v0, p0, v6}, LZ11;->a(Landroid/view/MotionEvent;I)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    move v0, v2

    goto :goto_3

    :cond_2
    :goto_2
    move v0, v3

    :goto_3
    if-nez v0, :cond_3

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_3
    return v0
.end method

.method private setDensity(LcR;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->j:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private setFontFamilyResolver(LHb0;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->o0:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private setLayoutDirection(LbJ0;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p0:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final set_viewTreeOwners(Lm8;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->g0:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 6

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->e0:Z

    if-nez v0, :cond_1

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F0:Lat;

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-interface {v0, p0, v1}, Lat;->u(Landroid/view/View;[F)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->c0:[F

    invoke-static {v1, v0}, LyB2;->I([F[F)Z

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    move-object v1, p0

    :goto_0
    instance-of v2, v0, Landroid/view/ViewGroup;

    if-eqz v2, :cond_0

    move-object v1, v0

    check-cast v1, Landroid/view/View;

    move-object v0, v1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->W:[I

    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v2, 0x0

    aget v3, v0, v2

    int-to-float v3, v3

    const/4 v4, 0x1

    aget v5, v0, v4

    int-to-float v5, v5

    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    aget v1, v0, v2

    int-to-float v1, v1

    aget v0, v0, v4

    int-to-float v0, v0

    sub-float/2addr v3, v1

    sub-float/2addr v5, v0

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    const/16 v4, 0x20

    shl-long/2addr v0, v4

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    :cond_1
    return-void
.end method

.method public final B(Landroid/view/MotionEvent;)V
    .locals 9

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F0:Lat;

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-interface {v0, p0, v1}, Lat;->u(Landroid/view/View;[F)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->c0:[F

    invoke-static {v1, v0}, LyB2;->I([F[F)Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v5, v0

    const/16 v0, 0x20

    shl-long v2, v3, v0

    const-wide v7, 0xffffffffL

    and-long v4, v5, v7

    or-long/2addr v2, v4

    invoke-static {v2, v3, v1}, LVW0;->b(J[F)J

    move-result-wide v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v3

    shr-long v4, v1, v0

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    sub-float/2addr v3, v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    and-long/2addr v1, v7

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    sub-float/2addr p1, v1

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v3, p1

    shl-long v0, v1, v0

    and-long v2, v3, v7

    or-long/2addr v0, v2

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    return-void
.end method

.method public final C()Z
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/16 v0, 0x82

    const/4 v1, 0x0

    invoke-super {p0, v0, v1}, Landroid/view/ViewGroup;->requestFocus(ILandroid/graphics/Rect;)Z

    move-result v0

    return v0
.end method

.method public final D(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_5

    if-eqz p1, :cond_2

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->s()LtJ0;

    move-result-object v0

    sget-object v1, LtJ0;->a:LtJ0;

    if-ne v0, v1, :cond_1

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->T:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    iget-wide v0, v0, Leo1;->d:J

    invoke-static {v0, v1}, LqE;->f(J)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, LqE;->e(J)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    goto :goto_0

    :cond_1
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-ne p1, v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p1

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void

    :cond_4
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_5
    return-void
.end method

.method public final E(J)J
    .locals 6

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    const/16 v0, 0x20

    shr-long v1, p1, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget-wide v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    shr-long/2addr v2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    iget-wide v4, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    and-long/2addr v4, v2

    long-to-int p2, v4

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    sub-float/2addr p1, p2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long v4, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long v0, v4, v0

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->c0:[F

    invoke-static {p1, p2, v0}, LVW0;->b(J[F)J

    move-result-wide p1

    return-wide p1
.end method

.method public final F(Landroid/view/MotionEvent;)I
    .locals 10

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G0:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G0:Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v0

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lkt2;->a:LOl1;

    new-instance v3, Lcq1;

    invoke-direct {v3, v0}, Lcq1;-><init>(I)V

    invoke-virtual {v2, v3}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->H:LdO;

    invoke-virtual {v0, p1, p0}, LdO;->c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/AndroidComposeView;)LHw0;

    move-result-object v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView;->I:Lsc;

    if-eqz v2, :cond_9

    iget-object v1, v2, LHw0;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    move-object v5, v1

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x5

    if-ltz v5, :cond_3

    :goto_0
    add-int/lit8 v8, v5, -0x1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LWp1;

    iget-boolean v9, v9, LWp1;->e:Z

    if-eqz v9, :cond_1

    if-eqz v3, :cond_4

    if-eq v3, v7, :cond_4

    :cond_1
    if-gez v8, :cond_2

    goto :goto_1

    :cond_2
    move v5, v8

    goto :goto_0

    :cond_3
    :goto_1
    move-object v5, v6

    :cond_4
    check-cast v5, LWp1;

    if-eqz v5, :cond_5

    iget-wide v8, v5, LWp1;->d:J

    iput-wide v8, p0, Landroidx/compose/ui/platform/AndroidComposeView;->a:J

    :cond_5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->n(Landroid/view/MotionEvent;)Z

    move-result v1

    invoke-virtual {v4, v2, p0, v1}, Lsc;->d(LHw0;Landroidx/compose/ui/platform/AndroidComposeView;Z)I

    move-result v1

    iput-object v6, v2, LHw0;->c:Ljava/lang/Object;

    if-eqz v3, :cond_6

    if-ne v3, v7, :cond_7

    :cond_6
    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_8

    :cond_7
    return v1

    :cond_8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    iget-object v2, v0, LdO;->e:Ljava/lang/Cloneable;

    check-cast v2, Landroid/util/SparseBooleanArray;

    invoke-virtual {v2, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    iget-object v0, v0, LdO;->d:Ljava/lang/Cloneable;

    check-cast v0, Landroid/util/SparseLongArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->delete(I)V

    return v1

    :cond_9
    iget-boolean p1, v4, Lsc;->a:Z

    if-nez p1, :cond_a

    iget-object p1, v4, Lsc;->d:Ljava/lang/Object;

    check-cast p1, Lsr2;

    iget-object p1, p1, Lsr2;->b:Ljava/lang/Object;

    check-cast p1, LST0;

    invoke-virtual {p1}, LST0;->a()V

    iget-object p1, v4, Lsc;->c:Ljava/lang/Object;

    check-cast p1, Lhk0;

    invoke-virtual {p1}, Lhk0;->c()V

    :cond_a
    return v1
.end method

.method public final G(Landroid/view/MotionEvent;IJZ)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v5, p2

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v3, -0x1

    const/4 v6, 0x1

    if-eq v2, v6, :cond_1

    const/4 v7, 0x6

    if-eq v2, v7, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    goto :goto_0

    :cond_1
    const/16 v2, 0x9

    if-eq v5, v2, :cond_2

    const/16 v2, 0xa

    if-eq v5, v2, :cond_2

    const/4 v3, 0x0

    :cond_2
    :goto_0
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    if-ltz v3, :cond_3

    move v7, v6

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    :goto_1
    sub-int/2addr v2, v7

    if-nez v2, :cond_4

    return-void

    :cond_4
    new-array v7, v2, [Landroid/view/MotionEvent$PointerProperties;

    const/4 v8, 0x0

    :goto_2
    if-ge v8, v2, :cond_5

    new-instance v9, Landroid/view/MotionEvent$PointerProperties;

    invoke-direct {v9}, Landroid/view/MotionEvent$PointerProperties;-><init>()V

    aput-object v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_5
    new-array v8, v2, [Landroid/view/MotionEvent$PointerCoords;

    const/4 v9, 0x0

    :goto_3
    if-ge v9, v2, :cond_6

    new-instance v10, Landroid/view/MotionEvent$PointerCoords;

    invoke-direct {v10}, Landroid/view/MotionEvent$PointerCoords;-><init>()V

    aput-object v10, v8, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_6
    const/4 v9, 0x0

    :goto_4
    if-ge v9, v2, :cond_9

    if-ltz v3, :cond_8

    if-ge v9, v3, :cond_7

    goto :goto_5

    :cond_7
    move v10, v6

    goto :goto_6

    :cond_8
    :goto_5
    const/4 v10, 0x0

    :goto_6
    add-int/2addr v10, v9

    aget-object v11, v7, v9

    invoke-virtual {v1, v10, v11}, Landroid/view/MotionEvent;->getPointerProperties(ILandroid/view/MotionEvent$PointerProperties;)V

    aget-object v11, v8, v9

    invoke-virtual {v1, v10, v11}, Landroid/view/MotionEvent;->getPointerCoords(ILandroid/view/MotionEvent$PointerCoords;)V

    iget v10, v11, Landroid/view/MotionEvent$PointerCoords;->x:F

    iget v12, v11, Landroid/view/MotionEvent$PointerCoords;->y:F

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v13, v10

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v4, v10

    const/16 v10, 0x20

    shl-long/2addr v13, v10

    const-wide v15, 0xffffffffL

    and-long/2addr v4, v15

    or-long/2addr v4, v13

    invoke-virtual {v0, v4, v5}, Landroidx/compose/ui/platform/AndroidComposeView;->q(J)J

    move-result-wide v4

    shr-long v13, v4, v10

    long-to-int v10, v13

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    iput v10, v11, Landroid/view/MotionEvent$PointerCoords;->x:F

    and-long/2addr v4, v15

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    iput v4, v11, Landroid/view/MotionEvent$PointerCoords;->y:F

    add-int/lit8 v9, v9, 0x1

    move/from16 v5, p2

    goto :goto_4

    :cond_9
    if-eqz p5, :cond_a

    const/4 v10, 0x0

    goto :goto_7

    :cond_a
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v4

    move v10, v4

    :goto_7
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v3

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v11

    cmp-long v3, v3, v11

    if-nez v3, :cond_b

    move-wide/from16 v3, p3

    goto :goto_8

    :cond_b
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getDownTime()J

    move-result-wide v3

    :goto_8
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v9

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getXPrecision()F

    move-result v11

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getYPrecision()F

    move-result v12

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v13

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEdgeFlags()I

    move-result v14

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getSource()I

    move-result v15

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getFlags()I

    move-result v16

    move/from16 v5, p2

    move v6, v2

    move-wide v1, v3

    move-wide/from16 v3, p3

    invoke-static/range {v1 .. v16}, Landroid/view/MotionEvent;->obtain(JJII[Landroid/view/MotionEvent$PointerProperties;[Landroid/view/MotionEvent$PointerCoords;IIFFIIII)Landroid/view/MotionEvent;

    move-result-object v1

    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->H:LdO;

    invoke-virtual {v2, v1, v0}, LdO;->c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/AndroidComposeView;)LHw0;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v0, Landroidx/compose/ui/platform/AndroidComposeView;->I:Lsc;

    const/4 v4, 0x1

    invoke-virtual {v3, v2, v0, v4}, Lsc;->d(LHw0;Landroidx/compose/ui/platform/AndroidComposeView;Z)I

    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    return-void
.end method

.method public final H(Lkotlin/jvm/functions/Function2;LAF;)V
    .locals 5

    instance-of v0, p2, Lw8;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lw8;

    iget v1, v0, Lw8;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lw8;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lw8;

    invoke-direct {v0, p0, p2}, Lw8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;LAF;)V

    :goto_0
    iget-object p2, v0, Lw8;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lw8;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Ln8;

    const/4 v2, 0x3

    invoke-direct {p2, p0, v2}, Ln8;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;I)V

    iput v3, v0, Lw8;->h:I

    new-instance v2, LBR1;

    const/4 v3, 0x0

    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l0:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v2, p2, v4, p1, v3}, LBR1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {v2, v0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-void

    :cond_3
    :goto_1
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final I(Landroid/content/res/Configuration;)V
    .locals 4

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    new-instance v1, Landroid/content/res/Configuration;

    invoke-direct {v1, p1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->setConfiguration(Landroid/content/res/Configuration;)V

    iget v1, v0, Landroid/content/res/Configuration;->fontScale:F

    iget v2, p1, Landroid/content/res/Configuration;->fontScale:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_0

    iget v1, v0, Landroid/content/res/Configuration;->densityDpi:I

    iget v2, p1, Landroid/content/res/Configuration;->densityDpi:I

    if-eq v1, v2, :cond_1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LpY0;->a(Landroid/content/Context;)LeR;

    move-result-object v1

    invoke-direct {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->setDensity(LcR;)V

    :cond_1
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->diff(Landroid/content/res/Configuration;)I

    move-result v1

    const v2, -0x5000e280

    and-int/2addr v1, v2

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v2, 0x0

    const/16 v3, 0x1f

    if-lt v1, v3, :cond_3

    invoke-static {v0}, Li8;->a(Landroid/content/res/Configuration;)I

    move-result v0

    goto :goto_0

    :cond_3
    move v0, v2

    :goto_0
    if-lt v1, v3, :cond_4

    invoke-static {p1}, Li8;->a(Landroid/content/res/Configuration;)I

    move-result v2

    :cond_4
    if-eq v0, v2, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, LGz0;->I(Landroid/content/Context;)LJb0;

    move-result-object p1

    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->setFontFamilyResolver(LHb0;)V

    :cond_5
    return-void
.end method

.method public final J()V
    .locals 20

    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->W:[I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-wide v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->V:J

    const/16 v4, 0x20

    shr-long v5, v2, v4

    long-to-int v5, v5

    const-wide v6, 0xffffffffL

    and-long/2addr v2, v6

    long-to-int v2, v2

    const/4 v3, 0x0

    aget v8, v1, v3

    const/4 v9, 0x1

    if-ne v5, v8, :cond_0

    aget v10, v1, v9

    if-ne v2, v10, :cond_0

    iget-wide v10, v0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    const-wide/16 v12, 0x0

    cmp-long v10, v10, v12

    if-gez v10, :cond_1

    :cond_0
    aget v1, v1, v9

    int-to-long v10, v8

    shl-long/2addr v10, v4

    int-to-long v12, v1

    and-long/2addr v12, v6

    or-long/2addr v10, v12

    iput-wide v10, v0, Landroidx/compose/ui/platform/AndroidComposeView;->V:J

    const v1, 0x7fffffff

    if-eq v5, v1, :cond_1

    if-eq v2, v1, :cond_1

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v1, v1, LyJ0;->p:LmX0;

    invoke-virtual {v1}, LmX0;->w0()V

    move v1, v9

    goto :goto_0

    :cond_1
    move v1, v3

    :goto_0
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->I0:Landroid/view/View;

    if-nez v2, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    iput-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->I0:Landroid/view/View;

    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object v5

    iget-wide v10, v0, Landroidx/compose/ui/platform/AndroidComposeView;->V:J

    iget-wide v12, v0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    invoke-static {v12, v13}, LFB1;->A0(J)J

    move-result-wide v12

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v14, v0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    array-length v15, v14

    move/from16 v16, v3

    const/16 v3, 0x10

    const/16 v17, 0x2

    if-ge v15, v3, :cond_3

    move/from16 v3, v16

    goto/16 :goto_3

    :cond_3
    aget v3, v14, v16

    const/high16 v15, 0x3f800000    # 1.0f

    cmpg-float v3, v3, v15

    const/16 v18, 0x0

    if-nez v3, :cond_4

    aget v3, v14, v9

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    aget v3, v14, v17

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    const/4 v3, 0x4

    aget v3, v14, v3

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    const/4 v3, 0x5

    aget v3, v14, v3

    cmpg-float v3, v3, v15

    if-nez v3, :cond_4

    const/4 v3, 0x6

    aget v3, v14, v3

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    const/16 v3, 0x8

    aget v3, v14, v3

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    const/16 v3, 0x9

    aget v3, v14, v3

    cmpg-float v3, v3, v18

    if-nez v3, :cond_4

    const/16 v3, 0xa

    aget v3, v14, v3

    cmpg-float v3, v3, v15

    if-nez v3, :cond_4

    move v3, v9

    goto :goto_1

    :cond_4
    move/from16 v3, v16

    :goto_1
    const/16 v19, 0xc

    aget v19, v14, v19

    cmpg-float v19, v19, v18

    if-nez v19, :cond_5

    const/16 v19, 0xd

    aget v19, v14, v19

    cmpg-float v19, v19, v18

    if-nez v19, :cond_5

    const/16 v19, 0xe

    aget v19, v14, v19

    cmpg-float v18, v19, v18

    if-nez v18, :cond_5

    const/16 v18, 0xf

    aget v18, v14, v18

    cmpg-float v15, v18, v15

    if-nez v15, :cond_5

    move v15, v9

    goto :goto_2

    :cond_5
    move/from16 v15, v16

    :goto_2
    shl-int/2addr v3, v9

    or-int/2addr v3, v15

    :goto_3
    iget-object v15, v5, LkE1;->b:Loa2;

    and-int/lit8 v3, v3, 0x2

    if-nez v3, :cond_6

    :goto_4
    move-wide/from16 v17, v6

    goto :goto_5

    :cond_6
    const/4 v14, 0x0

    goto :goto_4

    :goto_5
    iget-wide v6, v15, Loa2;->d:J

    invoke-static {v12, v13, v6, v7}, Lyx0;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_7

    iput-wide v12, v15, Loa2;->d:J

    move v3, v9

    goto :goto_6

    :cond_7
    move/from16 v3, v16

    :goto_6
    iget-wide v6, v15, Loa2;->e:J

    invoke-static {v10, v11, v6, v7}, Lyx0;->a(JJ)Z

    move-result v6

    if-nez v6, :cond_8

    iput-wide v10, v15, Loa2;->e:J

    move v3, v9

    :cond_8
    if-eqz v14, :cond_9

    iput-object v14, v15, Loa2;->g:[F

    move v3, v9

    :cond_9
    int-to-long v6, v8

    shl-long/2addr v6, v4

    int-to-long v10, v2

    and-long v10, v10, v17

    or-long/2addr v6, v10

    iget-wide v10, v15, Loa2;->f:J

    cmp-long v2, v6, v10

    if-eqz v2, :cond_a

    iput-wide v6, v15, Loa2;->f:J

    move v3, v9

    :cond_a
    if-nez v3, :cond_c

    iget-boolean v2, v5, LkE1;->e:Z

    if-eqz v2, :cond_b

    goto :goto_7

    :cond_b
    move/from16 v3, v16

    goto :goto_8

    :cond_c
    :goto_7
    move v3, v9

    :goto_8
    iput-boolean v3, v5, LkE1;->e:Z

    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    invoke-virtual {v2, v1}, LkX0;->a(Z)V

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object v1

    invoke-virtual {v1}, LkE1;->a()V

    return-void
.end method

.method public final K(F)V
    .locals 2

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    cmpl-float v1, p1, v0

    if-lez v1, :cond_1

    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y0:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y0:F

    cmpl-float v0, p1, v0

    if-lez v0, :cond_3

    :cond_0
    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y0:F

    return-void

    :cond_1
    cmpg-float v0, p1, v0

    if-gez v0, :cond_3

    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    cmpg-float v0, p1, v0

    if-gez v0, :cond_3

    :cond_2
    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    :cond_3
    return-void
.end method

.method public final a(Ljb0;Ljb0;)V
    .locals 13

    if-eqz p1, :cond_1e

    move-object v0, p1

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    const-string v2, "visitAncestors called on an unattached node"

    if-nez v1, :cond_0

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    const/4 v1, 0x0

    move-object v3, v1

    :goto_0
    const/16 v4, 0x10

    const/high16 v5, 0x200000

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz p1, :cond_c

    iget-object v8, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v8, v8, LqN;->g:Ljava/lang/Object;

    check-cast v8, Lg11;

    invoke-virtual {v8}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v8

    and-int/2addr v8, v5

    if-eqz v8, :cond_a

    :goto_1
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v5

    if-eqz v8, :cond_9

    move-object v8, v0

    move-object v9, v1

    :goto_2
    if-eqz v8, :cond_9

    instance-of v10, v8, Lav0;

    if-eqz v10, :cond_2

    if-nez v3, :cond_1

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_2
    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v5

    if-eqz v10, :cond_8

    instance-of v10, v8, LLQ;

    if-eqz v10, :cond_8

    move-object v10, v8

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    move v11, v6

    :goto_3
    if-eqz v10, :cond_7

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/2addr v12, v5

    if-eqz v12, :cond_6

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v7, :cond_3

    move-object v8, v10

    goto :goto_4

    :cond_3
    if-nez v9, :cond_4

    new-instance v9, LX31;

    new-array v12, v4, [Lg11;

    invoke-direct {v9, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v8, :cond_5

    invoke-virtual {v9, v8}, LX31;->b(Ljava/lang/Object;)V

    move-object v8, v1

    :cond_5
    invoke-virtual {v9, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_4
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    goto :goto_3

    :cond_7
    if-ne v11, v7, :cond_8

    goto :goto_2

    :cond_8
    :goto_5
    invoke-static {v9}, LIK1;->M(LX31;)Lg11;

    move-result-object v8

    goto :goto_2

    :cond_9
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_a
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_b

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_b

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_b
    move-object v0, v1

    goto/16 :goto_0

    :cond_c
    if-nez v3, :cond_d

    goto/16 :goto_e

    :cond_d
    if-eqz p2, :cond_1b

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p1

    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result p1

    if-nez p1, :cond_e

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_e
    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p1

    invoke-static {p2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    move-object v0, v1

    :goto_6
    if-eqz p2, :cond_1a

    iget-object v2, p2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v2, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, v5

    if-eqz v2, :cond_18

    :goto_7
    if-eqz p1, :cond_18

    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/2addr v2, v5

    if-eqz v2, :cond_17

    move-object v2, p1

    move-object v8, v1

    :goto_8
    if-eqz v2, :cond_17

    instance-of v9, v2, Lav0;

    if-eqz v9, :cond_10

    if-nez v0, :cond_f

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    :cond_f
    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_10
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v5

    if-eqz v9, :cond_16

    instance-of v9, v2, LLQ;

    if-eqz v9, :cond_16

    move-object v9, v2

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    move v10, v6

    :goto_9
    if-eqz v9, :cond_15

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v5

    if-eqz v11, :cond_14

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v7, :cond_11

    move-object v2, v9

    goto :goto_a

    :cond_11
    if-nez v8, :cond_12

    new-instance v8, LX31;

    new-array v11, v4, [Lg11;

    invoke-direct {v8, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_12
    if-eqz v2, :cond_13

    invoke-virtual {v8, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v1

    :cond_13
    invoke-virtual {v8, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_14
    :goto_a
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_9

    :cond_15
    if-ne v10, v7, :cond_16

    goto :goto_8

    :cond_16
    :goto_b
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_8

    :cond_17
    invoke-virtual {p1}, Lg11;->getParent$ui()Lg11;

    move-result-object p1

    goto :goto_7

    :cond_18
    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    if-eqz p2, :cond_19

    iget-object p1, p2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz p1, :cond_19

    iget-object p1, p1, LqN;->f:Ljava/lang/Object;

    check-cast p1, Lw52;

    goto :goto_6

    :cond_19
    move-object p1, v1

    goto :goto_6

    :cond_1a
    move-object v1, v0

    :cond_1b
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result p1

    move p2, v6

    :goto_c
    if-ge p2, p1, :cond_1e

    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lav0;

    if-eqz v1, :cond_1c

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_d

    :cond_1c
    move v2, v6

    :goto_d
    if-nez v2, :cond_1d

    invoke-interface {v0}, Lav0;->g0()V

    :cond_1d
    add-int/lit8 p2, p2, 0x1

    goto :goto_c

    :cond_1e
    :goto_e
    return-void
.end method

.method public final addFocusables(Ljava/util/ArrayList;II)V
    .locals 12

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    iget-object v0, v0, LVa0;->c:Ljb0;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_c

    :cond_0
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    const-string v2, "visitSubtreeIf called on an unattached node"

    if-nez v1, :cond_1

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    new-instance v1, LX31;

    const/16 v3, 0x10

    new-array v4, v3, [Lg11;

    invoke-direct {v1, v4}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    if-nez v4, :cond_2

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-static {v1, v0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1, v4}, LX31;->b(Ljava/lang/Object;)V

    :goto_0
    iget v0, v1, LX31;->c:I

    if-eqz v0, :cond_1a

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {v1, v0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_19

    move-object v4, v0

    :goto_1
    if-eqz v4, :cond_19

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_18

    const/4 v5, 0x0

    move-object v6, v4

    move-object v7, v5

    :goto_2
    if-eqz v6, :cond_18

    instance-of v8, v6, Ljb0;

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v8, :cond_11

    check-cast v6, Ljb0;

    invoke-virtual {v6}, Lg11;->isAttached()Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-virtual {v6}, Ljb0;->t0()LXa0;

    move-result-object v6

    iget-boolean v6, v6, LXa0;->a:Z

    if-eqz v6, :cond_17

    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addFocusables(Ljava/util/ArrayList;II)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p2

    check-cast p2, LVa0;

    iget-object p2, p2, LVa0;->c:Ljb0;

    invoke-virtual {p2}, Lg11;->isAttached()Z

    move-result p3

    if-nez p3, :cond_3

    goto/16 :goto_9

    :cond_3
    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p3

    invoke-virtual {p3}, Lg11;->isAttached()Z

    move-result p3

    if-nez p3, :cond_4

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    new-instance p3, LX31;

    new-array v0, v3, [Lg11;

    invoke-direct {p3, v0}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    if-nez v0, :cond_5

    invoke-interface {p2}, LJQ;->getNode()Lg11;

    move-result-object p2

    invoke-static {p3, p2}, LIK1;->K(LX31;Lg11;)V

    goto :goto_3

    :cond_5
    invoke-virtual {p3, v0}, LX31;->b(Ljava/lang/Object;)V

    :goto_3
    iget p2, p3, LX31;->c:I

    if-eqz p2, :cond_10

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {p3, p2}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lg11;

    invoke-virtual {p2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v0

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_f

    move-object v0, p2

    :goto_4
    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/lit16 v1, v1, 0x400

    if-eqz v1, :cond_e

    move-object v1, v0

    move-object v2, v5

    :goto_5
    if-eqz v1, :cond_e

    instance-of v4, v1, Ljb0;

    if-eqz v4, :cond_7

    check-cast v1, Ljb0;

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_8

    :cond_6
    invoke-virtual {v1}, Ljb0;->t0()LXa0;

    move-result-object v4

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v6

    if-eqz v6, :cond_d

    iget-boolean v1, v1, Ljb0;->a:Z

    if-nez v1, :cond_d

    iget-boolean v1, v4, LXa0;->a:Z

    if-eqz v1, :cond_d

    goto/16 :goto_c

    :cond_7
    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_d

    instance-of v4, v1, LLQ;

    if-eqz v4, :cond_d

    move-object v4, v1

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    move v6, v10

    :goto_6
    if-eqz v4, :cond_c

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_b

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v9, :cond_8

    move-object v1, v4

    goto :goto_7

    :cond_8
    if-nez v2, :cond_9

    new-instance v2, LX31;

    new-array v7, v3, [Lg11;

    invoke-direct {v2, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_9
    if-eqz v1, :cond_a

    invoke-virtual {v2, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v5

    :cond_a
    invoke-virtual {v2, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_b
    :goto_7
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_6

    :cond_c
    if-ne v6, v9, :cond_d

    goto :goto_5

    :cond_d
    :goto_8
    invoke-static {v2}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_5

    :cond_e
    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    goto :goto_4

    :cond_f
    invoke-static {p3, p2}, LIK1;->K(LX31;Lg11;)V

    goto/16 :goto_3

    :cond_10
    :goto_9
    if-eqz p1, :cond_1a

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void

    :cond_11
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_17

    instance-of v8, v6, LLQ;

    if-eqz v8, :cond_17

    move-object v8, v6

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    :goto_a
    if-eqz v8, :cond_16

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/lit16 v11, v11, 0x400

    if-eqz v11, :cond_15

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v9, :cond_12

    move-object v6, v8

    goto :goto_b

    :cond_12
    if-nez v7, :cond_13

    new-instance v7, LX31;

    new-array v11, v3, [Lg11;

    invoke-direct {v7, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_13
    if-eqz v6, :cond_14

    invoke-virtual {v7, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_14
    invoke-virtual {v7, v8}, LX31;->b(Ljava/lang/Object;)V

    :cond_15
    :goto_b
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_a

    :cond_16
    if-ne v10, v9, :cond_17

    goto/16 :goto_2

    :cond_17
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto/16 :goto_2

    :cond_18
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto/16 :goto_1

    :cond_19
    invoke-static {v1, v0}, LIK1;->K(LX31;Lg11;)V

    goto/16 :goto_0

    :cond_1a
    :goto_c
    return-void
.end method

.method public final addView(Landroid/view/View;)V
    .locals 1

    const/4 v0, -0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->addView(Landroid/view/View;I)V

    return-void
.end method

.method public final addView(Landroid/view/View;I)V
    .locals 2

    .line 2
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/view/ViewGroup;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    :cond_0
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, p1, p2, v0, v1}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;II)V
    .locals 1

    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    .line 5
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 6
    iput p3, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    const/4 p2, 0x1

    const/4 p3, -0x1

    .line 7
    invoke-virtual {p0, p1, p3, v0, p2}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, p1, p2, p3, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    const/4 v0, -0x1

    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, p1, v0, p2, v1}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    return-void
.end method

.method public final autofill(Landroid/util/SparseArray;)V
    .locals 10

    const/4 v0, 0x0

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v1, :cond_4

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    move v3, v0

    :goto_0
    if-ge v3, v2, :cond_4

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {p1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/autofill/AutofillValue;

    iget-object v6, v1, La8;->b:LTP1;

    iget-object v6, v6, LTP1;->c:Lwx0;

    invoke-virtual {v6, v4}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v4

    if-eqz v4, :cond_3

    iget-object v4, v4, LKP1;->a:LO31;

    sget-object v6, LJP1;->g:LXP1;

    invoke-virtual {v4, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const/4 v7, 0x0

    if-nez v6, :cond_0

    move-object v6, v7

    :cond_0
    check-cast v6, Lz2;

    if-eqz v6, :cond_1

    iget-object v6, v6, Lz2;->b:LGe0;

    check-cast v6, Lkotlin/jvm/functions/Function1;

    if-eqz v6, :cond_1

    new-instance v8, Lwd;

    invoke-virtual {v5}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Lwd;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    :cond_1
    sget-object v6, LJP1;->h:LXP1;

    invoke-virtual {v4, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_1

    :cond_2
    move-object v7, v4

    :goto_1
    check-cast v7, Lz2;

    if-eqz v7, :cond_3

    iget-object v4, v7, Lz2;->b:LGe0;

    check-cast v4, Lkotlin/jvm/functions/Function1;

    if-eqz v4, :cond_3

    new-instance v6, Ly9;

    invoke-direct {v6, v5}, Ly9;-><init>(Landroid/view/autofill/AutofillValue;)V

    invoke-interface {v4, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    if-eqz v1, :cond_b

    iget-object v1, v1, LTs;->c:Ljava/lang/Object;

    check-cast v1, Lcl;

    iget-object v2, v1, Lcl;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    :goto_2
    if-ge v0, v2, :cond_b

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/autofill/AutofillValue;

    invoke-virtual {v4}, Landroid/view/autofill/AutofillValue;->isText()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v4}, Landroid/view/autofill/AutofillValue;->getTextValue()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    iget-object v4, v1, Lcl;->a:Ljava/util/LinkedHashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_6

    goto :goto_3

    :cond_6
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_7
    invoke-virtual {v4}, Landroid/view/autofill/AutofillValue;->isDate()Z

    move-result v3

    if-nez v3, :cond_a

    invoke-virtual {v4}, Landroid/view/autofill/AutofillValue;->isList()Z

    move-result v3

    if-nez v3, :cond_9

    invoke-virtual {v4}, Landroid/view/autofill/AutofillValue;->isToggle()Z

    move-result v3

    if-nez v3, :cond_8

    :goto_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_8
    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: b/138604541:  Add onFill() callback for toggle"

    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: b/138604541: Add onFill() callback for list"

    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, LA91;

    const-string v0, "An operation is not implemented: b/138604541: Add onFill() callback for date"

    invoke-direct {p1, v0}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    :goto_4
    return-void
.end method

.method public final canScrollHorizontally(I)Z
    .locals 4

    const/4 v0, 0x0

    iget-wide v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->a:J

    iget-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    invoke-virtual {v3, p1, v1, v2, v0}, LC8;->m(IJZ)Z

    move-result p1

    return p1
.end method

.method public final canScrollVertically(I)Z
    .locals 4

    const/4 v0, 0x1

    iget-wide v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->a:J

    iget-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    invoke-virtual {v3, p1, v1, v2, v0}, LC8;->m(IJZ)Z

    move-result p1

    return p1
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-static {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->k(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v1

    invoke-virtual {v1}, LOW1;->m()V

    iput-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F:Z

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->q:Lwu;

    iget-object v1, v0, Lwu;->a:Ld8;

    iget-object v2, v1, Ld8;->a:Landroid/graphics/Canvas;

    iput-object p1, v1, Ld8;->a:Landroid/graphics/Canvas;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v1, v4}, Landroidx/compose/ui/node/LayoutNode;->j(Ltu;Lri0;)V

    iget-object v0, v0, Lwu;->a:Ld8;

    iput-object v2, v0, Ld8;->a:Landroid/graphics/Canvas;

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->D:LE31;

    invoke-virtual {v0}, LE31;->i()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget v1, v0, LE31;->b:I

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-virtual {v0, v3}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LFj1;

    check-cast v5, Lui0;

    invoke-virtual {v5}, Lui0;->f()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    sget v1, LQn2;->a:I

    invoke-virtual {v0}, LE31;->d()V

    iput-boolean v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F:Z

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E:LE31;

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, LE31;->b(LE31;)V

    invoke-virtual {v1}, LE31;->d()V

    :cond_2
    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    if-eqz v0, :cond_5

    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y0:F

    invoke-static {p0, v0}, LCe;->a(Landroid/view/View;F)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->k:Landroid/view/View;

    if-eqz v0, :cond_4

    iget v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    invoke-static {v0, v1}, LCe;->a(Landroid/view/View;F)V

    iget v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    move-result-wide v1

    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    :cond_3
    const/high16 p1, 0x7fc00000    # Float.NaN

    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y0:F

    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z0:F

    goto :goto_1

    :cond_4
    const-string p1, "frameRateCategoryView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v4

    :cond_5
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object p1

    invoke-virtual {p1}, LkE1;->a()V

    return-void
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 42

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-boolean v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    const/16 v3, 0x8

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->B0:Lj8;

    invoke-virtual {v0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v5

    if-ne v5, v3, :cond_0

    iput-boolean v4, v0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lj8;->run()V

    :cond_1
    :goto_0
    invoke-static {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->m(Landroid/view/MotionEvent;)Z

    move-result v2

    if-nez v2, :cond_8e

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-nez v2, :cond_2

    goto/16 :goto_55

    :cond_2
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const-string v5, "visitAncestors called on an unattached node"

    const/4 v6, -0x1

    const/16 v8, 0x10

    const/4 v9, 0x1

    if-ne v2, v3, :cond_33

    const/high16 v2, 0x400000

    invoke-virtual {v1, v2}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v2

    const/16 v3, 0x1a

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getAxisValue(I)F

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledVerticalScrollFactor()F

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledHorizontalScrollFactor()F

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getDeviceId()I

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    new-instance v3, Lf3;

    const/4 v10, 0x2

    invoke-direct {v3, v10, v0, v1}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast v2, LVa0;

    iget-object v1, v2, LVa0;->d:LQa0;

    iget-boolean v1, v1, LQa0;->e:Z

    if-eqz v1, :cond_3

    const-string v1, "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated."

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return v4

    :cond_3
    iget-object v1, v2, LVa0;->c:Ljb0;

    invoke-static {v1}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_4

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-static {v1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_f

    iget-object v10, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v10, v10, LqN;->g:Ljava/lang/Object;

    check-cast v10, Lg11;

    invoke-virtual {v10}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x4000

    if-eqz v10, :cond_d

    :goto_2
    if-eqz v2, :cond_d

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/lit16 v10, v10, 0x4000

    if-eqz v10, :cond_c

    move-object v10, v2

    const/4 v11, 0x0

    :goto_3
    if-eqz v10, :cond_c

    instance-of v12, v10, Ll8;

    if-eqz v12, :cond_5

    goto :goto_6

    :cond_5
    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/lit16 v12, v12, 0x4000

    if-eqz v12, :cond_b

    instance-of v12, v10, LLQ;

    if-eqz v12, :cond_b

    move-object v12, v10

    check-cast v12, LLQ;

    iget-object v12, v12, LLQ;->b:Lg11;

    move v13, v4

    :goto_4
    if-eqz v12, :cond_a

    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/lit16 v14, v14, 0x4000

    if-eqz v14, :cond_9

    add-int/lit8 v13, v13, 0x1

    if-ne v13, v9, :cond_6

    move-object v10, v12

    goto :goto_5

    :cond_6
    if-nez v11, :cond_7

    new-instance v11, LX31;

    new-array v14, v8, [Lg11;

    invoke-direct {v11, v14}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v10, :cond_8

    invoke-virtual {v11, v10}, LX31;->b(Ljava/lang/Object;)V

    const/4 v10, 0x0

    :cond_8
    invoke-virtual {v11, v12}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v12}, Lg11;->getChild$ui()Lg11;

    move-result-object v12

    goto :goto_4

    :cond_a
    if-ne v13, v9, :cond_b

    goto :goto_3

    :cond_b
    invoke-static {v11}, LIK1;->M(LX31;)Lg11;

    move-result-object v10

    goto :goto_3

    :cond_c
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    goto :goto_2

    :cond_d
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_e

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_e

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto :goto_1

    :cond_e
    const/4 v2, 0x0

    goto :goto_1

    :cond_f
    const/4 v10, 0x0

    :goto_6
    check-cast v10, Ll8;

    goto :goto_7

    :cond_10
    const/4 v10, 0x0

    :goto_7
    if-eqz v10, :cond_32

    move-object v1, v10

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_11

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :cond_11
    invoke-virtual {v1}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    invoke-static {v10}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    const/4 v10, 0x0

    :goto_8
    if-eqz v5, :cond_1d

    iget-object v11, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v11, v11, LqN;->g:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-virtual {v11}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v11

    and-int/lit16 v11, v11, 0x4000

    if-eqz v11, :cond_1b

    :goto_9
    if-eqz v2, :cond_1b

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/lit16 v11, v11, 0x4000

    if-eqz v11, :cond_1a

    move-object v11, v2

    const/4 v12, 0x0

    :goto_a
    if-eqz v11, :cond_1a

    instance-of v13, v11, Ll8;

    if-eqz v13, :cond_13

    if-nez v10, :cond_12

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_12
    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_13
    invoke-virtual {v11}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/lit16 v13, v13, 0x4000

    if-eqz v13, :cond_19

    instance-of v13, v11, LLQ;

    if-eqz v13, :cond_19

    move-object v13, v11

    check-cast v13, LLQ;

    iget-object v13, v13, LLQ;->b:Lg11;

    move v14, v4

    :goto_b
    if-eqz v13, :cond_18

    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v15

    and-int/lit16 v15, v15, 0x4000

    if-eqz v15, :cond_17

    add-int/lit8 v14, v14, 0x1

    if-ne v14, v9, :cond_14

    move-object v11, v13

    goto :goto_c

    :cond_14
    if-nez v12, :cond_15

    new-instance v12, LX31;

    new-array v15, v8, [Lg11;

    invoke-direct {v12, v15}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_15
    if-eqz v11, :cond_16

    invoke-virtual {v12, v11}, LX31;->b(Ljava/lang/Object;)V

    const/4 v11, 0x0

    :cond_16
    invoke-virtual {v12, v13}, LX31;->b(Ljava/lang/Object;)V

    :cond_17
    :goto_c
    invoke-virtual {v13}, Lg11;->getChild$ui()Lg11;

    move-result-object v13

    goto :goto_b

    :cond_18
    if-ne v14, v9, :cond_19

    goto :goto_a

    :cond_19
    :goto_d
    invoke-static {v12}, LIK1;->M(LX31;)Lg11;

    move-result-object v11

    goto :goto_a

    :cond_1a
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    goto :goto_9

    :cond_1b
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    if-eqz v5, :cond_1c

    iget-object v2, v5, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_1c

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto/16 :goto_8

    :cond_1c
    const/4 v2, 0x0

    goto/16 :goto_8

    :cond_1d
    if-eqz v10, :cond_1f

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v2

    add-int/2addr v2, v6

    if-ltz v2, :cond_1f

    :goto_e
    add-int/lit8 v5, v2, -0x1

    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll8;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-gez v5, :cond_1e

    goto :goto_f

    :cond_1e
    move v2, v5

    goto :goto_e

    :cond_1f
    :goto_f
    invoke-virtual {v1}, Lg11;->getNode()Lg11;

    move-result-object v2

    const/4 v5, 0x0

    :goto_10
    if-eqz v2, :cond_27

    instance-of v6, v2, Ll8;

    if-eqz v6, :cond_20

    check-cast v2, Ll8;

    goto :goto_13

    :cond_20
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x4000

    if-eqz v6, :cond_26

    instance-of v6, v2, LLQ;

    if-eqz v6, :cond_26

    move-object v6, v2

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    move v11, v4

    :goto_11
    if-eqz v6, :cond_25

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/lit16 v12, v12, 0x4000

    if-eqz v12, :cond_24

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v9, :cond_21

    move-object v2, v6

    goto :goto_12

    :cond_21
    if-nez v5, :cond_22

    new-instance v5, LX31;

    new-array v12, v8, [Lg11;

    invoke-direct {v5, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_22
    if-eqz v2, :cond_23

    invoke-virtual {v5, v2}, LX31;->b(Ljava/lang/Object;)V

    const/4 v2, 0x0

    :cond_23
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_24
    :goto_12
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_11

    :cond_25
    if-ne v11, v9, :cond_26

    goto :goto_10

    :cond_26
    :goto_13
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_10

    :cond_27
    invoke-virtual {v3}, Lf3;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_28

    goto/16 :goto_19

    :cond_28
    invoke-virtual {v1}, Lg11;->getNode()Lg11;

    move-result-object v1

    const/4 v2, 0x0

    :goto_14
    if-eqz v1, :cond_30

    instance-of v3, v1, Ll8;

    if-eqz v3, :cond_29

    check-cast v1, Ll8;

    goto :goto_17

    :cond_29
    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/lit16 v3, v3, 0x4000

    if-eqz v3, :cond_2f

    instance-of v3, v1, LLQ;

    if-eqz v3, :cond_2f

    move-object v3, v1

    check-cast v3, LLQ;

    iget-object v3, v3, LLQ;->b:Lg11;

    move v5, v4

    :goto_15
    if-eqz v3, :cond_2e

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/lit16 v6, v6, 0x4000

    if-eqz v6, :cond_2d

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v9, :cond_2a

    move-object v1, v3

    goto :goto_16

    :cond_2a
    if-nez v2, :cond_2b

    new-instance v2, LX31;

    new-array v6, v8, [Lg11;

    invoke-direct {v2, v6}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2b
    if-eqz v1, :cond_2c

    invoke-virtual {v2, v1}, LX31;->b(Ljava/lang/Object;)V

    const/4 v1, 0x0

    :cond_2c
    invoke-virtual {v2, v3}, LX31;->b(Ljava/lang/Object;)V

    :cond_2d
    :goto_16
    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    goto :goto_15

    :cond_2e
    if-ne v5, v9, :cond_2f

    goto :goto_14

    :cond_2f
    :goto_17
    invoke-static {v2}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_14

    :cond_30
    if-eqz v10, :cond_32

    invoke-interface {v10}, Ljava/util/Collection;->size()I

    move-result v1

    move v2, v4

    :goto_18
    if-ge v2, v1, :cond_32

    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll8;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v2, v2, 0x1

    goto :goto_18

    :cond_31
    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->j(Landroid/view/MotionEvent;)I

    move-result v1

    and-int/2addr v1, v9

    if-eqz v1, :cond_32

    :goto_19
    return v9

    :cond_32
    return v4

    :cond_33
    const/high16 v2, 0x200000

    invoke-virtual {v1, v2}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v3

    if-eqz v3, :cond_8d

    iget-object v3, v0, Landroidx/compose/ui/platform/AndroidComposeView;->c:LQu0;

    iget-object v10, v0, Landroidx/compose/ui/platform/AndroidComposeView;->H:LdO;

    iget-object v11, v10, LdO;->g:Ljava/lang/Object;

    check-cast v11, LST0;

    iget-object v12, v10, LdO;->d:Ljava/lang/Cloneable;

    check-cast v12, Landroid/util/SparseLongArray;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v13

    invoke-virtual {v10, v1}, LdO;->b(Landroid/view/MotionEvent;)V

    const/4 v14, 0x3

    const/4 v15, 0x2

    if-ne v13, v14, :cond_34

    invoke-virtual {v12}, Landroid/util/SparseLongArray;->clear()V

    iget-object v1, v10, LdO;->e:Ljava/lang/Cloneable;

    check-cast v1, Landroid/util/SparseBooleanArray;

    invoke-virtual {v1}, Landroid/util/SparseBooleanArray;->clear()V

    move-object/from16 v22, v5

    move/from16 v16, v6

    move/from16 v18, v8

    const/4 v3, 0x0

    goto/16 :goto_2d

    :cond_34
    invoke-virtual {v10, v1}, LdO;->a(Landroid/view/MotionEvent;)V

    const/4 v14, 0x6

    if-eq v13, v9, :cond_36

    if-eq v13, v14, :cond_35

    move/from16 v16, v6

    goto :goto_1a

    :cond_35
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v16

    move/from16 v40, v16

    move/from16 v16, v6

    move/from16 v6, v40

    goto :goto_1a

    :cond_36
    move/from16 v16, v6

    move v6, v4

    :goto_1a
    const/4 v7, 0x5

    if-eqz v13, :cond_37

    if-eq v13, v15, :cond_37

    if-eq v13, v7, :cond_37

    move/from16 v17, v4

    :goto_1b
    move/from16 v18, v8

    goto :goto_1c

    :cond_37
    move/from16 v17, v9

    goto :goto_1b

    :goto_1c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v8

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14, v8}, Ljava/util/ArrayList;-><init>(I)V

    move v7, v4

    :goto_1d
    if-ge v7, v8, :cond_40

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v15

    move/from16 v19, v9

    invoke-virtual {v12, v15}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    move-result v9

    const-wide/16 v20, 0x1

    if-ltz v9, :cond_38

    invoke-virtual {v12, v9}, Landroid/util/SparseLongArray;->valueAt(I)J

    move-result-wide v22

    move-wide/from16 v40, v22

    move-object/from16 v22, v5

    move-wide/from16 v4, v40

    move-object/from16 v24, v3

    goto :goto_1e

    :cond_38
    move-object/from16 v22, v5

    iget-wide v4, v10, LdO;->a:J

    move-object/from16 v24, v3

    add-long v2, v4, v20

    iput-wide v2, v10, LdO;->a:J

    invoke-virtual {v12, v15, v4, v5}, Landroid/util/SparseLongArray;->put(IJ)V

    :goto_1e
    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getX(I)F

    move-result v2

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getY(I)F

    move-result v3

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    move-object v15, v10

    int-to-long v9, v2

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    const/16 v25, 0x20

    shl-long v9, v9, v25

    const-wide v26, 0xffffffffL

    and-long v2, v2, v26

    or-long v30, v9, v2

    if-eq v7, v6, :cond_39

    move/from16 v32, v19

    goto :goto_1f

    :cond_39
    const/16 v32, 0x0

    :goto_1f
    invoke-virtual {v11, v4, v5}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LY11;

    const-wide/32 v9, 0x7fffffff

    if-ne v7, v6, :cond_3a

    invoke-virtual {v11, v4, v5}, LST0;->f(J)V

    move-wide v3, v4

    move-wide/from16 v33, v9

    move/from16 v9, v25

    const v5, 0xffff

    goto :goto_21

    :cond_3a
    if-eqz v17, :cond_3b

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v28

    and-long v28, v28, v9

    shl-long v28, v28, v19

    or-long v28, v20, v28

    move-wide/from16 v33, v9

    shr-long v9, v30, v25

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    float-to-int v9, v9

    int-to-short v9, v9

    move-wide/from16 v35, v4

    const v5, 0xffff

    and-long v3, v30, v26

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    float-to-int v3, v3

    int-to-short v3, v3

    shl-int/lit8 v4, v9, 0x10

    and-int/2addr v3, v5

    or-int/2addr v3, v4

    int-to-long v3, v3

    shl-long v3, v3, v25

    or-long v3, v28, v3

    new-instance v9, LY11;

    invoke-direct {v9, v3, v4}, LY11;-><init>(J)V

    move-wide/from16 v3, v35

    invoke-virtual {v11, v3, v4, v9}, LST0;->e(JLjava/lang/Object;)V

    :goto_20
    move/from16 v9, v25

    goto :goto_21

    :cond_3b
    move-wide v3, v4

    move-wide/from16 v33, v9

    const v5, 0xffff

    goto :goto_20

    :goto_21
    new-instance v25, LRu0;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v28

    move-wide/from16 v34, v33

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getPressure(I)F

    move-result v33

    move/from16 v36, v5

    move v10, v6

    if-eqz v2, :cond_3c

    iget-wide v5, v2, LY11;->a:J

    shr-long v5, v5, v19

    and-long v5, v5, v34

    :goto_22
    move-wide/from16 v34, v5

    goto :goto_23

    :cond_3c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v5

    goto :goto_22

    :goto_23
    if-eqz v2, :cond_3d

    iget-wide v5, v2, LY11;->a:J

    ushr-long/2addr v5, v9

    long-to-int v5, v5

    ushr-int/lit8 v6, v5, 0x10

    int-to-short v6, v6

    int-to-float v6, v6

    and-int v5, v5, v36

    int-to-short v5, v5

    int-to-float v5, v5

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    move/from16 v36, v9

    move/from16 v39, v10

    int-to-long v9, v6

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    shl-long v9, v9, v36

    and-long v5, v5, v26

    or-long/2addr v5, v9

    move-wide/from16 v36, v5

    goto :goto_24

    :cond_3d
    move/from16 v39, v10

    move-wide/from16 v36, v30

    :goto_24
    if-eqz v2, :cond_3f

    iget-wide v5, v2, LY11;->a:J

    and-long v5, v5, v20

    const-wide/16 v9, 0x0

    cmp-long v2, v5, v9

    if-eqz v2, :cond_3e

    move/from16 v2, v19

    goto :goto_25

    :cond_3e
    const/4 v2, 0x0

    :goto_25
    move/from16 v38, v2

    :goto_26
    move-wide/from16 v26, v3

    goto :goto_27

    :cond_3f
    const/16 v38, 0x0

    goto :goto_26

    :goto_27
    invoke-direct/range {v25 .. v38}, LRu0;-><init>(JJJZFJJZ)V

    move-object/from16 v2, v25

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    move-object v10, v15

    move/from16 v9, v19

    move-object/from16 v5, v22

    move-object/from16 v3, v24

    move/from16 v6, v39

    const/high16 v2, 0x200000

    const/4 v4, 0x0

    const/4 v15, 0x2

    goto/16 :goto_1d

    :cond_40
    move-object/from16 v24, v3

    move-object/from16 v22, v5

    move/from16 v19, v9

    move-object v15, v10

    invoke-virtual {v15, v1}, LdO;->e(Landroid/view/MotionEvent;)V

    if-eqz v24, :cond_41

    move-object/from16 v2, v24

    iget v2, v2, LQu0;->a:I

    goto :goto_2c

    :cond_41
    const/high16 v2, 0x200000

    invoke-virtual {v1, v2}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v3

    if-eqz v3, :cond_8c

    invoke-virtual {v1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v2

    if-eqz v2, :cond_47

    const/4 v9, 0x0

    invoke-virtual {v2, v9}, Landroid/view/InputDevice;->getMotionRange(I)Landroid/view/InputDevice$MotionRange;

    move-result-object v3

    move/from16 v4, v19

    invoke-virtual {v2, v4}, Landroid/view/InputDevice;->getMotionRange(I)Landroid/view/InputDevice$MotionRange;

    move-result-object v2

    if-eqz v3, :cond_42

    if-nez v2, :cond_42

    :goto_28
    const/4 v2, 0x1

    goto :goto_2c

    :cond_42
    if-eqz v2, :cond_43

    if-nez v3, :cond_43

    :goto_29
    const/4 v2, 0x2

    goto :goto_2c

    :cond_43
    if-eqz v3, :cond_47

    if-eqz v2, :cond_47

    invoke-virtual {v3}, Landroid/view/InputDevice$MotionRange;->getRange()F

    move-result v3

    invoke-virtual {v2}, Landroid/view/InputDevice$MotionRange;->getRange()F

    move-result v2

    cmpl-float v4, v3, v2

    const/high16 v5, 0x40a00000    # 5.0f

    const/4 v6, 0x0

    if-lez v4, :cond_45

    cmpg-float v4, v2, v6

    if-nez v4, :cond_44

    goto :goto_2a

    :cond_44
    div-float v4, v3, v2

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_45

    :goto_2a
    goto :goto_28

    :cond_45
    cmpl-float v4, v2, v3

    if-lez v4, :cond_47

    cmpg-float v4, v3, v6

    if-nez v4, :cond_46

    goto :goto_2b

    :cond_46
    div-float/2addr v2, v3

    cmpl-float v2, v2, v5

    if-ltz v2, :cond_47

    :goto_2b
    goto :goto_29

    :cond_47
    const/4 v2, 0x0

    :goto_2c
    new-instance v3, LH9;

    if-eqz v13, :cond_48

    const/4 v4, 0x1

    if-eq v13, v4, :cond_48

    const/4 v4, 0x2

    if-eq v13, v4, :cond_48

    const/4 v4, 0x5

    if-eq v13, v4, :cond_48

    const/4 v4, 0x6

    :cond_48
    invoke-direct {v3, v14, v2, v1}, LH9;-><init>(Ljava/util/ArrayList;ILandroid/view/MotionEvent;)V

    :goto_2d
    iget-object v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->D0:LSp;

    if-eqz v3, :cond_6f

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    iget-object v4, v2, LVa0;->d:LQa0;

    iget-boolean v4, v4, LQa0;->e:Z

    if-eqz v4, :cond_4a

    const-string v2, "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated."

    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v4, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_49
    const/4 v2, 0x0

    goto/16 :goto_43

    :cond_4a
    invoke-virtual {v2}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eqz v2, :cond_57

    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_4b

    invoke-static/range {v22 .. v22}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4b
    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v4

    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    :goto_2e
    if-eqz v2, :cond_56

    iget-object v5, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v5, v5, LqN;->g:Ljava/lang/Object;

    check-cast v5, Lg11;

    invoke-virtual {v5}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v5

    const/high16 v23, 0x200000

    and-int v5, v5, v23

    if-eqz v5, :cond_54

    :goto_2f
    if-eqz v4, :cond_54

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int v5, v5, v23

    if-eqz v5, :cond_53

    move-object v5, v4

    const/4 v6, 0x0

    :goto_30
    if-eqz v5, :cond_53

    instance-of v7, v5, Lav0;

    if-eqz v7, :cond_4c

    goto/16 :goto_35

    :cond_4c
    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int v7, v7, v23

    if-eqz v7, :cond_52

    instance-of v7, v5, LLQ;

    if-eqz v7, :cond_52

    move-object v7, v5

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_31
    if-eqz v7, :cond_51

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int v10, v10, v23

    if-eqz v10, :cond_50

    add-int/lit8 v8, v8, 0x1

    const/4 v10, 0x1

    if-ne v8, v10, :cond_4d

    move-object v5, v7

    goto :goto_32

    :cond_4d
    if-nez v6, :cond_4e

    new-instance v6, LX31;

    move/from16 v10, v18

    new-array v11, v10, [Lg11;

    invoke-direct {v6, v11}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4e
    if-eqz v5, :cond_4f

    invoke-virtual {v6, v5}, LX31;->b(Ljava/lang/Object;)V

    const/4 v5, 0x0

    :cond_4f
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_50
    :goto_32
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    const/16 v18, 0x10

    const/high16 v23, 0x200000

    goto :goto_31

    :cond_51
    const/4 v10, 0x1

    if-ne v8, v10, :cond_52

    :goto_33
    const/16 v18, 0x10

    const/high16 v23, 0x200000

    goto :goto_30

    :cond_52
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v5

    goto :goto_33

    :cond_53
    invoke-virtual {v4}, Lg11;->getParent$ui()Lg11;

    move-result-object v4

    const/16 v18, 0x10

    const/high16 v23, 0x200000

    goto :goto_2f

    :cond_54
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_55

    iget-object v4, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v4, :cond_55

    iget-object v4, v4, LqN;->f:Ljava/lang/Object;

    check-cast v4, Lw52;

    goto :goto_34

    :cond_55
    const/4 v4, 0x0

    :goto_34
    const/16 v18, 0x10

    goto/16 :goto_2e

    :cond_56
    const/4 v5, 0x0

    :goto_35
    check-cast v5, Lav0;

    goto :goto_36

    :cond_57
    const/4 v5, 0x0

    :goto_36
    if-eqz v5, :cond_6a

    move-object v2, v5

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_58

    invoke-static/range {v22 .. v22}, Lsw0;->b(Ljava/lang/String;)V

    :cond_58
    invoke-virtual {v2}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    invoke-static {v5}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    const/4 v6, 0x0

    :goto_37
    if-eqz v4, :cond_64

    iget-object v7, v4, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v7, v7, LqN;->g:Ljava/lang/Object;

    check-cast v7, Lg11;

    invoke-virtual {v7}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v7

    const/high16 v23, 0x200000

    and-int v7, v7, v23

    if-eqz v7, :cond_62

    :goto_38
    if-eqz v2, :cond_62

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int v7, v7, v23

    if-eqz v7, :cond_61

    move-object v7, v2

    const/4 v8, 0x0

    :goto_39
    if-eqz v7, :cond_61

    instance-of v10, v7, Lav0;

    if-eqz v10, :cond_5a

    if-nez v6, :cond_59

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_59
    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3c

    :cond_5a
    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    const/high16 v23, 0x200000

    and-int v10, v10, v23

    if-eqz v10, :cond_60

    instance-of v10, v7, LLQ;

    if-eqz v10, :cond_60

    move-object v10, v7

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    move-object v11, v10

    const/4 v10, 0x0

    :goto_3a
    if-eqz v11, :cond_5f

    invoke-virtual {v11}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int v12, v12, v23

    if-eqz v12, :cond_5e

    add-int/lit8 v10, v10, 0x1

    const/4 v12, 0x1

    if-ne v10, v12, :cond_5b

    move-object v7, v11

    goto :goto_3b

    :cond_5b
    if-nez v8, :cond_5c

    new-instance v8, LX31;

    const/16 v12, 0x10

    new-array v13, v12, [Lg11;

    invoke-direct {v8, v13}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_5c
    if-eqz v7, :cond_5d

    invoke-virtual {v8, v7}, LX31;->b(Ljava/lang/Object;)V

    const/4 v7, 0x0

    :cond_5d
    invoke-virtual {v8, v11}, LX31;->b(Ljava/lang/Object;)V

    :cond_5e
    :goto_3b
    invoke-virtual {v11}, Lg11;->getChild$ui()Lg11;

    move-result-object v11

    const/high16 v23, 0x200000

    goto :goto_3a

    :cond_5f
    const/4 v12, 0x1

    if-ne v10, v12, :cond_60

    goto :goto_39

    :cond_60
    :goto_3c
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v7

    goto :goto_39

    :cond_61
    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    const/high16 v23, 0x200000

    goto :goto_38

    :cond_62
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v4

    if-eqz v4, :cond_63

    iget-object v2, v4, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_63

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto/16 :goto_37

    :cond_63
    const/4 v2, 0x0

    goto/16 :goto_37

    :cond_64
    if-eqz v6, :cond_66

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-ltz v2, :cond_66

    :goto_3d
    add-int/lit8 v4, v2, -0x1

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lav0;

    sget-object v7, LNp1;->a:LNp1;

    invoke-interface {v2, v3, v7}, Lav0;->k(LH9;LNp1;)V

    if-gez v4, :cond_65

    goto :goto_3e

    :cond_65
    move v2, v4

    goto :goto_3d

    :cond_66
    :goto_3e
    sget-object v2, LNp1;->a:LNp1;

    invoke-interface {v5, v3, v2}, Lav0;->k(LH9;LNp1;)V

    sget-object v2, LNp1;->b:LNp1;

    invoke-interface {v5, v3, v2}, Lav0;->k(LH9;LNp1;)V

    if-eqz v6, :cond_67

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v4, 0x0

    :goto_3f
    if-ge v4, v2, :cond_67

    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lav0;

    sget-object v8, LNp1;->b:LNp1;

    invoke-interface {v7, v3, v8}, Lav0;->k(LH9;LNp1;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_3f

    :cond_67
    if-eqz v6, :cond_69

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-ltz v2, :cond_69

    :goto_40
    add-int/lit8 v4, v2, -0x1

    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lav0;

    sget-object v7, LNp1;->c:LNp1;

    invoke-interface {v2, v3, v7}, Lav0;->k(LH9;LNp1;)V

    if-gez v4, :cond_68

    goto :goto_41

    :cond_68
    move v2, v4

    goto :goto_40

    :cond_69
    :goto_41
    sget-object v2, LNp1;->c:LNp1;

    invoke-interface {v5, v3, v2}, Lav0;->k(LH9;LNp1;)V

    :cond_6a
    iget-object v2, v3, LH9;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_42
    if-ge v5, v4, :cond_49

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRu0;

    iget-boolean v6, v6, LRu0;->i:Z

    if-eqz v6, :cond_6b

    const/4 v2, 0x1

    goto :goto_43

    :cond_6b
    add-int/lit8 v5, v5, 0x1

    goto :goto_42

    :goto_43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v3, LH9;->d:Ljava/lang/Object;

    check-cast v4, Landroid/view/MotionEvent;

    invoke-virtual {v4}, Landroid/view/MotionEvent;->getAction()I

    move-result v5

    if-eqz v5, :cond_6d

    const/4 v10, 0x1

    if-eq v5, v10, :cond_6c

    const/4 v3, 0x2

    if-eq v5, v3, :cond_6c

    goto :goto_44

    :cond_6c
    if-eqz v2, :cond_6e

    const/4 v9, 0x0

    iput v9, v1, LSp;->b:I

    iput-boolean v10, v1, LSp;->c:Z

    goto :goto_44

    :cond_6d
    const/4 v9, 0x0

    const/4 v10, 0x1

    iget v2, v3, LH9;->b:I

    iput v2, v1, LSp;->b:I

    iput-boolean v9, v1, LSp;->c:Z

    :cond_6e
    :goto_44
    iget-object v1, v1, LSp;->e:Ljava/lang/Object;

    check-cast v1, Landroid/view/GestureDetector;

    invoke-virtual {v1, v4}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    return v10

    :cond_6f
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    invoke-virtual {v2}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eqz v2, :cond_7c

    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v3

    if-nez v3, :cond_70

    invoke-static/range {v22 .. v22}, Lsw0;->b(Ljava/lang/String;)V

    :cond_70
    invoke-interface {v2}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    :goto_45
    if-eqz v2, :cond_7b

    iget-object v4, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->g:Ljava/lang/Object;

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    const/high16 v23, 0x200000

    and-int v4, v4, v23

    if-eqz v4, :cond_79

    :goto_46
    if-eqz v3, :cond_79

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int v4, v4, v23

    if-eqz v4, :cond_78

    move-object v4, v3

    const/4 v5, 0x0

    :goto_47
    if-eqz v4, :cond_78

    instance-of v6, v4, Lav0;

    if-eqz v6, :cond_71

    goto :goto_4b

    :cond_71
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int v6, v6, v23

    if-eqz v6, :cond_77

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_77

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_48
    if-eqz v6, :cond_76

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int v8, v8, v23

    if-eqz v8, :cond_75

    add-int/lit8 v7, v7, 0x1

    const/4 v10, 0x1

    if-ne v7, v10, :cond_72

    move-object v4, v6

    goto :goto_49

    :cond_72
    if-nez v5, :cond_73

    new-instance v5, LX31;

    const/16 v10, 0x10

    new-array v8, v10, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_73
    if-eqz v4, :cond_74

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    const/4 v4, 0x0

    :cond_74
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_75
    :goto_49
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    const/high16 v23, 0x200000

    goto :goto_48

    :cond_76
    const/4 v10, 0x1

    if-ne v7, v10, :cond_77

    :goto_4a
    const/high16 v23, 0x200000

    goto :goto_47

    :cond_77
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_4a

    :cond_78
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    const/high16 v23, 0x200000

    goto :goto_46

    :cond_79
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    if-eqz v2, :cond_7a

    iget-object v3, v2, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v3, :cond_7a

    iget-object v3, v3, LqN;->f:Ljava/lang/Object;

    check-cast v3, Lw52;

    goto/16 :goto_45

    :cond_7a
    const/4 v3, 0x0

    goto/16 :goto_45

    :cond_7b
    const/4 v4, 0x0

    :goto_4b
    check-cast v4, Lav0;

    goto :goto_4c

    :cond_7c
    const/4 v4, 0x0

    :goto_4c
    if-eqz v4, :cond_8b

    move-object v2, v4

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v3

    if-nez v3, :cond_7d

    invoke-static/range {v22 .. v22}, Lsw0;->b(Ljava/lang/String;)V

    :cond_7d
    invoke-virtual {v2}, Lg11;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    invoke-static {v4}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    const/4 v5, 0x0

    :goto_4d
    if-eqz v3, :cond_8a

    iget-object v6, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v6, v6, LqN;->g:Ljava/lang/Object;

    check-cast v6, Lg11;

    invoke-virtual {v6}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v6

    const/high16 v23, 0x200000

    and-int v6, v6, v23

    if-eqz v6, :cond_88

    :goto_4e
    if-eqz v2, :cond_88

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int v6, v6, v23

    if-eqz v6, :cond_87

    move-object v6, v2

    const/4 v7, 0x0

    :goto_4f
    if-eqz v6, :cond_87

    instance-of v8, v6, Lav0;

    if-eqz v8, :cond_7f

    if-nez v5, :cond_7e

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :cond_7e
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/16 v12, 0x10

    const/high16 v23, 0x200000

    goto :goto_53

    :cond_7f
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    const/high16 v23, 0x200000

    and-int v8, v8, v23

    if-eqz v8, :cond_85

    instance-of v8, v6, LLQ;

    if-eqz v8, :cond_85

    move-object v8, v6

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    const/4 v10, 0x0

    :goto_50
    if-eqz v8, :cond_84

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int v11, v11, v23

    if-eqz v11, :cond_80

    add-int/lit8 v10, v10, 0x1

    const/4 v12, 0x1

    if-ne v10, v12, :cond_81

    move-object v6, v8

    :cond_80
    const/16 v12, 0x10

    goto :goto_52

    :cond_81
    if-nez v7, :cond_82

    new-instance v7, LX31;

    const/16 v12, 0x10

    new-array v11, v12, [Lg11;

    invoke-direct {v7, v11}, LX31;-><init>([Ljava/lang/Object;)V

    goto :goto_51

    :cond_82
    const/16 v12, 0x10

    :goto_51
    if-eqz v6, :cond_83

    invoke-virtual {v7, v6}, LX31;->b(Ljava/lang/Object;)V

    const/4 v6, 0x0

    :cond_83
    invoke-virtual {v7, v8}, LX31;->b(Ljava/lang/Object;)V

    :goto_52
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_50

    :cond_84
    const/4 v8, 0x1

    const/16 v12, 0x10

    if-ne v10, v8, :cond_86

    goto :goto_4f

    :cond_85
    const/16 v12, 0x10

    :cond_86
    :goto_53
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_4f

    :cond_87
    const/16 v12, 0x10

    const/high16 v23, 0x200000

    invoke-virtual {v2}, Lg11;->getParent$ui()Lg11;

    move-result-object v2

    goto :goto_4e

    :cond_88
    const/16 v12, 0x10

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_89

    iget-object v2, v3, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v2, :cond_89

    iget-object v2, v2, LqN;->f:Ljava/lang/Object;

    check-cast v2, Lw52;

    goto/16 :goto_4d

    :cond_89
    const/4 v2, 0x0

    goto/16 :goto_4d

    :cond_8a
    invoke-interface {v4}, Lav0;->g0()V

    if-eqz v5, :cond_8b

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_54
    if-ge v3, v2, :cond_8b

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lav0;

    invoke-interface {v4}, Lav0;->g0()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_54

    :cond_8b
    const/4 v9, 0x0

    iput v9, v1, LSp;->b:I

    const/4 v10, 0x1

    iput-boolean v10, v1, LSp;->c:Z

    return v10

    :cond_8c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "MotionEvent must be a touch navigation source"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_8d
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result v1

    return v1

    :cond_8e
    :goto_55
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result v1

    return v1
.end method

.method public final dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-boolean v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    iget-object v3, v0, Landroidx/compose/ui/platform/AndroidComposeView;->B0:Lj8;

    if-eqz v2, :cond_0

    invoke-virtual {v0, v3}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-virtual {v3}, Lj8;->run()V

    :cond_0
    invoke-static {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->m(Landroid/view/MotionEvent;)Z

    move-result v2

    const/4 v4, 0x0

    if-nez v2, :cond_12

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    iget-object v5, v2, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v6, v2, LC8;->g:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v7

    const/16 v8, 0xa

    const/4 v9, 0x7

    const/4 v10, 0x1

    if-eqz v7, :cond_c

    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    move-result v6

    const/16 v7, 0x100

    const/16 v11, 0x80

    const/4 v12, 0x0

    const/16 v13, 0xc

    const/high16 v14, -0x80000000

    if-eq v6, v9, :cond_5

    const/16 v15, 0x9

    if-eq v6, v15, :cond_5

    if-eq v6, v8, :cond_2

    goto/16 :goto_3

    :cond_2
    iget v6, v2, LC8;->e:I

    if-eq v6, v14, :cond_4

    if-ne v6, v14, :cond_3

    goto/16 :goto_3

    :cond_3
    iput v14, v2, LC8;->e:I

    invoke-static {v2, v14, v11, v12, v13}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    invoke-static {v2, v6, v7, v12, v13}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    goto/16 :goto_3

    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    goto/16 :goto_3

    :cond_5
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    move-result v6

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v15

    invoke-virtual {v5, v10}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V

    new-instance v20, Lkk0;

    invoke-direct/range {v20 .. v20}, Lkk0;-><init>()V

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v16

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    move/from16 v17, v15

    int-to-long v14, v6

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v6

    int-to-long v8, v6

    const/16 v6, 0x20

    shl-long/2addr v14, v6

    const-wide v17, 0xffffffffL

    and-long v8, v8, v17

    or-long/2addr v8, v14

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v6

    sget-object v14, Lk91;->M:LBI1;

    invoke-virtual {v6, v8, v9}, Lk91;->R0(J)J

    move-result-wide v18

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v16

    sget-object v17, Lk91;->Q:Lf91;

    const/16 v21, 0x1

    const/16 v22, 0x1

    invoke-virtual/range {v16 .. v22}, Lk91;->Z0(Lg91;JLkk0;IZ)V

    move-object/from16 v6, v20

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v8

    :goto_0
    const/4 v9, -0x1

    if-ge v9, v8, :cond_6

    iget-object v9, v6, Lkk0;->a:LE31;

    invoke-virtual {v9, v8}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v9

    const-string v14, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"

    invoke-static {v9, v14}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Lg11;

    invoke-static {v9}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v9

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v14

    invoke-virtual {v14}, LDb;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object v14

    invoke-virtual {v14, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lyb;

    if-eqz v14, :cond_7

    :cond_6
    const/high16 v14, -0x80000000

    goto :goto_2

    :cond_7
    iget-object v14, v9, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v15, 0x8

    invoke-virtual {v14, v15}, LqN;->e(I)Z

    move-result v14

    if-nez v14, :cond_8

    goto :goto_1

    :cond_8
    iget v14, v9, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v2, v14}, LC8;->A(I)I

    move-result v14

    invoke-static {v9, v4}, Luh0;->d(Landroidx/compose/ui/node/LayoutNode;Z)LQP1;

    move-result-object v9

    invoke-static {v9}, LQF0;->L(LQP1;)Z

    move-result v15

    if-nez v15, :cond_9

    goto :goto_1

    :cond_9
    invoke-virtual {v9}, LQP1;->k()LKP1;

    move-result-object v9

    sget-object v15, LUP1;->A:LXP1;

    iget-object v9, v9, LKP1;->a:LO31;

    invoke-virtual {v9, v15}, LO31;->c(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    :goto_1
    add-int/lit8 v8, v8, -0x1

    goto :goto_0

    :cond_a
    :goto_2
    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    iget v5, v2, LC8;->e:I

    if-ne v5, v14, :cond_b

    goto :goto_3

    :cond_b
    iput v14, v2, LC8;->e:I

    invoke-static {v2, v14, v11, v12, v13}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    invoke-static {v2, v5, v7, v12, v13}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    :cond_c
    :goto_3
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v5, 0x7

    if-eq v2, v5, :cond_10

    const/16 v5, 0xa

    if-eq v2, v5, :cond_d

    goto :goto_4

    :cond_d
    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->n(Landroid/view/MotionEvent;)Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v2

    const/4 v5, 0x3

    if-ne v2, v5, :cond_e

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v2

    if-eqz v2, :cond_e

    goto :goto_5

    :cond_e
    iget-object v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    :cond_f
    invoke-static {v1}, Landroid/view/MotionEvent;->obtainNoHistory(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v1

    iput-object v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    iput-boolean v10, v0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    const-wide/16 v1, 0x8

    invoke-virtual {v0, v3, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return v4

    :cond_10
    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->o(Landroid/view/MotionEvent;)Z

    move-result v2

    if-nez v2, :cond_11

    goto :goto_5

    :cond_11
    :goto_4
    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->j(Landroid/view/MotionEvent;)I

    move-result v1

    and-int/2addr v1, v10

    if-eqz v1, :cond_12

    return v10

    :cond_12
    :goto_5
    return v4
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    move-result v0

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lkt2;->a:LOl1;

    new-instance v2, Lcq1;

    invoke-direct {v2, v0}, Lcq1;-><init>(I)V

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    sget-object v1, LQC;->H:LQC;

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, v1}, LVa0;->d(Landroid/view/KeyEvent;Lte0;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    new-instance v1, Lf3;

    const/4 v2, 0x1

    invoke-direct {v1, v2, p0, p1}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, v1}, LVa0;->d(Landroid/view/KeyEvent;Lte0;)Z

    move-result p1

    return p1
.end method

.method public final dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z
    .locals 11

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_b

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    iget-object v3, v0, LVa0;->d:LQa0;

    iget-boolean v3, v3, LQa0;->e:Z

    if-eqz v3, :cond_0

    const-string v0, "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated."

    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v3, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    iget-object v0, v0, LVa0;->c:Ljb0;

    invoke-static {v0}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "visitAncestors called on an unattached node"

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    invoke-interface {v0}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_b

    iget-object v4, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->g:Ljava/lang/Object;

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    const/high16 v5, 0x20000

    and-int/2addr v4, v5

    const/4 v6, 0x0

    if-eqz v4, :cond_9

    :goto_1
    if-eqz v3, :cond_9

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v5

    if-eqz v4, :cond_8

    move-object v4, v3

    move-object v7, v6

    :goto_2
    if-eqz v4, :cond_8

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v5

    if-eqz v8, :cond_7

    instance-of v8, v4, LLQ;

    if-eqz v8, :cond_7

    move-object v8, v4

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    move v9, v1

    :goto_3
    if-eqz v8, :cond_6

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v5

    if-eqz v10, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v2, :cond_2

    move-object v4, v8

    goto :goto_4

    :cond_2
    if-nez v7, :cond_3

    new-instance v7, LX31;

    const/16 v10, 0x10

    new-array v10, v10, [Lg11;

    invoke-direct {v7, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v4, :cond_4

    invoke-virtual {v7, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v6

    :cond_4
    invoke-virtual {v7, v8}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_4
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_3

    :cond_6
    if-ne v9, v2, :cond_7

    goto :goto_2

    :cond_7
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_8
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    goto :goto_1

    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v3, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v3, :cond_a

    iget-object v3, v3, LqN;->f:Ljava/lang/Object;

    check-cast v3, Lw52;

    goto :goto_0

    :cond_a
    move-object v3, v6

    goto :goto_0

    :cond_b
    :goto_5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_c

    return v2

    :cond_c
    return v1
.end method

.method public final dispatchProvideStructure(Landroid/view/ViewStructure;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_0

    sget-object v0, LD8;->a:LD8;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, LD8;->a(Landroid/view/ViewStructure;Landroid/view/View;)V

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchProvideStructure(Landroid/view/ViewStructure;)V

    return-void
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->B0:Lj8;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getSource()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    move-result v4

    if-ne v3, v4, :cond_1

    invoke-virtual {v2, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v2

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v3

    if-eq v2, v3, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->C0:Z

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {v0}, Lj8;->run()V

    :cond_2
    :goto_1
    invoke-static {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->m(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_3

    goto/16 :goto_7

    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_4

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->o(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_7

    :cond_4
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->j(Landroid/view/MotionEvent;)I

    move-result v0

    and-int/lit8 v2, v0, 0x2

    const/4 v3, 0x1

    if-eqz v2, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    invoke-interface {v2, v3}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v4, 0x5

    if-ne v2, v4, :cond_6

    goto :goto_2

    :cond_6
    move v2, v1

    goto :goto_3

    :cond_7
    :goto_2
    move v2, v3

    :goto_3
    const/16 v4, 0x2002

    invoke-virtual {p1, v4}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v4

    if-nez v4, :cond_9

    const v4, 0x100008

    invoke-virtual {p1, v4}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_4

    :cond_8
    move v4, v1

    goto :goto_5

    :cond_9
    :goto_4
    move v4, v3

    :goto_5
    if-eqz v2, :cond_d

    if-eqz v4, :cond_d

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v4, v2, Landroid/view/View;

    if-eqz v4, :cond_a

    check-cast v2, Landroid/view/View;

    goto :goto_6

    :cond_a
    const/4 v2, 0x0

    :goto_6
    if-eqz v2, :cond_b

    const v4, 0x7f0a0089

    invoke-virtual {v2, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_c

    :cond_b
    new-instance v2, Lsk;

    invoke-direct {v2, v3}, Lsk;-><init>(I)V

    :cond_c
    new-instance v4, Lsk;

    invoke-direct {v4, v3}, Lsk;-><init>(I)V

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    invoke-virtual {v2}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eqz v2, :cond_d

    invoke-static {v2}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v2

    invoke-static {v2}, Lth0;->v(LYI0;)LYI0;

    move-result-object v4

    invoke-interface {v4, v2, v3}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v6, p1

    const/16 p1, 0x20

    shl-long/2addr v4, p1

    const-wide v8, 0xffffffffL

    and-long/2addr v6, v8

    or-long/2addr v4, v6

    invoke-virtual {v2, v4, v5}, LiE1;->a(J)Z

    move-result p1

    if-nez p1, :cond_d

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    const/16 v2, 0x8

    invoke-virtual {p1, v2, v1, v3}, LVa0;->b(IZZ)Z

    :cond_d
    and-int/lit8 p1, v0, 0x1

    if-eqz p1, :cond_e

    return v3

    :cond_e
    :goto_7
    return v1
.end method

.method public final findViewByAccessibilityIdTraversal(I)Landroid/view/View;
    .locals 3

    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    const-class v0, Landroid/view/View;

    const-string v1, "findViewByAccessibilityIdTraversal"

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    filled-new-array {v2}, [Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Landroid/view/View;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/view/View;

    return-object p1

    :cond_0
    invoke-static {p1, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->h(ILandroid/view/View;)Landroid/view/View;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 7

    if-eqz p1, :cond_c

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-boolean v0, v0, LkX0;->c:Z

    if-eqz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/ViewGroup;

    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v1

    invoke-virtual {v1, v0, p1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {p0, v0}, LK8;->k(Landroid/view/View;Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    if-ne p1, p0, :cond_3

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    iget-object v2, v2, LVa0;->c:Ljb0;

    invoke-static {v2}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {v2}, Laz0;->m(Ljb0;)LiE1;

    move-result-object v1

    :cond_2
    if-nez v1, :cond_4

    invoke-static {p1, p0}, LPa0;->a(Landroid/view/View;Landroid/view/View;)LiE1;

    move-result-object v1

    goto :goto_1

    :cond_3
    invoke-static {p1, p0}, LPa0;->a(Landroid/view/View;Landroid/view/View;)LiE1;

    move-result-object v1

    :cond_4
    :goto_1
    invoke-static {p2}, LPa0;->d(I)LHa0;

    move-result-object v2

    if-eqz v2, :cond_5

    iget v2, v2, LHa0;->a:I

    goto :goto_2

    :cond_5
    const/4 v2, 0x6

    :goto_2
    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v4

    new-instance v5, Lr8;

    const/4 v6, 0x0

    invoke-direct {v5, v3, v6}, Lr8;-><init>(LYE1;I)V

    check-cast v4, LVa0;

    invoke-virtual {v4, v2, v1, v5}, LVa0;->e(ILiE1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object v4

    if-nez v4, :cond_6

    return-object p1

    :cond_6
    iget-object v3, v3, LYE1;->a:Ljava/lang/Object;

    if-nez v3, :cond_7

    if-nez v0, :cond_b

    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_7
    if-nez v0, :cond_8

    goto :goto_3

    :cond_8
    const/4 p1, 0x1

    if-ne v2, p1, :cond_9

    goto :goto_3

    :cond_9
    const/4 p1, 0x2

    if-ne v2, p1, :cond_a

    goto :goto_3

    :cond_a
    check-cast v3, Ljb0;

    invoke-static {v3}, Laz0;->m(Ljb0;)LiE1;

    move-result-object p1

    invoke-static {v0, p0}, LPa0;->a(Landroid/view/View;Landroid/view/View;)LiE1;

    move-result-object p2

    invoke-static {p1, p2, v1, v2}, LY51;->G(LiE1;LiE1;LiE1;I)Z

    move-result p1

    if-eqz p1, :cond_b

    :goto_3
    return-object p0

    :cond_b
    return-object v0

    :cond_c
    :goto_4
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic getAccessibilityManager()LO2;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAccessibilityManager()LU7;

    move-result-object v0

    return-object v0
.end method

.method public getAccessibilityManager()LU7;
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->A:LU7;

    return-object v0
.end method

.method public final getAndroidViewsHandler$ui()LDb;
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    if-nez v0, :cond_0

    new-instance v0, LDb;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, LDb;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    const/4 v1, -0x1

    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->addView(Landroid/view/View;I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public getAutofill()LYk;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    return-object v0
.end method

.method public getAutofillManager()Lbl;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    return-object v0
.end method

.method public getAutofillTree()Lcl;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->C:Lcl;

    return-object v0
.end method

.method public bridge synthetic getClipboard()Lay;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getClipboard()Lg8;

    move-result-object v0

    return-object v0
.end method

.method public getClipboard()Lg8;
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->O:Lg8;

    return-object v0
.end method

.method public getClipboardManager()Lh8;
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->N:Lh8;

    return-object v0
.end method

.method public bridge synthetic getClipboardManager()Ljy;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getClipboardManager()Lh8;

    move-result-object v0

    return-object v0
.end method

.method public final getConfiguration()Landroid/content/res/Configuration;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->J:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/res/Configuration;

    return-object v0
.end method

.method public final getContentCaptureManager$ui()LS8;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    return-object v0
.end method

.method public getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->n:LHG;

    return-object v0
.end method

.method public getDensity()LcR;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->j:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcR;

    return-object v0
.end method

.method public bridge synthetic getDragAndDropManager()LLV;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getDragAndDropManager()Lm9;

    move-result-object v0

    return-object v0
.end method

.method public getDragAndDropManager()Lm9;
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->o:Lm9;

    return-object v0
.end method

.method public getEmbeddedViewFocusRect()LiE1;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    iget-object v0, v0, LVa0;->c:Ljb0;

    invoke-static {v0}, Laz0;->k(Ljb0;)Ljb0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Laz0;->m(Ljb0;)LiE1;

    move-result-object v0

    return-object v0

    :cond_0
    return-object v1

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0, p0}, LPa0;->a(Landroid/view/View;Landroid/view/View;)LiE1;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v1
.end method

.method public getFocusOwner()LTa0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->m:LVa0;

    return-object v0
.end method

.method public final getFocusedRect(Landroid/graphics/Rect;)V
    .locals 4

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getEmbeddedViewFocusRect()LiE1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v1, v0, LiE1;->a:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iput v1, p1, Landroid/graphics/Rect;->left:I

    iget v1, v0, LiE1;->b:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iput v1, p1, Landroid/graphics/Rect;->top:I

    iget v1, v0, LiE1;->c:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iput v1, p1, Landroid/graphics/Rect;->right:I

    iget v0, v0, LiE1;->d:F

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    iput v0, p1, Landroid/graphics/Rect;->bottom:I

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    sget-object v1, Li3;->k:Li3;

    check-cast v0, LVa0;

    const/4 v2, 0x6

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3, v1}, LVa0;->e(ILiE1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const/high16 v0, -0x80000000

    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/graphics/Rect;->set(IIII)V

    return-void

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->getFocusedRect(Landroid/graphics/Rect;)V

    return-void
.end method

.method public getFontFamilyResolver()LHb0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->o0:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHb0;

    return-object v0
.end method

.method public getFontLoader()LAb0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->n0:LX81;

    return-object v0
.end method

.method public final getFrameEndScheduler$ui()LbO0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->e:LbO0;

    return-object v0
.end method

.method public getGraphicsContext()Lqi0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->B:LF9;

    return-object v0
.end method

.method public getHapticFeedBack()Luj0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->q0:LpO;

    return-object v0
.end method

.method public getHasPendingMeasureOrLayout()Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v0, v0, LkX0;->b:LHS;

    invoke-virtual {v0}, LHS;->J()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->h:LRh;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public getImportantForAutofill()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getInputModeManager()LKw0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->r0:LLw0;

    return-object v0
.end method

.method public final getInsetsListener()LWw0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->s:LWw0;

    return-object v0
.end method

.method public final getLastMatrixRecalculationAnimationTime$ui()J
    .locals 2

    iget-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    return-wide v0
.end method

.method public getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p0:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LbJ0;

    return-object v0
.end method

.method public getLayoutNodes()Lp31;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp31;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->u:Lp31;

    return-object v0
.end method

.method public bridge synthetic getLayoutNodes()Lwx0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v0

    return-object v0
.end method

.method public getMeasureIteration()J
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-boolean v1, v0, LkX0;->c:Z

    if-nez v1, :cond_0

    const-string v1, "measureIteration should be only used during the measure/layout pass"

    invoke-static {v1}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    iget-wide v0, v0, LkX0;->g:J

    return-wide v0
.end method

.method public getModifierLocalManager()Lj11;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->s0:Lj11;

    return-object v0
.end method

.method public bridge synthetic getOutOfFrameExecutor()LOg1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getOutOfFrameExecutor()Landroidx/compose/ui/platform/AndroidComposeView;

    move-result-object v0

    return-object v0
.end method

.method public getOutOfFrameExecutor()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public getPlacementScope()Ldo1;
    .locals 2

    sget v0, Lfo1;->b:I

    new-instance v0, LZT0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZT0;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public getPointerIconService()LTp1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->J0:Ls8;

    return-object v0
.end method

.method public final getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui()LQu0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->c:LQu0;

    return-object v0
.end method

.method public getRectManager()LkE1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->v:LkE1;

    return-object v0
.end method

.method public getRetainedValuesStore()LsI1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->g:LsI1;

    return-object v0
.end method

.method public getRoot()Landroidx/compose/ui/node/LayoutNode;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->t:Landroidx/compose/ui/node/LayoutNode;

    return-object v0
.end method

.method public getRootForTest()LAJ1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->w:Landroidx/compose/ui/platform/AndroidComposeView;

    return-object v0
.end method

.method public final getScrollCaptureInProgress$ui()Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->H0:Lty2;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public getSemanticsOwner()LTP1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x:LTP1;

    return-object v0
.end method

.method public getSharedDrawScope()LwJ0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d:LwJ0;

    return-object v0
.end method

.method public getShowLayoutBounds()Z
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    sget-object v0, Lue;->a:Lue;

    invoke-virtual {v0, p0}, Lue;->a(Landroid/view/View;)Z

    move-result v0

    return v0

    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->Q:Z

    return v0
.end method

.method public getSnapshotObserver()LMj1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->P:LMj1;

    return-object v0
.end method

.method public getSoftwareKeyboardController()LuX1;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->m0:LPQ;

    return-object v0
.end method

.method public getTextInputService()LO82;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->k0:LO82;

    return-object v0
.end method

.method public getTextToolbar()LG92;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->t0:Lfb;

    return-object v0
.end method

.method public final getUncaughtExceptionHandler$ui()LzJ1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 0

    return-object p0
.end method

.method public getViewConfiguration()LBn2;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->r:Lqb;

    return-object v0
.end method

.method public final getViewTreeOwners()Lm8;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->h0:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm8;

    return-object v0
.end method

.method public getWindowInfo()Ljt2;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    return-object v0
.end method

.method public final get_autofillManager$ui()La8;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    return-object v0
.end method

.method public final i(Landroidx/compose/ui/node/LayoutNode;Z)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    invoke-virtual {v0, p1, p2}, LkX0;->f(Landroidx/compose/ui/node/LayoutNode;Z)V

    return-void
.end method

.method public final j(Landroid/view/MotionEvent;)I
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v1, Landroidx/compose/ui/platform/AndroidComposeView;->A0:LW3;

    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    const/4 v7, 0x0

    :try_start_0
    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->B(Landroid/view/MotionEvent;)V

    const/4 v8, 0x1

    iput-boolean v8, v1, Landroidx/compose/ui/platform/AndroidComposeView;->e0:Z

    invoke-virtual {v1, v7}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V

    const-string v2, "AndroidOwner:onTouch"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v9

    iget-object v2, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    const/4 v10, 0x3

    if-eqz v2, :cond_0

    invoke-virtual {v2, v7}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v3, v10, :cond_0

    move v11, v8

    goto :goto_0

    :cond_0
    move v11, v7

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :goto_0
    const/16 v12, 0xa

    iget-object v13, v1, Landroidx/compose/ui/platform/AndroidComposeView;->I:Lsc;

    if-eqz v2, :cond_5

    :try_start_2
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getSource()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getSource()I

    move-result v4

    if-ne v3, v4, :cond_2

    invoke-virtual {v2, v7}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v3

    invoke-virtual {v0, v7}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v4

    if-eq v3, v4, :cond_1

    goto :goto_1

    :cond_1
    move v3, v7

    goto :goto_2

    :cond_2
    :goto_1
    move v3, v8

    :goto_2
    if-eqz v3, :cond_5

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v3

    if-eqz v3, :cond_4

    :cond_3
    move-object v14, v2

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    if-eqz v3, :cond_3

    const/4 v4, 0x2

    if-eq v3, v4, :cond_3

    const/4 v4, 0x6

    if-eq v3, v4, :cond_3

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    if-eq v3, v12, :cond_5

    if-eqz v11, :cond_5

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v4

    const/4 v6, 0x1

    const/16 v3, 0xa

    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/platform/AndroidComposeView;->G(Landroid/view/MotionEvent;IJZ)V

    move-object v14, v2

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object/from16 v1, p0

    goto/16 :goto_d

    :cond_5
    move-object v14, v2

    goto :goto_4

    :goto_3
    iget-boolean v1, v13, Lsc;->a:Z

    if-nez v1, :cond_6

    iget-object v1, v13, Lsc;->d:Ljava/lang/Object;

    check-cast v1, Lsr2;

    iget-object v1, v1, Lsr2;->b:Ljava/lang/Object;

    check-cast v1, LST0;

    invoke-virtual {v1}, LST0;->a()V

    iget-object v1, v13, Lsc;->c:Ljava/lang/Object;

    check-cast v1, Lhk0;

    invoke-virtual {v1}, Lhk0;->c()V

    :cond_6
    :goto_4
    invoke-virtual {v0, v7}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v1

    if-ne v1, v10, :cond_7

    move v1, v8

    goto :goto_5

    :cond_7
    move v1, v7

    :goto_5
    const/16 v15, 0x9

    if-nez v11, :cond_8

    if-eqz v1, :cond_8

    if-eq v9, v10, :cond_8

    if-eq v9, v15, :cond_8

    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->n(Landroid/view/MotionEvent;)Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 v6, 0x1

    const/16 v3, 0x9

    move-object/from16 v1, p0

    move-object v2, v0

    :try_start_3
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/platform/AndroidComposeView;->G(Landroid/view/MotionEvent;IJZ)V

    goto :goto_6

    :cond_8
    move-object/from16 v1, p0

    :goto_6
    if-eqz v14, :cond_9

    invoke-virtual {v14}, Landroid/view/MotionEvent;->recycle()V

    :cond_9
    iget-object v0, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-ne v0, v12, :cond_14

    iget-object v0, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v0, :cond_a

    invoke-virtual {v0, v7}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    goto :goto_7

    :cond_a
    const/4 v0, -0x1

    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v3, v1, Landroidx/compose/ui/platform/AndroidComposeView;->H:LdO;

    if-ne v2, v15, :cond_b

    :try_start_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v2

    if-nez v2, :cond_b

    if-ltz v0, :cond_14

    iget-object v2, v3, LdO;->e:Ljava/lang/Cloneable;

    check-cast v2, Landroid/util/SparseBooleanArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseBooleanArray;->delete(I)V

    iget-object v2, v3, LdO;->d:Ljava/lang/Cloneable;

    check-cast v2, Landroid/util/SparseLongArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseLongArray;->delete(I)V

    goto/16 :goto_c

    :cond_b
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    if-nez v2, :cond_14

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v2

    if-nez v2, :cond_14

    iget-object v2, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    const/high16 v4, 0x7fc00000    # Float.NaN

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    goto :goto_8

    :cond_c
    move v2, v4

    :goto_8
    iget-object v5, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v5, :cond_d

    invoke-virtual {v5}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    :cond_d
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    cmpg-float v2, v2, v5

    if-nez v2, :cond_e

    cmpg-float v2, v4, v6

    if-nez v2, :cond_e

    move v2, v7

    goto :goto_9

    :cond_e
    move v2, v8

    :goto_9
    iget-object v4, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v4, :cond_f

    invoke-virtual {v4}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v4

    goto :goto_a

    :cond_f
    const-wide/16 v4, -0x1

    :goto_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v9

    cmp-long v4, v4, v9

    if-eqz v4, :cond_10

    move v4, v8

    goto :goto_b

    :cond_10
    move v4, v7

    :goto_b
    if-nez v2, :cond_11

    if-eqz v4, :cond_14

    :cond_11
    if-ltz v0, :cond_12

    iget-object v2, v3, LdO;->e:Ljava/lang/Cloneable;

    check-cast v2, Landroid/util/SparseBooleanArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseBooleanArray;->delete(I)V

    iget-object v2, v3, LdO;->d:Ljava/lang/Cloneable;

    check-cast v2, Landroid/util/SparseLongArray;

    invoke-virtual {v2, v0}, Landroid/util/SparseLongArray;->delete(I)V

    :cond_12
    iget-object v0, v13, Lsc;->c:Ljava/lang/Object;

    check-cast v0, Lhk0;

    iget-boolean v2, v0, Lhk0;->d:Z

    if-eqz v2, :cond_13

    iput-boolean v8, v0, Lhk0;->d:Z

    goto :goto_c

    :cond_13
    iget-object v0, v0, Lhk0;->g:Lq91;

    iget-object v0, v0, Lq91;->a:LX31;

    invoke-virtual {v0}, LX31;->h()V

    :cond_14
    :goto_c
    invoke-static/range {p1 .. p1}, Landroid/view/MotionEvent;->obtainNoHistory(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v0

    iput-object v0, v1, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    invoke-virtual/range {p0 .. p1}, Landroidx/compose/ui/platform/AndroidComposeView;->F(Landroid/view/MotionEvent;)I

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    iput-boolean v7, v1, Landroidx/compose/ui/platform/AndroidComposeView;->e0:Z

    return v0

    :catchall_2
    move-exception v0

    goto :goto_e

    :goto_d
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_e
    iput-boolean v7, v1, Landroidx/compose/ui/platform/AndroidComposeView;->e0:Z

    throw v0
.end method

.method public final l(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LkX0;->p(Landroidx/compose/ui/node/LayoutNode;Z)Z

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p1

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    :goto_0
    if-ge v1, p1, :cond_0

    aget-object v2, v0, v1

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p0, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->l(Landroidx/compose/ui/node/LayoutNode;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final n(Landroid/view/MotionEvent;)Z
    .locals 3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    const/4 v1, 0x0

    cmpg-float v2, v1, v0

    if-gtz v2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    cmpg-float v0, v0, v2

    if-gtz v0, :cond_0

    cmpg-float v0, v1, p1

    if-gtz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    cmpg-float p1, p1, v0

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final o(Landroid/view/MotionEvent;)Z
    .locals 4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v3

    if-ne v2, v3, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v2

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawX()F

    move-result v3

    cmpg-float v2, v2, v3

    if-nez v2, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    invoke-virtual {v0}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    cmpg-float p1, p1, v0

    if-nez p1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    return v1
.end method

.method public final onAttachedToWindow()V
    .locals 12

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-ge v0, v1, :cond_0

    invoke-static {}, Laz0;->p()Z

    move-result v1

    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->setShowLayoutBounds(Z)V

    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->s:LWw0;

    invoke-virtual {v1, p0}, LWw0;->onViewAttachedToWindow(Landroid/view/View;)V

    const/16 v1, 0x1c

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-le v0, v1, :cond_6

    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->O0:LG6;

    if-nez v0, :cond_5

    new-instance v0, LG6;

    invoke-direct {v0, v2}, LG6;-><init>(I)V

    sput-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->O0:LG6;

    invoke-static {}, Landroid/os/StrictMode;->getVmPolicy()Landroid/os/StrictMode$VmPolicy;

    move-result-object v1

    :try_start_0
    sget-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    if-nez v4, :cond_1

    const-string v4, "android.os.SystemProperties"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    sput-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    :cond_1
    sget-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->M0:Ljava/lang/reflect/Method;

    if-nez v4, :cond_3

    sget-object v4, Landroid/os/StrictMode$VmPolicy;->LAX:Landroid/os/StrictMode$VmPolicy;

    invoke-static {v4}, Landroid/os/StrictMode;->setVmPolicy(Landroid/os/StrictMode$VmPolicy;)V

    sget-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    if-eqz v4, :cond_2

    const-string v5, "addChangeCallback"

    const-class v6, Ljava/lang/Runnable;

    filled-new-array {v6}, [Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    goto :goto_0

    :cond_2
    move-object v4, v3

    :goto_0
    sput-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->M0:Ljava/lang/reflect/Method;

    :cond_3
    sget-object v4, Landroidx/compose/ui/platform/AndroidComposeView;->M0:Ljava/lang/reflect/Method;

    if-eqz v4, :cond_4

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v4, v3, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_4
    invoke-static {v1}, Landroid/os/StrictMode;->setVmPolicy(Landroid/os/StrictMode$VmPolicy;)V

    :cond_5
    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->N0:LE31;

    monitor-enter v0

    :try_start_1
    invoke-virtual {v0, p0}, LE31;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    goto :goto_1

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_6
    :goto_1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    move-result v1

    iget-object v0, v0, LQM0;->a:LOl1;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->l(Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-static {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->k(Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSnapshotObserver()LMj1;

    move-result-object v0

    iget-object v0, v0, LMj1;->a:LnX1;

    invoke-virtual {v0}, LnX1;->d()V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    if-eqz v0, :cond_7

    sget-object v1, LZk;->a:LZk;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LTs;->d:Ljava/lang/Object;

    check-cast v0, Landroid/view/autofill/AutofillManager;

    invoke-virtual {v0, v1}, Landroid/view/autofill/AutofillManager;->registerCallback(Landroid/view/autofill/AutofillManager$AutofillCallback;)V

    :cond_7
    invoke-static {p0}, LYo2;->b(Landroid/view/View;)LXN0;

    move-result-object v0

    invoke-static {p0}, LZo2;->b(Landroid/view/View;)LHL1;

    move-result-object v1

    invoke-static {p0}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object v4

    iget-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->e:LbO0;

    const/4 v6, 0x1

    if-eqz v0, :cond_e

    if-eqz v4, :cond_e

    if-nez v5, :cond_8

    goto/16 :goto_4

    :cond_8
    invoke-interface {v4}, Luo2;->getViewModelStore()Lto2;

    move-result-object v5

    new-instance v7, Lso2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    sget-object v8, LrH;->b:LrH;

    const-string v9, "store"

    invoke-static {v5, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "extras"

    invoke-static {v8, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, LRQ1;

    invoke-direct {v9, v5, v7, v8}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    const-class v5, LdO0;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-interface {v5}, LXD0;->h()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_d

    const-string v8, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7, v5}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v5

    check-cast v5, LdO0;

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v7

    const-string v8, "null cannot be cast to non-null type android.view.View"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroid/view/View;

    invoke-virtual {v7}, Landroid/view/View;->getId()I

    move-result v7

    iget-object v5, v5, LdO0;->a:Lp31;

    invoke-virtual {v5, v7}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_9

    new-instance v8, LE31;

    invoke-direct {v8, v6}, LE31;-><init>(I)V

    invoke-virtual {v5, v7, v8}, Lp31;->i(ILjava/lang/Object;)V

    :cond_9
    check-cast v8, LE31;

    iget-object v5, v8, LE31;->a:[Ljava/lang/Object;

    iget v7, v8, LE31;->b:I

    const/4 v9, 0x0

    :goto_2
    if-ge v9, v7, :cond_b

    aget-object v10, v5, v9

    move-object v11, v10

    check-cast v11, LcO0;

    iget-boolean v11, v11, LcO0;->c:Z

    if-nez v11, :cond_a

    goto :goto_3

    :cond_a
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_b
    move-object v10, v3

    :goto_3
    check-cast v10, LcO0;

    if-nez v10, :cond_c

    new-instance v10, LcO0;

    invoke-direct {v10}, LcO0;-><init>()V

    invoke-virtual {v8, v10}, LE31;->a(Ljava/lang/Object;)V

    :cond_c
    iput-boolean v6, v10, LcO0;->c:Z

    iput-object v10, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f:LcO0;

    iget-object v5, v10, LcO0;->b:Lty2;

    goto :goto_5

    :cond_d
    const-string v0, "Local and anonymous classes can not be ViewModels"

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_e
    :goto_4
    move-object v5, v3

    :goto_5
    if-nez v5, :cond_f

    sget-object v5, LTA1;->d:LTA1;

    :cond_f
    iput-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->g:LsI1;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v5

    if-eqz v5, :cond_10

    if-eqz v0, :cond_13

    if-eqz v1, :cond_13

    iget-object v7, v5, Lm8;->a:LXN0;

    if-ne v0, v7, :cond_10

    iget-object v7, v5, Lm8;->b:LHL1;

    if-ne v1, v7, :cond_10

    iget-object v7, v5, Lm8;->c:Luo2;

    if-eq v4, v7, :cond_13

    :cond_10
    if-eqz v0, :cond_1a

    if-eqz v1, :cond_19

    if-eqz v5, :cond_11

    iget-object v5, v5, Lm8;->a:LXN0;

    invoke-interface {v5}, LXN0;->getLifecycle()LHN0;

    move-result-object v5

    if-eqz v5, :cond_11

    invoke-virtual {v5, p0}, LHN0;->b(LWN0;)V

    :cond_11
    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v5

    invoke-virtual {v5, p0}, LHN0;->a(LWN0;)V

    new-instance v5, Lm8;

    invoke-direct {v5, v0, v1, v4}, Lm8;-><init>(LXN0;LHL1;Luo2;)V

    invoke-direct {p0, v5}, Landroidx/compose/ui/platform/AndroidComposeView;->set_viewTreeOwners(Lm8;)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->i0:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_12

    invoke-interface {v0, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_12
    iput-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView;->i0:Lkotlin/jvm/functions/Function1;

    :cond_13
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->r0:LLw0;

    invoke-virtual {p0}, Landroid/view/View;->isInTouchMode()Z

    move-result v1

    if-eqz v1, :cond_14

    move v2, v6

    :cond_14
    iget-object v0, v0, LLw0;->a:LOl1;

    new-instance v1, LJw0;

    invoke-direct {v1, v2}, LJw0;-><init>(I)V

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-object v0, v0, Lm8;->a:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v3

    :cond_15
    if-eqz v3, :cond_18

    invoke-virtual {v3, p0}, LHN0;->a(LWN0;)V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    invoke-virtual {v3, v0}, LHN0;->a(LWN0;)V

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_16

    sget-object v0, LH8;->a:LH8;

    invoke-virtual {v0, p0}, LH8;->b(Landroid/view/View;)V

    :cond_16
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_17

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v1

    check-cast v1, LVa0;

    iget-object v1, v1, LVa0;->g:LE31;

    invoke-virtual {v1, v0}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v1

    iget-object v1, v1, LTP1;->d:LE31;

    invoke-virtual {v1, v0}, LE31;->a(Ljava/lang/Object;)V

    :cond_17
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    iget-object v0, v0, LVa0;->g:LE31;

    invoke-virtual {v0, p0}, LE31;->a(Ljava/lang/Object;)V

    return-void

    :cond_18
    const-string v0, "No lifecycle owner exists"

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :cond_19
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Composed into the View which doesn\'t propagateViewTreeSavedStateRegistryOwner!"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Composed into the View which doesn\'t propagate ViewTreeLifecycleOwner!"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onCheckIsTextEditor()Z
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l0:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAR1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, LAR1;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    check-cast v0, Loa;

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->j0:LQ82;

    iget-boolean v0, v0, LQ82;->d:Z

    return v0

    :cond_1
    iget-object v0, v0, Loa;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAR1;

    if-eqz v0, :cond_2

    iget-object v1, v0, LAR1;->b:Ljava/lang/Object;

    :cond_2
    check-cast v1, LIw0;

    if-eqz v1, :cond_3

    iget-boolean v0, v1, LIw0;->e:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-ne v0, v1, :cond_3

    return v1

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->I(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public final onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 14

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l0:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAR1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, LAR1;->b:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    check-cast v0, Loa;

    if-nez v0, :cond_1a

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->j0:LQ82;

    iget-boolean v2, v0, LQ82;->d:Z

    if-nez v2, :cond_1

    goto/16 :goto_8

    :cond_1
    iget-object v1, v0, LQ82;->h:LZr0;

    iget-object v2, v0, LQ82;->g:LB82;

    iget v3, v1, LZr0;->e:I

    iget-boolean v4, v1, LZr0;->a:Z

    const/4 v5, 0x1

    const/4 v6, 0x4

    const/4 v7, 0x7

    const/4 v8, 0x5

    const/4 v9, 0x6

    const/4 v10, 0x3

    const/4 v11, 0x2

    if-ne v3, v5, :cond_3

    if-eqz v4, :cond_2

    :goto_1
    move v12, v9

    goto :goto_2

    :cond_2
    const/4 v12, 0x0

    goto :goto_2

    :cond_3
    if-nez v3, :cond_4

    move v12, v5

    goto :goto_2

    :cond_4
    if-ne v3, v11, :cond_5

    move v12, v11

    goto :goto_2

    :cond_5
    if-ne v3, v9, :cond_6

    move v12, v8

    goto :goto_2

    :cond_6
    if-ne v3, v8, :cond_7

    move v12, v7

    goto :goto_2

    :cond_7
    if-ne v3, v10, :cond_8

    move v12, v10

    goto :goto_2

    :cond_8
    if-ne v3, v6, :cond_9

    move v12, v6

    goto :goto_2

    :cond_9
    if-ne v3, v7, :cond_19

    goto :goto_1

    :goto_2
    iput v12, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    iget v13, v1, LZr0;->d:I

    if-ne v13, v5, :cond_a

    iput v5, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_a
    if-ne v13, v11, :cond_b

    iput v5, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    const/high16 v6, -0x80000000

    or-int/2addr v6, v12

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    goto :goto_3

    :cond_b
    if-ne v13, v10, :cond_c

    iput v11, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_c
    if-ne v13, v6, :cond_d

    iput v10, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_d
    if-ne v13, v8, :cond_e

    const/16 v6, 0x11

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_e
    if-ne v13, v9, :cond_f

    const/16 v6, 0x21

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_f
    if-ne v13, v7, :cond_10

    const/16 v6, 0x81

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_10
    const/16 v6, 0x8

    if-ne v13, v6, :cond_11

    const/16 v6, 0x12

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_3

    :cond_11
    const/16 v6, 0x9

    if-ne v13, v6, :cond_18

    const/16 v6, 0x2002

    iput v6, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    :goto_3
    if-nez v4, :cond_12

    iget v4, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit8 v6, v4, 0x1

    if-ne v6, v5, :cond_12

    const/high16 v6, 0x20000

    or-int/2addr v4, v6

    iput v4, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    if-ne v3, v5, :cond_12

    iget v3, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const/high16 v4, 0x40000000    # 2.0f

    or-int/2addr v3, v4

    iput v3, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    :cond_12
    iget v3, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit8 v4, v3, 0x1

    if-ne v4, v5, :cond_16

    iget v4, v1, LZr0;->b:I

    if-ne v4, v5, :cond_13

    or-int/lit16 v3, v3, 0x1000

    iput v3, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_4

    :cond_13
    if-ne v4, v11, :cond_14

    or-int/lit16 v3, v3, 0x2000

    iput v3, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    goto :goto_4

    :cond_14
    if-ne v4, v10, :cond_15

    or-int/lit16 v3, v3, 0x4000

    iput v3, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    :cond_15
    :goto_4
    iget-boolean v1, v1, LZr0;->c:Z

    if-eqz v1, :cond_16

    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    const v3, 0x8000

    or-int/2addr v1, v3

    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    :cond_16
    iget-wide v3, v2, LB82;->b:J

    sget v1, Lv92;->c:I

    const/16 v1, 0x20

    shr-long v5, v3, v1

    long-to-int v1, v5

    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->initialSelStart:I

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int v1, v3

    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->initialSelEnd:I

    iget-object v1, v2, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    invoke-static {p1, v1}, LCg2;->i0(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const/high16 v2, 0x2000000

    or-int/2addr v1, v2

    iput v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    invoke-static {}, LOZ;->d()Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_5

    :cond_17
    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v1

    invoke-virtual {v1, p1}, LOZ;->i(Landroid/view/inputmethod/EditorInfo;)V

    :goto_5
    iget-object p1, v0, LQ82;->g:LB82;

    iget-object v1, v0, LQ82;->h:LZr0;

    iget-boolean v1, v1, LZr0;->c:Z

    new-instance v2, LQ22;

    invoke-direct {v2, v0}, LQ22;-><init>(Ljava/lang/Object;)V

    new-instance v3, LZD1;

    invoke-direct {v3, p1, v2, v1}, LZD1;-><init>(LB82;LQ22;Z)V

    iget-object p1, v0, LQ82;->i:Ljava/util/ArrayList;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v3

    :cond_18
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Invalid Keyboard Type"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "invalid ImeAction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1a
    iget-object v0, v0, Loa;->d:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAR1;

    if-eqz v0, :cond_1b

    iget-object v0, v0, LAR1;->b:Ljava/lang/Object;

    goto :goto_6

    :cond_1b
    move-object v0, v1

    :goto_6
    check-cast v0, LIw0;

    if-eqz v0, :cond_1e

    iget-object v2, v0, LIw0;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-boolean v3, v0, LIw0;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_1c

    monitor-exit v2

    return-object v1

    :cond_1c
    :try_start_1
    iget-object v1, v0, LIw0;->a:LfN0;

    invoke-virtual {v1, p1}, LfN0;->a(Landroid/view/inputmethod/EditorInfo;)LaE1;

    move-result-object p1

    new-instance v1, Lt7;

    const/16 v3, 0x1a

    invoke-direct {v1, v0, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x22

    if-lt v3, v4, :cond_1d

    new-instance v3, LAc1;

    invoke-direct {v3, p1, v1}, Lzc1;-><init>(LaE1;Lt7;)V

    goto :goto_7

    :cond_1d
    new-instance v3, Lzc1;

    invoke-direct {v3, p1, v1}, Lzc1;-><init>(LaE1;Lt7;)V

    :goto_7
    iget-object p1, v0, LIw0;->d:LX31;

    new-instance v0, Ljr2;

    invoke-direct {v0, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LX31;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    return-object v3

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_1e
    :goto_8
    return-object v1
.end method

.method public final onCreateVirtualViewTranslationRequests([J[ILjava/util/function/Consumer;)V
    .locals 7

    iget-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    aget-wide v2, p1, v1

    invoke-virtual {p2}, LS8;->d()Lwx0;

    move-result-object v4

    long-to-int v2, v2

    invoke-virtual {v4, v2}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSP1;

    if-eqz v2, :cond_2

    iget-object v2, v2, LSP1;->a:LQP1;

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, Li8;->r()V

    iget-object v3, p2, LS8;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    move-result-object v3

    iget v4, v2, LQP1;->g:I

    int-to-long v4, v4

    invoke-static {v3, v4, v5}, Li8;->l(Landroid/view/autofill/AutofillId;J)Landroid/view/translation/ViewTranslationRequest$Builder;

    move-result-object v3

    iget-object v2, v2, LQP1;->d:LKP1;

    sget-object v4, LUP1;->B:LXP1;

    iget-object v2, v2, LKP1;->a:LO31;

    invoke-virtual {v2, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v4, 0x0

    if-nez v2, :cond_1

    move-object v2, v4

    :cond_1
    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_2

    const-string v5, "\n"

    const/16 v6, 0x3e

    invoke-static {v2, v5, v4, v6}, LtP0;->a(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v4, Lwd;

    invoke-direct {v4, v2}, Lwd;-><init>(Ljava/lang/String;)V

    invoke-static {v4}, Li8;->j(Lwd;)Landroid/view/translation/TranslationRequestValue;

    move-result-object v2

    invoke-static {v3, v2}, Li8;->z(Landroid/view/translation/ViewTranslationRequest$Builder;Landroid/view/translation/TranslationRequestValue;)V

    invoke-static {v3}, Li8;->m(Landroid/view/translation/ViewTranslationRequest$Builder;)Landroid/view/translation/ViewTranslationRequest;

    move-result-object v2

    invoke-interface {p3, v2}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->s:LWw0;

    invoke-virtual {v0, p0}, LWw0;->onViewDetachedFromWindow(Landroid/view/View;)V

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->l:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->k:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    const-string v0, "frameRateCategoryView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-le v0, v2, :cond_2

    sget-object v2, Landroidx/compose/ui/platform/AndroidComposeView;->N0:LE31;

    monitor-enter v2

    :try_start_0
    invoke-virtual {v2, p0}, LE31;->j(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_2
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSnapshotObserver()LMj1;

    move-result-object v2

    iget-object v2, v2, LMj1;->a:LnX1;

    iget-object v3, v2, LnX1;->h:LWX0;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, LWX0;->g()V

    :cond_3
    invoke-virtual {v2}, LnX1;->a()V

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v2, v2, Lm8;->a:LXN0;

    invoke-interface {v2}, LXN0;->getLifecycle()LHN0;

    move-result-object v2

    goto :goto_2

    :cond_4
    move-object v2, v1

    :goto_2
    if-eqz v2, :cond_a

    iget-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    invoke-virtual {v2, v3}, LHN0;->b(LWN0;)V

    invoke-virtual {v2, p0}, LHN0;->b(LWN0;)V

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    if-eqz v2, :cond_5

    sget-object v3, LZk;->a:LZk;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LTs;->d:Ljava/lang/Object;

    check-cast v2, Landroid/view/autofill/AutofillManager;

    invoke-virtual {v2, v3}, Landroid/view/autofill/AutofillManager;->unregisterCallback(Landroid/view/autofill/AutofillManager$AutofillCallback;)V

    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    invoke-virtual {v2, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    invoke-virtual {v2, p0}, Landroid/view/ViewTreeObserver;->removeOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    invoke-virtual {v2, p0}, Landroid/view/ViewTreeObserver;->removeOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f:LcO0;

    if-eqz v2, :cond_6

    const/4 v3, 0x0

    iput-boolean v3, v2, LcO0;->c:Z

    :cond_6
    iput-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f:LcO0;

    const/16 v2, 0x1f

    if-lt v0, v2, :cond_7

    sget-object v0, LH8;->a:LH8;

    invoke-virtual {v0, p0}, LH8;->a(Landroid/view/View;)V

    :cond_7
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v2

    iget-object v2, v2, LTP1;->d:LE31;

    invoke-virtual {v2, v0}, LE31;->j(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    iget-object v2, v2, LVa0;->g:LE31;

    invoke-virtual {v2, v0}, LE31;->j(Ljava/lang/Object;)Z

    :cond_8
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object v0

    iget-object v2, v0, LkE1;->g:Lj;

    if-eqz v2, :cond_9

    sget-object v3, LX4;->a:Landroid/os/Handler;

    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, v0, LkE1;->g:Lj;

    :cond_9
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    iget-object v0, v0, LVa0;->g:LE31;

    invoke-virtual {v0, p0}, LE31;->j(Ljava/lang/Object;)Z

    return-void

    :cond_a
    const-string v0, "No lifecycle owner exists"

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p1

    check-cast p1, LVa0;

    iget-object p2, p1, LVa0;->c:Ljb0;

    const/4 p3, 0x1

    invoke-static {p2, p3}, Luh0;->l(Ljb0;Z)Z

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p1}, LVa0;->f()Ljb0;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LVa0;->i(Ljb0;)V

    if-eqz p2, :cond_0

    sget-object p1, Leb0;->a:Leb0;

    sget-object p3, Leb0;->c:Leb0;

    invoke-virtual {p2, p1, p3}, Ljb0;->s0(Leb0;Leb0;)V

    :cond_0
    return-void
.end method

.method public final onGlobalLayout()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->J()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x20

    if-gt v1, v0, :cond_0

    const/16 v1, 0x22

    if-ge v0, v1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->I(Landroid/content/res/Configuration;)V

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E0:Lu8;

    invoke-virtual {p1, v0}, LkX0;->j(Lu8;)Z

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->S:LqE;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->J()V

    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object p1

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    const-string v1, "AndroidOwner:onMeasure"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->l(Landroidx/compose/ui/node/LayoutNode;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    :goto_0
    invoke-static {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->g(I)J

    move-result-wide v1

    const/16 p1, 0x20

    ushr-long v3, v1, p1

    long-to-int v3, v3

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    invoke-static {p2}, Landroidx/compose/ui/platform/AndroidComposeView;->g(I)J

    move-result-wide v6

    ushr-long p1, v6, p1

    long-to-int p1, p1

    and-long/2addr v4, v6

    long-to-int p2, v4

    invoke-static {v3, v1, p1, p2}, LY51;->z(IIII)J

    move-result-wide p1

    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->S:LqE;

    if-nez v1, :cond_1

    new-instance v1, LqE;

    invoke-direct {v1, p1, p2}, LqE;-><init>(J)V

    iput-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->S:LqE;

    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->T:Z

    goto :goto_1

    :cond_1
    iget-wide v1, v1, LqE;->a:J

    invoke-static {v1, v2, p1, p2}, LqE;->b(JJ)Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->T:Z

    :cond_2
    :goto_1
    invoke-virtual {v0, p1, p2}, LkX0;->q(J)V

    invoke-virtual {v0}, LkX0;->l()V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->z()I

    move-result p1

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->p()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object p1

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->z()I

    move-result p2

    const/high16 v0, 0x40000000    # 2.0f

    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->p()I

    move-result v1

    invoke-static {v1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/view/View;->measure(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V
    .locals 11

    if-eqz p1, :cond_9

    const/4 p2, 0x1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_5

    iget-object v1, v0, La8;->b:LTP1;

    iget-object v1, v1, LTP1;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v0, La8;->g:Landroid/view/autofill/AutofillId;

    iget-object v3, v0, La8;->e:Ljava/lang/String;

    iget-object v0, v0, La8;->d:LkE1;

    invoke-static {p1, v1, v2, v3, v0}, LIK1;->k0(Landroid/view/ViewStructure;Landroidx/compose/ui/node/LayoutNode;Landroid/view/autofill/AutofillId;Ljava/lang/String;LkE1;)V

    sget-object v4, LVc1;->a:[Ljava/lang/Object;

    new-instance v4, LE31;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, LE31;-><init>(I)V

    invoke-virtual {v4, v1}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {v4, p1}, LE31;->a(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {v4}, LE31;->i()Z

    move-result v1

    if-eqz v1, :cond_5

    iget v1, v4, LE31;->b:I

    sub-int/2addr v1, p2

    invoke-virtual {v4, v1}, LE31;->k(I)Ljava/lang/Object;

    move-result-object v1

    const-string v5, "null cannot be cast to non-null type android.view.ViewStructure"

    invoke-static {v1, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/view/ViewStructure;

    iget v5, v4, LE31;->b:I

    sub-int/2addr v5, p2

    invoke-virtual {v4, v5}, LE31;->k(I)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getChildrenInfo()Ljava/util/List;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v6, :cond_0

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    iget-boolean v9, v8, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v9, :cond_4

    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v9

    if-nez v9, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v8}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v9

    if-eqz v9, :cond_3

    iget-object v9, v9, LKP1;->a:LO31;

    sget-object v10, LJP1;->g:LXP1;

    invoke-virtual {v9, v10}, LO31;->b(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    sget-object v10, LJP1;->h:LXP1;

    invoke-virtual {v9, v10}, LO31;->b(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    sget-object v10, LUP1;->q:LXP1;

    invoke-virtual {v9, v10}, LO31;->b(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    sget-object v10, LUP1;->r:LXP1;

    invoke-virtual {v9, v10}, LO31;->b(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    :cond_2
    invoke-virtual {v1, p2}, Landroid/view/ViewStructure;->addChildCount(I)I

    move-result v9

    invoke-virtual {v1, v9}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    move-result-object v9

    invoke-static {v9, v8, v2, v3, v0}, LIK1;->k0(Landroid/view/ViewStructure;Landroidx/compose/ui/node/LayoutNode;Landroid/view/autofill/AutofillId;Ljava/lang/String;LkE1;)V

    invoke-virtual {v4, v8}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {v4, v9}, LE31;->a(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v4, v8}, LE31;->a(Ljava/lang/Object;)V

    invoke-virtual {v4, v1}, LE31;->a(Ljava/lang/Object;)V

    :cond_4
    :goto_1
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_5
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->K:LTs;

    if-eqz v0, :cond_9

    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Lcl;

    iget-object v2, v1, Lcl;->a:Ljava/util/LinkedHashMap;

    iget-object v1, v1, Lcl;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_2

    :cond_6
    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/ViewStructure;->addChildCount(I)I

    move-result v2

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_2

    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_8

    invoke-virtual {p1, v2}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    move-result-object p1

    iget-object v1, v0, LTs;->e:Ljava/lang/Object;

    check-cast v1, Landroid/view/autofill/AutofillId;

    invoke-virtual {p1, v1, v3}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v3, v0, v1, v1}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/ViewStructure;->setAutofillType(I)V

    throw v1

    :cond_8
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_9
    :goto_2
    return-void
.end method

.method public final onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon;
    .locals 2

    invoke-virtual {p1, p2}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v0

    const/16 v1, 0x2002

    invoke-virtual {p1, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v1

    if-nez v1, :cond_2

    const/16 v1, 0x4002

    invoke-virtual {p1, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getPointerIconService()LTp1;

    move-result-object v0

    check-cast v0, Ls8;

    iget-object v0, v0, Ls8;->a:LSp1;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    instance-of p2, v0, Lpa;

    if-eqz p2, :cond_1

    check-cast v0, Lpa;

    iget p2, v0, Lpa;->b:I

    invoke-static {p1, p2}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    move-result-object p1

    return-object p1

    :cond_1
    const/16 p2, 0x3e8

    invoke-static {p1, p2}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    move-result-object p1

    return-object p1

    :cond_2
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon;

    move-result-object p1

    return-object p1
.end method

.method public final onResume(LXN0;)V
    .locals 4

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-ge p1, v0, :cond_0

    invoke-static {}, Laz0;->p()Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->setShowLayoutBounds(Z)V

    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f:LcO0;

    if-eqz p1, :cond_4

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->e:LbO0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, p1, LcO0;->a:Lty2;

    iget-object v2, v1, Lty2;->a:Ljava/lang/Object;

    check-cast v2, LsV0;

    iget-boolean v3, v2, LsV0;->a:Z

    if-eqz v3, :cond_4

    iget-boolean v2, v2, LsV0;->c:Z

    if-nez v2, :cond_4

    :try_start_0
    new-instance v2, Lma;

    const/16 v3, 0x12

    invoke-direct {v2, p1, v3}, Lma;-><init>(Ljava/lang/Object;I)V

    check-cast v0, LKv2;

    iget-object v0, v0, LKv2;->a:LFC;

    invoke-virtual {v0, v2}, LFC;->s(Lma;)Lou;

    move-result-object v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iget-object v0, v1, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LsV0;

    iget-boolean v1, v0, LsV0;->b:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v1, v0, LsV0;->c:Z

    if-eqz v1, :cond_2

    const-string v1, "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"

    invoke-static {v1}, LJq1;->a(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v0}, LsV0;->c()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LsV0;->c:Z

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p1, LcO0;->d:Lou;

    if-eqz v1, :cond_3

    invoke-interface {v1}, Lou;->cancel()V

    :cond_3
    iput-object v0, p1, LcO0;->d:Lou;

    :cond_4
    return-void
.end method

.method public final onRtlPropertiesChanged(I)V
    .locals 1

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->b:Z

    if-eqz v0, :cond_3

    sget-object v0, LPa0;->a:[I

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    sget-object p1, LbJ0;->b:LbJ0;

    goto :goto_0

    :cond_1
    sget-object p1, LbJ0;->a:LbJ0;

    :goto_0
    if-nez p1, :cond_2

    sget-object p1, LbJ0;->a:LbJ0;

    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->setLayoutDirection(LbJ0;)V

    :cond_3
    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/graphics/Rect;Landroid/graphics/Point;Ljava/util/function/Consumer;)V
    .locals 14

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1f

    if-lt p1, v0, :cond_2

    iget-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->H0:Lty2;

    if-eqz v5, :cond_2

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object p1

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getCoroutineContext()LHG;

    move-result-object v0

    new-instance v8, LX31;

    const/16 v1, 0x10

    new-array v1, v1, [LrN1;

    invoke-direct {v8, v1}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {p1}, LTP1;->a()LQP1;

    move-result-object p1

    new-instance v6, LWR;

    const/16 v12, 0x8

    const/4 v13, 0x1

    const/4 v7, 0x1

    const-class v9, LX31;

    const-string v10, "add"

    const-string v11, "add(Ljava/lang/Object;)Z"

    invoke-direct/range {v6 .. v13}, LWR;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v1, 0x0

    invoke-static {p1, v1, v6}, LLV1;->n0(LQP1;ILWR;)V

    const/4 p1, 0x2

    new-array p1, p1, [Lkotlin/jvm/functions/Function1;

    sget-object v2, LLj1;->w:LLj1;

    aput-object v2, p1, v1

    sget-object v2, LLj1;->x:LLj1;

    aput-object v2, p1, v7

    invoke-static {p1}, LHP;->p([Lkotlin/jvm/functions/Function1;)LNA;

    move-result-object p1

    iget-object v2, v8, LX31;->a:[Ljava/lang/Object;

    iget v3, v8, LX31;->c:I

    invoke-static {v2, p1, v1, v3}, Lli;->L0([Ljava/lang/Object;Ljava/util/Comparator;II)V

    iget p1, v8, LX31;->c:I

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    sub-int/2addr p1, v7

    iget-object v1, v8, LX31;->a:[Ljava/lang/Object;

    aget-object p1, v1, p1

    :goto_0
    check-cast p1, LrN1;

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v3, p1, LrN1;->c:LCx0;

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v4

    new-instance v1, LOB;

    iget-object v2, p1, LrN1;->a:LQP1;

    move-object v6, p0

    invoke-direct/range {v1 .. v6}, LOB;-><init>(LQP1;LCx0;LuF;Lty2;Landroidx/compose/ui/platform/AndroidComposeView;)V

    iget-object p1, p1, LrN1;->d:Lk91;

    invoke-static {p1}, Lth0;->v(LYI0;)LYI0;

    move-result-object v0

    invoke-interface {v0, p1, v7}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object p1

    invoke-virtual {v3}, LCx0;->a()J

    move-result-wide v4

    invoke-static {p1}, LIK1;->u0(LiE1;)LCx0;

    move-result-object p1

    invoke-static {p1}, Lbv2;->L(LCx0;)Landroid/graphics/Rect;

    move-result-object p1

    new-instance v0, Landroid/graphics/Point;

    const/16 v2, 0x20

    shr-long v7, v4, v2

    long-to-int v2, v7

    const-wide v7, 0xffffffffL

    and-long/2addr v4, v7

    long-to-int v4, v4

    invoke-direct {v0, v2, v4}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p0, p1, v0, v1}, LLo1;->o(Landroidx/compose/ui/platform/AndroidComposeView;Landroid/graphics/Rect;Landroid/graphics/Point;Landroid/view/ScrollCaptureCallback;)Landroid/view/ScrollCaptureTarget;

    move-result-object p1

    invoke-static {v3}, Lbv2;->L(LCx0;)Landroid/graphics/Rect;

    move-result-object v0

    invoke-static {p1, v0}, LLo1;->x(Landroid/view/ScrollCaptureTarget;Landroid/graphics/Rect;)V

    move-object/from16 v0, p3

    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final onScrollChanged()V
    .locals 0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->J()V

    return-void
.end method

.method public final onStop(LXN0;)V
    .locals 2

    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f:LcO0;

    if-eqz p1, :cond_5

    iget-object v0, p1, LcO0;->a:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LsV0;

    iget-boolean v1, v0, LsV0;->a:Z

    if-eqz v1, :cond_1

    iget-boolean v1, v0, LsV0;->c:Z

    if-nez v1, :cond_1

    iget-object v0, p1, LcO0;->d:Lou;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lou;->cancel()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p1, LcO0;->d:Lou;

    return-void

    :cond_1
    iget-boolean p1, v0, LsV0;->b:Z

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    iget-boolean p1, v0, LsV0;->c:Z

    if-nez p1, :cond_3

    const-string p1, "ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?"

    invoke-static {p1}, LJq1;->a(Ljava/lang/String;)V

    :cond_3
    iget-object p1, v0, LsV0;->d:Ljava/lang/Object;

    check-cast p1, LO31;

    invoke-virtual {p1}, LO31;->i()Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "Attempted to start retaining exited values with pending exited values"

    invoke-static {p1}, LJq1;->a(Ljava/lang/String;)V

    :cond_4
    const/4 p1, 0x0

    iput-boolean p1, v0, LsV0;->c:Z

    :cond_5
    :goto_0
    return-void
.end method

.method public final onTouchModeChanged(Z)V
    .locals 2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->r0:LLw0;

    iget-object v0, v0, LLw0;->a:LOl1;

    new-instance v1, LJw0;

    invoke-direct {v1, p1}, LJw0;-><init>(I)V

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final onVirtualViewTranslationResponses(Landroid/util/LongSparseArray;)V
    .locals 4

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-ge v1, v2, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0, p1}, Lfk0;->F(LS8;Landroid/util/LongSparseArray;)V

    return-void

    :cond_1
    iget-object v1, v0, LS8;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    new-instance v2, Ll;

    const/4 v3, 0x7

    invoke-direct {v2, v3, v0, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->p:LQM0;

    iget-object v0, v0, LQM0;->a:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G0:Z

    invoke-super {p0, p1}, Landroid/view/View;->onWindowFocusChanged(Z)V

    if-eqz p1, :cond_0

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-ge p1, v0, :cond_0

    invoke-static {}, Laz0;->p()Z

    move-result p1

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getShowLayoutBounds()Z

    move-result v0

    if-eq v0, p1, :cond_0

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->setShowLayoutBounds(Z)V

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-static {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->k(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_0
    return-void
.end method

.method public final p([F)V
    .locals 5

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-static {p1, v0}, LVW0;->e([F[F)V

    iget-wide v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    iget-wide v1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->a0:[F

    invoke-static {v2}, LVW0;->d([F)V

    invoke-static {v2, v0, v1}, LVW0;->f([FFF)V

    invoke-static {p1, v2}, LK8;->d0([F[F)V

    return-void
.end method

.method public final q(J)J
    .locals 7

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->A()V

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->b0:[F

    invoke-static {p1, p2, v0}, LVW0;->b(J[F)J

    move-result-wide p1

    const/16 v0, 0x20

    shr-long v1, p1, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget-wide v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    shr-long/2addr v2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float/2addr v2, v1

    const-wide v3, 0xffffffffL

    and-long/2addr p1, v3

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    iget-wide v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->f0:J

    and-long/2addr v5, v3

    long-to-int p2, v5

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    add-float/2addr p2, p1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v1, p1

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long v0, v1, v0

    and-long/2addr p1, v3

    or-long/2addr p1, v0

    return-wide p1
.end method

.method public final r(Z)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v1, v0, LkX0;->b:LHS;

    invoke-virtual {v1}, LHS;->J()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, LkX0;->e:LbA2;

    iget-object v1, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v1, LX31;

    iget v1, v1, LX31;->c:I

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    const-string v1, "AndroidOwner:measureAndLayout"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    if-eqz p1, :cond_2

    :try_start_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E0:Lu8;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    :goto_1
    invoke-virtual {v0, p1}, LkX0;->j(Lu8;)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_3
    const/4 p1, 0x0

    invoke-virtual {v0, p1}, LkX0;->a(Z)V

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G:Z

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->dispatchOnGlobalLayout()V

    iput-boolean p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final requestFocus(ILandroid/graphics/Rect;)Z
    .locals 5

    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-static {p1}, LPa0;->d(I)LHa0;

    move-result-object p1

    if-eqz p1, :cond_1

    iget p1, p1, LHa0;->a:I

    goto :goto_0

    :cond_1
    const/4 p1, 0x7

    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz p2, :cond_2

    invoke-static {p2}, Lbv2;->N(Landroid/graphics/Rect;)LiE1;

    move-result-object p2

    goto :goto_1

    :cond_2
    move-object p2, v2

    :goto_1
    new-instance v3, Lt8;

    const/4 v4, 0x0

    invoke-direct {v3, p1, v4}, Lt8;-><init>(II)V

    check-cast v0, LVa0;

    invoke-virtual {v0, p1, p2, v3}, LVa0;->e(ILiE1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object p2

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p2

    new-instance v3, Lt8;

    const/4 v4, 0x1

    invoke-direct {v3, p1, v4}, Lt8;-><init>(II)V

    check-cast p2, LVa0;

    invoke-virtual {p2, p1, v2, v3}, LVa0;->e(ILiE1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-static {p2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    :goto_2
    return v1

    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    move-result p2

    if-eqz p2, :cond_6

    if-ne p1, v1, :cond_5

    goto :goto_3

    :cond_5
    const/4 p2, 0x2

    if-ne p1, p2, :cond_6

    :goto_3
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object p2

    check-cast p2, LVa0;

    invoke-virtual {p2, p1}, LVa0;->h(I)Z

    move-result p1

    return p1

    :cond_6
    const/4 p1, 0x0

    return p1
.end method

.method public final s(Landroidx/compose/ui/node/LayoutNode;J)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    const-string v1, "AndroidOwner:measureAndLayout"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0, p1, p2, p3}, LkX0;->k(Landroidx/compose/ui/node/LayoutNode;J)V

    iget-object p1, v0, LkX0;->b:LHS;

    invoke-virtual {p1}, LHS;->J()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, LkX0;->a(Z)V

    iget-boolean p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G:Z

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/ViewTreeObserver;->dispatchOnGlobalLayout()V

    iput-boolean p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->G:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRectManager()LkE1;

    move-result-object p1

    invoke-virtual {p1}, LkE1;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public setAccessibilityEventBatchIntervalMillis(J)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    iput-wide p1, v0, LC8;->h:J

    return-void
.end method

.method public final setConfiguration(Landroid/content/res/Configuration;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->J:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final setContentCaptureManager$ui(LS8;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    return-void
.end method

.method public setCoroutineContext(LHG;)V
    .locals 10

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->n:LHG;

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->g:Ljava/lang/Object;

    check-cast p1, Lg11;

    instance-of v0, p1, LZ32;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LZ32;

    invoke-virtual {v0}, LZ32;->t0()V

    :cond_0
    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "visitSubtreeIf called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v2, v1, [Lg11;

    invoke-direct {v0, v2}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object p1

    invoke-static {v0, p1}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v2}, LX31;->b(Ljava/lang/Object;)V

    :goto_0
    iget p1, v0, LX31;->c:I

    if-eqz p1, :cond_c

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, p1}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lg11;

    invoke-virtual {p1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/2addr v2, v1

    if-eqz v2, :cond_b

    move-object v2, p1

    :goto_1
    if-eqz v2, :cond_b

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v1

    if-eqz v3, :cond_a

    const/4 v3, 0x0

    move-object v4, v2

    move-object v5, v3

    :goto_2
    if-eqz v4, :cond_a

    instance-of v6, v4, LXp1;

    if-eqz v6, :cond_3

    check-cast v4, LXp1;

    instance-of v6, v4, LZ32;

    if-eqz v6, :cond_9

    check-cast v4, LZ32;

    invoke-virtual {v4}, LZ32;->t0()V

    goto :goto_5

    :cond_3
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v1

    if-eqz v6, :cond_9

    instance-of v6, v4, LLQ;

    if-eqz v6, :cond_9

    move-object v6, v4

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v1

    if-eqz v9, :cond_7

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_4

    move-object v4, v6

    goto :goto_4

    :cond_4
    if-nez v5, :cond_5

    new-instance v5, LX31;

    new-array v8, v1, [Lg11;

    invoke-direct {v5, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v4, :cond_6

    invoke-virtual {v5, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_6
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_7
    :goto_4
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_3

    :cond_8
    if-ne v7, v8, :cond_9

    goto :goto_2

    :cond_9
    :goto_5
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_2

    :cond_a
    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    goto :goto_1

    :cond_b
    invoke-static {v0, p1}, LIK1;->K(LX31;Lg11;)V

    goto/16 :goto_0

    :cond_c
    return-void
.end method

.method public final setFrameEndScheduler$ui(LbO0;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->e:LbO0;

    return-void
.end method

.method public final setLastMatrixRecalculationAnimationTime$ui(J)V
    .locals 0

    iput-wide p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->d0:J

    return-void
.end method

.method public final setOnViewTreeOwnersAvailable(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->i0:Lkotlin/jvm/functions/Function1;

    :cond_1
    return-void
.end method

.method public final setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui(LQu0;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->c:LQu0;

    return-void
.end method

.method public setShowLayoutBounds(Z)V
    .locals 0

    iput-boolean p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->Q:Z

    return-void
.end method

.method public setUncaughtExceptionHandler(LzJ1;)V
    .locals 0

    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final setUncaughtExceptionHandler$ui(LzJ1;)V
    .locals 0

    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final t(I)Z
    .locals 7

    const/4 v0, 0x7

    if-ne p1, v0, :cond_0

    goto :goto_2

    :cond_0
    const/16 v0, 0x8

    if-ne p1, v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-static {p1}, LPa0;->c(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "Invalid focus direction"

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v2

    check-cast v2, LVa0;

    invoke-virtual {v2}, LVa0;->f()Ljb0;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-static {p1}, LPa0;->c(I)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-static {v2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lyb;->getInteropView()Landroid/view/View;

    move-result-object v1

    goto :goto_0

    :cond_2
    move-object v1, v2

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v3

    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v4

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v5

    const-string v6, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v5, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroid/view/ViewGroup;

    invoke-virtual {v4, v5, v3, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_3

    if-eqz v1, :cond_3

    invoke-static {v1, p1}, LK8;->k(Landroid/view/View;Landroid/view/View;)Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v2

    :goto_1
    if-eqz p1, :cond_4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p1, v0, v2}, LPa0;->b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    move-result p1

    return p1

    :cond_4
    :goto_2
    const/4 p1, 0x0

    return p1

    :cond_5
    invoke-static {v1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "findNextViewInEmbeddedView called when owner does not have anything focused."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    invoke-static {v1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1
.end method

.method public final u(LFj1;Z)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->D:LE31;

    if-nez p2, :cond_1

    iget-boolean p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F:Z

    if-nez p2, :cond_0

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    iget-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E:LE31;

    if-eqz p2, :cond_0

    invoke-virtual {p2, p1}, LE31;->j(Ljava/lang/Object;)Z

    :cond_0
    return-void

    :cond_1
    iget-boolean p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->F:Z

    if-nez p2, :cond_2

    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    return-void

    :cond_2
    iget-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E:LE31;

    if-nez p2, :cond_3

    new-instance p2, LE31;

    invoke-direct {p2}, LE31;-><init>()V

    iput-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->E:LE31;

    :cond_3
    invoke-virtual {p2, p1}, LE31;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public final v()V
    .locals 10

    iget-boolean v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->M:Z

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroidx/compose/ui/platform/AndroidComposeView;->getSnapshotObserver()LMj1;

    move-result-object v0

    iget-object v0, v0, LMj1;->a:LnX1;

    iget-object v3, v0, LnX1;->g:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v0, v0, LnX1;->f:LX31;

    iget v4, v0, LX31;->c:I

    move v5, v2

    move v6, v5

    :goto_0
    if-ge v5, v4, :cond_2

    iget-object v7, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v7, v7, v5

    check-cast v7, LmX1;

    invoke-virtual {v7}, LmX1;->d()V

    iget-object v7, v7, LmX1;->f:LO31;

    invoke-virtual {v7}, LO31;->j()Z

    move-result v7

    if-nez v7, :cond_0

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_0
    if-lez v6, :cond_1

    iget-object v7, v0, LX31;->a:[Ljava/lang/Object;

    sub-int v8, v5, v6

    aget-object v9, v7, v5

    aput-object v9, v7, v8

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    iget-object v5, v0, LX31;->a:[Ljava/lang/Object;

    sub-int v6, v4, v6

    invoke-static {v5, v6, v4, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    iput v6, v0, LX31;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    iput-boolean v2, p0, Landroidx/compose/ui/platform/AndroidComposeView;->M:Z

    goto :goto_3

    :goto_2
    monitor-exit v3

    throw v0

    :cond_3
    :goto_3
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->R:LDb;

    if-eqz v0, :cond_4

    invoke-static {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->f(Landroid/view/ViewGroup;)V

    :cond_4
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_6

    iget-object v3, v0, La8;->h:Lq31;

    iget v4, v3, Lq31;->d:I

    if-nez v4, :cond_5

    iget-boolean v4, v0, La8;->i:Z

    if-eqz v4, :cond_5

    iget-object v4, v0, La8;->a:LT41;

    iget-object v4, v4, LT41;->b:Ljava/lang/Object;

    check-cast v4, Landroid/view/autofill/AutofillManager;

    invoke-virtual {v4}, Landroid/view/autofill/AutofillManager;->commit()V

    iput-boolean v2, v0, La8;->i:Z

    :cond_5
    iget v3, v3, Lq31;->d:I

    if-eqz v3, :cond_6

    const/4 v3, 0x1

    iput-boolean v3, v0, La8;->i:Z

    :cond_6
    :goto_4
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v0}, LE31;->i()Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v0, v2}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    iget v0, v0, LE31;->b:I

    move v3, v2

    :goto_5
    if-ge v3, v0, :cond_9

    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v4, v3}, LE31;->f(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lte0;

    iget-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    if-ltz v3, :cond_8

    iget v6, v5, LE31;->b:I

    if-ge v3, v6, :cond_8

    iget-object v5, v5, LE31;->a:[Ljava/lang/Object;

    aget-object v6, v5, v3

    aput-object v1, v5, v3

    if-eqz v4, :cond_7

    invoke-interface {v4}, Lte0;->invoke()Ljava/lang/Object;

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_8
    invoke-virtual {v5, v3}, LE31;->n(I)V

    throw v1

    :cond_9
    iget-object v3, p0, Landroidx/compose/ui/platform/AndroidComposeView;->x0:LE31;

    invoke-virtual {v3, v2, v0}, LE31;->l(II)V

    goto :goto_4

    :cond_a
    return-void
.end method

.method public final w(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    const/4 v1, 0x1

    iput-boolean v1, v0, LC8;->y:Z

    invoke-virtual {v0}, LC8;->v()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, LC8;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :goto_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    iput-boolean v1, p1, LS8;->g:Z

    invoke-virtual {p1}, LS8;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p1, LS8;->h:Ljr;

    sget-object v0, LTi2;->a:LTi2;

    invoke-interface {p1, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final x(Landroidx/compose/ui/node/LayoutNode;ZZZ)V
    .locals 5

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    if-eqz p2, :cond_b

    iget-object p2, v0, LkX0;->b:LHS;

    iget-object v1, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget-object v1, v2, LyJ0;->d:LrJ0;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_a

    if-eq v1, v3, :cond_c

    const/4 v4, 0x2

    if-eq v1, v4, :cond_a

    const/4 v4, 0x3

    if-eq v1, v4, :cond_a

    const/4 v4, 0x4

    if-ne v1, v4, :cond_9

    iget-boolean v1, v2, LyJ0;->e:Z

    if-eqz v1, :cond_1

    if-nez p3, :cond_1

    goto/16 :goto_2

    :cond_1
    iput-boolean v3, v2, LyJ0;->e:Z

    iget-object p3, v2, LyJ0;->p:LmX0;

    iput-boolean v3, p3, LmX0;->t:Z

    iget-boolean p3, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz p3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object p3

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_3

    invoke-static {p1}, LkX0;->h(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result p3

    if-eqz p3, :cond_4

    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p3

    if-eqz p3, :cond_7

    iget-object p3, p3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean p3, p3, LyJ0;->e:Z

    if-ne p3, v3, :cond_7

    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p3

    if-nez p3, :cond_5

    invoke-static {p1}, LkX0;->i(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result p3

    if-eqz p3, :cond_8

    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p3

    if-eqz p3, :cond_6

    invoke-virtual {p3}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p3

    if-ne p3, v3, :cond_6

    goto :goto_1

    :cond_6
    sget-object p3, Ljz0;->c:Ljz0;

    invoke-virtual {p2, p1, p3}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    goto :goto_1

    :cond_7
    sget-object p3, Ljz0;->a:Ljz0;

    invoke-virtual {p2, p1, p3}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :cond_8
    :goto_1
    iget-boolean p2, v0, LkX0;->d:Z

    if-nez p2, :cond_c

    if-eqz p4, :cond_c

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_9
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_a
    iget-object p2, v0, LkX0;->h:LX31;

    new-instance p4, LjX0;

    invoke-direct {p4, p1, v3, p3}, LjX0;-><init>(Landroidx/compose/ui/node/LayoutNode;ZZ)V

    invoke-virtual {p2, p4}, LX31;->b(Ljava/lang/Object;)V

    return-void

    :cond_b
    invoke-virtual {v0, p1, p3}, LkX0;->p(Landroidx/compose/ui/node/LayoutNode;Z)Z

    move-result p2

    if-eqz p2, :cond_c

    if-eqz p4, :cond_c

    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_c
    :goto_2
    return-void
.end method

.method public final y(Landroidx/compose/ui/node/LayoutNode;ZZ)V
    .locals 8

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    const/4 v1, 0x0

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    iget-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    const/4 v6, 0x1

    if-eqz p2, :cond_b

    iget-object p2, v5, LkX0;->b:LHS;

    iget-object v7, v0, LyJ0;->d:LrJ0;

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    if-eqz v7, :cond_1

    if-eq v7, v6, :cond_13

    if-eq v7, v4, :cond_1

    if-eq v7, v3, :cond_13

    if-ne v7, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    iget-boolean v2, v0, LyJ0;->e:Z

    if-nez v2, :cond_2

    iget-boolean v2, v0, LyJ0;->f:Z

    if-eqz v2, :cond_3

    :cond_2
    if-nez p3, :cond_3

    goto/16 :goto_6

    :cond_3
    iput-boolean v6, v0, LyJ0;->f:Z

    iput-boolean v6, v0, LyJ0;->g:Z

    iget-object p3, v0, LyJ0;->p:LmX0;

    iput-boolean v6, p3, LmX0;->u:Z

    iput-boolean v6, p3, LmX0;->v:Z

    iget-boolean p3, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz p3, :cond_4

    goto/16 :goto_6

    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p3

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->L()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    if-eqz p3, :cond_5

    iget-object v0, p3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    if-ne v0, v6, :cond_5

    goto :goto_1

    :cond_5
    if-eqz p3, :cond_6

    iget-object v0, p3, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->f:Z

    if-ne v0, v6, :cond_6

    goto :goto_1

    :cond_6
    sget-object p3, Ljz0;->b:Ljz0;

    invoke-virtual {p2, p1, p3}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    goto :goto_2

    :cond_7
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    if-eqz v0, :cond_a

    if-eqz p3, :cond_8

    invoke-virtual {p3}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v0

    if-ne v0, v6, :cond_8

    goto :goto_2

    :cond_8
    if-eqz p3, :cond_9

    invoke-virtual {p3}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p3

    if-ne p3, v6, :cond_9

    goto :goto_2

    :cond_9
    sget-object p3, Ljz0;->d:Ljz0;

    invoke-virtual {p2, p1, p3}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :cond_a
    :goto_2
    iget-boolean p1, v5, LkX0;->d:Z

    if-nez p1, :cond_13

    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_b
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, v0, LyJ0;->d:LrJ0;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_13

    if-eq p2, v6, :cond_13

    if-eq p2, v4, :cond_13

    if-eq p2, v3, :cond_13

    if-ne p2, v2, :cond_12

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    if-eqz p2, :cond_d

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v2

    if-eqz v2, :cond_c

    goto :goto_3

    :cond_c
    const/4 v2, 0x0

    goto :goto_4

    :cond_d
    :goto_3
    move v2, v6

    :goto_4
    if-nez p3, :cond_e

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p3

    if-nez p3, :cond_13

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result p3

    if-eqz p3, :cond_e

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p3

    if-ne p3, v2, :cond_e

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result p3

    iget-object v3, v0, LyJ0;->p:LmX0;

    iget-boolean v3, v3, LmX0;->s:Z

    if-ne p3, v3, :cond_e

    goto :goto_6

    :cond_e
    iget-object p3, v0, LyJ0;->p:LmX0;

    iput-boolean v6, p3, LmX0;->u:Z

    iput-boolean v6, p3, LmX0;->v:Z

    iget-boolean v0, p1, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v0, :cond_f

    goto :goto_6

    :cond_f
    iget-boolean p3, p3, LmX0;->s:Z

    if-eqz p3, :cond_13

    if-eqz v2, :cond_13

    if-eqz p2, :cond_10

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result p3

    if-ne p3, v6, :cond_10

    goto :goto_5

    :cond_10
    if-eqz p2, :cond_11

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result p2

    if-ne p2, v6, :cond_11

    goto :goto_5

    :cond_11
    iget-object p2, v5, LkX0;->b:LHS;

    sget-object p3, Ljz0;->d:Ljz0;

    invoke-virtual {p2, p1, p3}, LHS;->k(Landroidx/compose/ui/node/LayoutNode;Ljz0;)V

    :goto_5
    iget-boolean p1, v5, LkX0;->d:Z

    if-nez p1, :cond_13

    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->D(Landroidx/compose/ui/node/LayoutNode;)V

    return-void

    :cond_12
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_13
    :goto_6
    return-void
.end method

.method public final z()V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->y:LC8;

    const/4 v1, 0x1

    iput-boolean v1, v0, LC8;->y:Z

    invoke-virtual {v0}, LC8;->v()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-boolean v2, v0, LC8;->J:Z

    if-nez v2, :cond_0

    iput-boolean v1, v0, LC8;->J:Z

    iget-object v2, v0, LC8;->j:Landroid/os/Handler;

    iget-object v0, v0, LC8;->L:Lk5;

    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView;->z:LS8;

    iput-boolean v1, v0, LS8;->g:Z

    invoke-virtual {v0}, LS8;->e()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-boolean v2, v0, LS8;->n:Z

    if-nez v2, :cond_1

    iput-boolean v1, v0, LS8;->n:Z

    iget-object v1, v0, LS8;->i:Landroid/os/Handler;

    iget-object v0, v0, LS8;->o:Lk5;

    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method
