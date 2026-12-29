.class public Lcom/facebook/react/views/textinput/ReactTextInputManager;
.super Lcom/facebook/react/uimanager/BaseViewManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/BaseViewManager<",
        "Lsz1;",
        "LYJ0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008;\n\u0002\u0018\u0002\n\u0002\u0008+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u000b\u0008\u0017\u0018\u0000 \u00bc\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u00bd\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u000e\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u0016H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001b2\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017\u00a2\u0006\u0004\u0008\"\u0010#J)\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00062\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008\"\u0010$J\u001f\u0010\'\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010*\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u001bH\u0007\u00a2\u0006\u0004\u0008*\u0010+J\u001f\u0010.\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0007\u00a2\u0006\u0004\u0008.\u0010/J!\u00101\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u00100\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u00081\u00102J\u001f\u00104\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u00103\u001a\u00020,H\u0007\u00a2\u0006\u0004\u00084\u0010/J!\u00106\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u00105\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u00086\u00102J!\u00108\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u00107\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u00088\u00102J!\u0010:\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u00109\u001a\u0004\u0018\u00010\u001fH\u0007\u00a2\u0006\u0004\u0008:\u0010;J\u001f\u0010>\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008>\u0010?J!\u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010@\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008A\u00102J\u001f\u0010C\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010B\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008C\u0010?J!\u0010E\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010D\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008E\u00102J\u001f\u0010G\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010F\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008G\u0010?J\u001f\u0010I\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010H\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008I\u0010?J\u001f\u0010K\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010J\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008K\u0010?J\u001f\u0010M\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010L\u001a\u00020,H\u0007\u00a2\u0006\u0004\u0008M\u0010/J\u001f\u0010O\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010N\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008O\u0010?J!\u0010Q\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010P\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008Q\u00102J!\u0010S\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008S\u0010TJ!\u0010U\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008U\u0010TJ!\u0010V\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008V\u0010TJ!\u0010W\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008W\u0010TJ\u001f\u0010Y\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010X\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008Y\u0010?J\u001f\u0010[\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008[\u0010?J\u001f\u0010]\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008]\u0010?J!\u0010^\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008^\u0010TJ!\u0010`\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010_\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008`\u0010TJ!\u0010b\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010a\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008b\u00102J!\u0010d\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010c\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008d\u00102J!\u0010f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010e\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008f\u00102J\u001f\u0010h\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\u001bH\u0007\u00a2\u0006\u0004\u0008h\u0010+J\u001f\u0010j\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010i\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008j\u0010?J\u001f\u0010l\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u001bH\u0007\u00a2\u0006\u0004\u0008l\u0010+J!\u0010n\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010m\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008n\u0010TJ!\u0010p\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010o\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008p\u00102J!\u0010r\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010q\u001a\u0004\u0018\u00010<H\u0007\u00a2\u0006\u0004\u0008r\u0010sJ\u001f\u0010u\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010t\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008u\u0010?J\u001f\u0010w\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010v\u001a\u00020<H\u0007\u00a2\u0006\u0004\u0008w\u0010?J\u001f\u0010z\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010y\u001a\u00020xH\u0007\u00a2\u0006\u0004\u0008z\u0010{J!\u0010}\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010|\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008}\u00102J!\u0010\u007f\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0008\u0010~\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008\u007f\u00102J$\u0010\u0081\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0007\u00a2\u0006\u0005\u0008\u0081\u0001\u0010;J\"\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0082\u0001\u001a\u00020<H\u0007\u00a2\u0006\u0005\u0008\u0083\u0001\u0010?J$\u0010\u0085\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0005\u0008\u0085\u0001\u00102J,\u0010\u0088\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0087\u0001\u001a\u00020,H\u0007\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J$\u0010\u008b\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0005\u0008\u008b\u0001\u00102J\"\u0010\u008c\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008c\u0001\u001a\u00020<H\u0007\u00a2\u0006\u0005\u0008\u008c\u0001\u0010?J\"\u0010\u008e\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008d\u0001\u001a\u00020<H\u0007\u00a2\u0006\u0005\u0008\u008e\u0001\u0010?J$\u0010\u0090\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0005\u0008\u0090\u0001\u00102J,\u0010\u0092\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0007\u0010\u0091\u0001\u001a\u00020,H\u0007\u00a2\u0006\u0006\u0008\u0092\u0001\u0010\u0089\u0001J-\u0010\u0093\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u001b2\u0008\u0010R\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0006\u0008\u0093\u0001\u0010\u0094\u0001J$\u0010\u0096\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0005\u0008\u0096\u0001\u00102J\u001a\u0010\u0097\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0002H\u0014\u00a2\u0006\u0006\u0008\u0097\u0001\u0010\u0098\u0001J$\u0010\u009b\u0001\u001a\u00020!2\u0007\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u009a\u0001\u001a\u00020\u0002H\u0014\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J\u001d\u0010\u009d\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016H\u0016\u00a2\u0006\u0005\u0008\u009d\u0001\u0010\u0019J>\u0010\u00a2\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u009e\u0001\u001a\u00020\u001b2\u0007\u0010\u009f\u0001\u001a\u00020\u001b2\u0007\u0010\u00a0\u0001\u001a\u00020\u001b2\u0007\u0010\u00a1\u0001\u001a\u00020\u001bH\u0016\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001J0\u0010\u00a8\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\u0008\u0010\u00a5\u0001\u001a\u00030\u00a4\u00012\u0008\u0010\u00a7\u0001\u001a\u00030\u00a6\u0001H\u0016\u00a2\u0006\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001J.\u0010\u00ac\u0001\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020\u00022\u0008\u0010\u00a5\u0001\u001a\u00030\u00a4\u00012\u0008\u0010\u00ab\u0001\u001a\u00030\u00aa\u0001\u00a2\u0006\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001J\'\u0010\u00ac\u0001\u001a\u00030\u00b0\u00012\t\u0010\u00ae\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u00af\u0001\u001a\u00020\u001bH\u0002\u00a2\u0006\u0006\u0008\u00ac\u0001\u0010\u00b1\u0001J \u0010A\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u00b2\u0001\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008A\u0010+J0\u0010\u00b5\u0001\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\u0014\u0010\u00b4\u0001\u001a\u000b\u0012\u0006\u0008\u0001\u0012\u00020\u00060\u00b3\u0001\"\u00020\u0006H\u0002\u00a2\u0006\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001R)\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0011\u0010\u00b7\u0001\u001a\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001\"\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001\u00a8\u0006\u00be\u0001"
    }
    d2 = {
        "Lcom/facebook/react/views/textinput/ReactTextInputManager;",
        "Lcom/facebook/react/uimanager/BaseViewManager;",
        "Lsz1;",
        "LYJ0;",
        "<init>",
        "()V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LS92;",
        "context",
        "createViewInstance",
        "(LS92;)Lsz1;",
        "LUy1;",
        "createShadowNodeInstance",
        "()LUy1;",
        "LLC1;",
        "reactTextViewManagerCallback",
        "(LLC1;)LUy1;",
        "Ljava/lang/Class;",
        "getShadowNodeClass",
        "()Ljava/lang/Class;",
        "",
        "",
        "getExportedCustomBubblingEventTypeConstants",
        "()Ljava/util/Map;",
        "getExportedCustomDirectEventTypeConstants",
        "",
        "getCommandsMap",
        "reactEditText",
        "commandId",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "args",
        "LTi2;",
        "receiveCommand",
        "(Lsz1;ILcom/facebook/react/bridge/ReadableArray;)V",
        "(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "view",
        "extraData",
        "updateExtraData",
        "(Lsz1;Ljava/lang/Object;)V",
        "lineHeight",
        "setLineHeight",
        "(Lsz1;I)V",
        "",
        "fontSize",
        "setFontSize",
        "(Lsz1;F)V",
        "fontFamily",
        "setFontFamily",
        "(Lsz1;Ljava/lang/String;)V",
        "maxFontSizeMultiplier",
        "setMaxFontSizeMultiplier",
        "fontWeight",
        "setFontWeight",
        "fontStyle",
        "setFontStyle",
        "fontVariant",
        "setFontVariant",
        "(Lsz1;Lcom/facebook/react/bridge/ReadableArray;)V",
        "",
        "includepad",
        "setIncludeFontPadding",
        "(Lsz1;Z)V",
        "value",
        "setImportantForAutofill",
        "onSelectionChange",
        "setOnSelectionChange",
        "submitBehavior",
        "setSubmitBehavior",
        "onContentSizeChange",
        "setOnContentSizeChange",
        "onScroll",
        "setOnScroll",
        "onKeyPress",
        "setOnKeyPress",
        "letterSpacing",
        "setLetterSpacing",
        "allowFontScaling",
        "setAllowFontScaling",
        "placeholder",
        "setPlaceholder",
        "color",
        "setPlaceholderTextColor",
        "(Lsz1;Ljava/lang/Integer;)V",
        "setSelectionColor",
        "setSelectionHandleColor",
        "setCursorColor",
        "caretHidden",
        "setCaretHidden",
        "contextMenuHidden",
        "setContextMenuHidden",
        "selectTextOnFocus",
        "setSelectTextOnFocus",
        "setColor",
        "underlineColor",
        "setUnderlineColor",
        "textAlign",
        "setTextAlign",
        "textAlignVertical",
        "setTextAlignVertical",
        "resource",
        "setInlineImageLeft",
        "padding",
        "setInlineImagePadding",
        "editable",
        "setEditable",
        "numLines",
        "setNumLines",
        "maxLength",
        "setMaxLength",
        "autoComplete",
        "setTextContentType",
        "autoCorrect",
        "setAutoCorrect",
        "(Lsz1;Ljava/lang/Boolean;)V",
        "multiline",
        "setMultiline",
        "password",
        "setSecureTextEntry",
        "Lcom/facebook/react/bridge/Dynamic;",
        "autoCapitalize",
        "setAutoCapitalize",
        "(Lsz1;Lcom/facebook/react/bridge/Dynamic;)V",
        "keyboardType",
        "setKeyboardType",
        "returnKeyType",
        "setReturnKeyType",
        "acceptDragAndDropTypes",
        "setAcceptDragAndDropTypes",
        "disableFullscreenUI",
        "setDisableFullscreenUI",
        "returnKeyLabel",
        "setReturnKeyLabel",
        "index",
        "borderRadius",
        "setBorderRadius",
        "(Lsz1;IF)V",
        "borderStyle",
        "setBorderStyle",
        "showKeyboardOnFocus",
        "autoFocus",
        "setAutoFocus",
        "textDecorationLineString",
        "setTextDecorationLine",
        "width",
        "setBorderWidth",
        "setBorderColor",
        "(Lsz1;ILjava/lang/Integer;)V",
        "overflow",
        "setOverflow",
        "onAfterUpdateTransaction",
        "(Lsz1;)V",
        "reactContext",
        "editText",
        "addEventEmitters",
        "(LS92;Lsz1;)V",
        "getExportedViewConstants",
        "left",
        "top",
        "right",
        "bottom",
        "setPadding",
        "(Lsz1;IIII)V",
        "LiC1;",
        "props",
        "Lt02;",
        "stateWrapper",
        "updateState",
        "(Lsz1;LiC1;Lt02;)Ljava/lang/Object;",
        "LCV0;",
        "state",
        "getReactTextUpdate",
        "(Lsz1;LiC1;LCV0;)Ljava/lang/Object;",
        "text",
        "mostRecentEventCount",
        "LFC1;",
        "(Ljava/lang/String;I)LFC1;",
        "mode",
        "",
        "hints",
        "setAutofillHints",
        "(Lsz1;[Ljava/lang/String;)V",
        "LLC1;",
        "getReactTextViewManagerCallback",
        "()LLC1;",
        "setReactTextViewManagerCallback",
        "(LLC1;)V",
        "Companion",
        "zC1",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "AndroidTextInput"
.end annotation


# static fields
.field private static final AUTOCAPITALIZE_FLAGS:I = 0x7000

.field private static final BLUR_TEXT_INPUT:I = 0x2

.field public static final Companion:LzC1;

.field private static final DRAWABLE_HANDLE_FIELDS:[Ljava/lang/String;

.field private static final DRAWABLE_HANDLE_RESOURCES:[Ljava/lang/String;

.field private static final EMPTY_FILTERS:[Landroid/text/InputFilter;

.field private static final FOCUS_TEXT_INPUT:I = 0x1

.field private static final IME_ACTION_ID:I = 0x670

.field private static final INPUT_TYPE_KEYBOARD_DECIMAL_PAD:I = 0x2002

.field private static final INPUT_TYPE_KEYBOARD_NUMBERED:I = 0x3002

.field private static final INPUT_TYPE_KEYBOARD_NUMBER_PAD:I = 0x2

.field private static final KEYBOARD_TYPE_DECIMAL_PAD:Ljava/lang/String; = "decimal-pad"

.field private static final KEYBOARD_TYPE_EMAIL_ADDRESS:Ljava/lang/String; = "email-address"

.field private static final KEYBOARD_TYPE_NUMBER_PAD:Ljava/lang/String; = "number-pad"

.field private static final KEYBOARD_TYPE_NUMERIC:Ljava/lang/String; = "numeric"

.field private static final KEYBOARD_TYPE_PHONE_PAD:Ljava/lang/String; = "phone-pad"

.field private static final KEYBOARD_TYPE_URI:Ljava/lang/String; = "url"

.field private static final KEYBOARD_TYPE_VISIBLE_PASSWORD:Ljava/lang/String; = "visible-password"

.field public static final REACT_CLASS:Ljava/lang/String; = "AndroidTextInput"

.field private static final REACT_PROPS_AUTOFILL_HINTS_MAP:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final SET_MOST_RECENT_EVENT_COUNT:I = 0x3

.field private static final SET_TEXT_AND_SELECTION:I = 0x4

.field private static final TAG:Ljava/lang/String; = "ReactTextInputManager"

.field private static final TX_STATE_KEY_ATTRIBUTED_STRING:S = 0x0s

.field private static final TX_STATE_KEY_MOST_RECENT_EVENT_COUNT:S = 0x3s

.field private static final TX_STATE_KEY_PARAGRAPH_ATTRIBUTES:S = 0x1s

.field private static final UNSET:I = -0x1


# instance fields
.field private reactTextViewManagerCallback:LLC1;


# direct methods
.method static constructor <clinit>()V
    .locals 38

    new-instance v0, LzC1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    new-instance v1, Lkotlin/Pair;

    const-string v0, "birthdate-day"

    const-string v2, "birthDateDay"

    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    const-string v0, "birthdate-full"

    const-string v3, "birthDateFull"

    invoke-direct {v2, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lkotlin/Pair;

    const-string v0, "birthdate-month"

    const-string v4, "birthDateMonth"

    invoke-direct {v3, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lkotlin/Pair;

    const-string v0, "birthdate-year"

    const-string v5, "birthDateYear"

    invoke-direct {v4, v0, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lkotlin/Pair;

    const-string v0, "cc-csc"

    const-string v6, "creditCardSecurityCode"

    invoke-direct {v5, v0, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    const-string v0, "cc-exp"

    const-string v7, "creditCardExpirationDate"

    invoke-direct {v6, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lkotlin/Pair;

    const-string v0, "cc-exp-day"

    const-string v8, "creditCardExpirationDay"

    invoke-direct {v7, v0, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lkotlin/Pair;

    const-string v0, "cc-exp-month"

    const-string v9, "creditCardExpirationMonth"

    invoke-direct {v8, v0, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, Lkotlin/Pair;

    const-string v0, "cc-exp-year"

    const-string v10, "creditCardExpirationYear"

    invoke-direct {v9, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, Lkotlin/Pair;

    const-string v0, "cc-number"

    const-string v11, "creditCardNumber"

    invoke-direct {v10, v0, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v11, Lkotlin/Pair;

    const-string v0, "email"

    const-string v12, "emailAddress"

    invoke-direct {v11, v0, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v12, Lkotlin/Pair;

    const-string v0, "gender"

    invoke-direct {v12, v0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lkotlin/Pair;

    const-string v0, "name"

    const-string v14, "personName"

    invoke-direct {v13, v0, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v14, Lkotlin/Pair;

    const-string v0, "name-family"

    const-string v15, "personFamilyName"

    invoke-direct {v14, v0, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v15, Lkotlin/Pair;

    const-string v0, "name-given"

    move-object/from16 v16, v1

    const-string v1, "personGivenName"

    invoke-direct {v15, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "name-middle"

    move-object/from16 v17, v2

    const-string v2, "personMiddleName"

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "name-middle-initial"

    move-object/from16 v18, v0

    const-string v0, "personMiddleInitial"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "name-prefix"

    move-object/from16 v19, v1

    const-string v1, "personNamePrefix"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "name-suffix"

    move-object/from16 v20, v0

    const-string v0, "personNameSuffix"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "password"

    invoke-direct {v0, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v21, v0

    const-string v0, "password-new"

    move-object/from16 v22, v1

    const-string v1, "newPassword"

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v1, "postal-address"

    move-object/from16 v23, v2

    const-string v2, "postalAddress"

    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "postal-address-country"

    move-object/from16 v24, v0

    const-string v0, "addressCountry"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "postal-address-extended"

    move-object/from16 v25, v1

    const-string v1, "extendedAddress"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "postal-address-extended-postal-code"

    move-object/from16 v26, v0

    const-string v0, "extendedPostalCode"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "postal-address-locality"

    move-object/from16 v27, v1

    const-string v1, "addressLocality"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "postal-address-region"

    move-object/from16 v28, v0

    const-string v0, "addressRegion"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "postal-code"

    move-object/from16 v29, v1

    const-string v1, "postalCode"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "street-address"

    move-object/from16 v30, v0

    const-string v0, "streetAddress"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "sms-otp"

    move-object/from16 v31, v1

    const-string v1, "smsOTPCode"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "tel"

    move-object/from16 v32, v0

    const-string v0, "phoneNumber"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "tel-country-code"

    move-object/from16 v33, v1

    const-string v1, "phoneCountryCode"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "tel-national"

    move-object/from16 v34, v0

    const-string v0, "phoneNational"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lkotlin/Pair;

    const-string v2, "tel-device"

    move-object/from16 v35, v1

    const-string v1, "phoneNumberDevice"

    invoke-direct {v0, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v2, "username"

    invoke-direct {v1, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    move-object/from16 v36, v0

    const-string v0, "username-new"

    move-object/from16 v37, v1

    const-string v1, "newUsername"

    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v36

    move-object/from16 v36, v2

    move-object/from16 v2, v17

    move-object/from16 v17, v19

    move-object/from16 v19, v22

    move-object/from16 v22, v24

    move-object/from16 v24, v26

    move-object/from16 v26, v28

    move-object/from16 v28, v30

    move-object/from16 v30, v32

    move-object/from16 v32, v34

    move-object/from16 v34, v1

    move-object/from16 v1, v16

    move-object/from16 v16, v18

    move-object/from16 v18, v20

    move-object/from16 v20, v21

    move-object/from16 v21, v23

    move-object/from16 v23, v25

    move-object/from16 v25, v27

    move-object/from16 v27, v29

    move-object/from16 v29, v31

    move-object/from16 v31, v33

    move-object/from16 v33, v35

    move-object/from16 v35, v37

    filled-new-array/range {v1 .. v36}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->REACT_PROPS_AUTOFILL_HINTS_MAP:Ljava/util/Map;

    const/4 v0, 0x0

    new-array v0, v0, [Landroid/text/InputFilter;

    sput-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->EMPTY_FILTERS:[Landroid/text/InputFilter;

    const-string v0, "mTextSelectHandleRightRes"

    const-string v1, "mTextSelectHandleRes"

    const-string v2, "mTextSelectHandleLeftRes"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->DRAWABLE_HANDLE_RESOURCES:[Ljava/lang/String;

    const-string v0, "mSelectHandleRight"

    const-string v1, "mSelectHandleCenter"

    const-string v2, "mSelectHandleLeft"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->DRAWABLE_HANDLE_FIELDS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/facebook/react/uimanager/BaseViewManager;-><init>()V

    return-void
.end method

.method public static synthetic a(LS92;Lsz1;Landroid/view/View;Z)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->addEventEmitters$lambda$2(LS92;Lsz1;Landroid/view/View;Z)V

    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->TAG:Ljava/lang/String;

    return-object v0
.end method

.method private static final addEventEmitters$lambda$2(LS92;Lsz1;Landroid/view/View;Z)V
    .locals 6

    iget v2, p0, LS92;->b:I

    sget-object p2, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p0, p2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p0

    if-eqz p3, :cond_0

    if-eqz p0, :cond_2

    new-instance p2, Lr52;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const/4 p3, 0x7

    invoke-direct {p2, v2, p1, p3}, Lr52;-><init>(III)V

    invoke-interface {p0, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void

    :cond_0
    if-eqz p0, :cond_1

    new-instance p2, Lr52;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p3

    const/4 v0, 0x4

    invoke-direct {p2, v2, p3, v0}, Lr52;-><init>(III)V

    invoke-interface {p0, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_1
    if-eqz p0, :cond_2

    new-instance v0, Lyb0;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v3

    invoke-virtual {p1}, Lsf;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lyb0;-><init>(Ljava/lang/String;IIIZ)V

    invoke-interface {p0, v0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    return-void
.end method

.method private static final addEventEmitters$lambda$3(Lsz1;LS92;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 10

    and-int/lit16 p2, p3, 0xff

    const/4 p4, 0x1

    if-nez p2, :cond_0

    if-nez p3, :cond_7

    :cond_0
    invoke-virtual {p0}, Lsz1;->e()Z

    move-result p2

    invoke-virtual {p0}, Lsz1;->j()Z

    move-result v0

    iget-object v1, p0, Lsz1;->p:Ljava/lang/String;

    const/4 v2, 0x0

    if-nez v1, :cond_2

    invoke-virtual {p0}, Lsz1;->e()Z

    move-result v1

    if-nez v1, :cond_1

    move v1, p4

    goto :goto_0

    :cond_1
    move v1, v2

    goto :goto_0

    :cond_2
    const-string v3, "blurAndSubmit"

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :goto_0
    if-eqz v0, :cond_3

    sget-object v3, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    invoke-static {p1, v3}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v3

    if-eqz v3, :cond_3

    new-instance v4, Lyb0;

    iget v6, p1, LS92;->b:I

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v7

    invoke-virtual {p0}, Lsf;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x4

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lyb0;-><init>(Ljava/lang/String;IIIZ)V

    invoke-interface {v3, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {p0}, Lsz1;->d()V

    :cond_4
    if-nez v1, :cond_7

    if-nez v0, :cond_7

    if-nez p2, :cond_5

    goto :goto_1

    :cond_5
    const/4 p0, 0x5

    if-eq p3, p0, :cond_7

    const/4 p0, 0x7

    if-ne p3, p0, :cond_6

    goto :goto_1

    :cond_6
    return v2

    :cond_7
    :goto_1
    return p4
.end method

.method public static synthetic b(Lsz1;LS92;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->addEventEmitters$lambda$3(Lsz1;LS92;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method private final getReactTextUpdate(Ljava/lang/String;I)LFC1;
    .locals 11

    .line 1
    new-instance v1, Landroid/text/SpannableStringBuilder;

    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 2
    invoke-virtual {v1, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 3
    new-instance v0, LFC1;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move v2, p2

    invoke-direct/range {v0 .. v10}, LFC1;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    return-object v0
.end method

.method private final varargs setAutofillHints(Lsz1;[Ljava/lang/String;)V
    .locals 1

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/view/View;->setAutofillHints([Ljava/lang/String;)V

    return-void
.end method

.method private final setImportantForAutofill(Lsz1;I)V
    .locals 0

    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->setImportantForAutofill(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic addEventEmitters(LS92;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, Lsz1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->addEventEmitters(LS92;Lsz1;)V

    return-void
.end method

.method public addEventEmitters(LS92;Lsz1;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "editText"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {p1, v0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    .line 5
    invoke-virtual {p2, v0}, Lsz1;->setEventDispatcher(Lcom/facebook/react/uimanager/events/EventDispatcher;)V

    .line 6
    new-instance v0, LBC1;

    invoke-direct {v0, p1, p2}, LBC1;-><init>(LS92;Lsz1;)V

    invoke-virtual {p2, v0}, Lsz1;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 7
    new-instance v0, LxC1;

    invoke-direct {v0, p1, p2}, LxC1;-><init>(LS92;Lsz1;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 8
    new-instance v0, LyC1;

    invoke-direct {v0, p1, p2}, LyC1;-><init>(LS92;Lsz1;)V

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    return-void
.end method

.method public createShadowNodeInstance()LUy1;
    .locals 2

    .line 2
    new-instance v0, LAC1;

    const/4 v1, 0x0

    .line 3
    invoke-direct {v0, v1}, LAC1;-><init>(LLC1;)V

    return-object v0
.end method

.method public final createShadowNodeInstance(LLC1;)LUy1;
    .locals 1

    .line 4
    new-instance v0, LAC1;

    invoke-direct {v0, p1}, LAC1;-><init>(LLC1;)V

    return-object v0
.end method

.method public bridge synthetic createShadowNodeInstance()LeC1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->createShadowNodeInstance()LUy1;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->createViewInstance(LS92;)Lsz1;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lsz1;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lsz1;

    invoke-direct {v0, p1}, Lsz1;-><init>(LS92;)V

    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    move-result p1

    const v1, -0x20001

    and-int/2addr p1, v1

    .line 4
    invoke-virtual {v0, p1}, Lsz1;->setInputType(I)V

    .line 5
    const-string p1, "done"

    invoke-virtual {v0, p1}, Lsz1;->setReturnKeyType(Ljava/lang/String;)V

    .line 6
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {p1, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getCommandsMap()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "focusTextInput"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "blurTextInput"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public getExportedCustomBubblingEventTypeConstants()Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomBubblingEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    :cond_0
    new-instance v1, Lkotlin/Pair;

    const-string v2, "bubbled"

    const-string v3, "onSubmitEditing"

    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lkotlin/Pair;

    const-string v4, "captured"

    const-string v5, "onSubmitEditingCapture"

    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v3}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v3, Lkotlin/Pair;

    const-string v5, "phasedRegistrationNames"

    invoke-direct {v3, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v3, Lkotlin/Pair;

    const-string v6, "topSubmitEditing"

    invoke-direct {v3, v6, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v6, "onEndEditing"

    invoke-direct {v1, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    const-string v7, "onEndEditingCapture"

    invoke-direct {v6, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v6}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v6}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v6, Lkotlin/Pair;

    const-string v7, "topEndEditing"

    invoke-direct {v6, v7, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    const-string v7, "onKeyPress"

    invoke-direct {v1, v2, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    const-string v7, "onKeyPressCapture"

    invoke-direct {v2, v4, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v5, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v4, "topKeyPress"

    invoke-direct {v2, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v6, v2}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-object v0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    :cond_0
    sget-object v1, LvN1;->a:Lwg1;

    sget-object v2, LvN1;->d:LvN1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lwg1;->g(LvN1;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "registrationName"

    const-string v3, "onScroll"

    invoke-static {v2, v3}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-object v0
.end method

.method public getExportedViewConstants()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "none"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x1000

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "characters"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x2000

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v4, "words"

    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v0, 0x4000

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    const-string v5, "sentences"

    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2, v3, v4}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "AutoCapitalizationType"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "AndroidTextInput"

    return-object v0
.end method

.method public final getReactTextUpdate(Lsz1;LiC1;LCV0;)Ljava/lang/Object;
    .locals 12

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "props"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p3}, LCV0;->getCount()I

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const/4 v0, 0x0

    .line 5
    invoke-interface {p3, v0}, LCV0;->A(I)LCV0;

    move-result-object v1

    const/4 v2, 0x1

    .line 6
    invoke-interface {p3, v2}, LCV0;->A(I)LCV0;

    move-result-object v3

    .line 7
    sget-object v4, Ld92;->a:Lib;

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    const-string v5, "getContext(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, p0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->reactTextViewManagerCallback:LLC1;

    .line 9
    invoke-static {v4, v1, v5}, Ld92;->g(Landroid/content/Context;LCV0;LLC1;)Landroid/text/Spannable;

    move-result-object v7

    const/4 v4, 0x2

    .line 10
    invoke-interface {v3, v4}, LCV0;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    .line 11
    const-string v5, "balanced"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    const-string v4, "simple"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    :cond_1
    move v10, v2

    goto :goto_0

    :cond_2
    move v10, v0

    goto :goto_0

    :cond_3
    move v10, v4

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getJustificationMode()I

    move-result v3

    const/4 v4, 0x3

    .line 13
    invoke-interface {p3, v4}, LCV0;->getInt(I)I

    move-result v8

    .line 14
    invoke-static {v1}, Ld92;->k(LCV0;)Z

    move-result p3

    invoke-virtual {p1}, Lsz1;->getGravityHorizontal$ReactAndroid_release()I

    move-result p1

    .line 15
    const-string v1, "textAlign"

    invoke-virtual {p2, v1}, LiC1;->c(Ljava/lang/String;)Z

    move-result v5

    const-string v6, "justify"

    if-nez v5, :cond_4

    move v9, p1

    goto :goto_3

    .line 16
    :cond_4
    invoke-virtual {p2}, LiC1;->b()Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    :cond_5
    :goto_1
    move v9, v4

    goto :goto_3

    :cond_6
    if-eqz p1, :cond_b

    .line 18
    const-string v5, "auto"

    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_2

    .line 19
    :cond_7
    const-string v5, "left"

    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/4 v9, 0x5

    if-eqz v5, :cond_8

    if-eqz p3, :cond_5

    goto :goto_3

    .line 20
    :cond_8
    const-string v5, "right"

    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    if-eqz p3, :cond_c

    goto :goto_1

    .line 21
    :cond_9
    const-string p3, "center"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_a

    move v9, v2

    goto :goto_3

    .line 22
    :cond_a
    const-string p3, "Invalid textAlign: "

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p3, "ReactNative"

    invoke-static {p3, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_b
    :goto_2
    move v9, v0

    .line 23
    :cond_c
    :goto_3
    invoke-virtual {p2, v1}, LiC1;->c(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_d

    move v11, v3

    goto :goto_4

    .line 24
    :cond_d
    invoke-virtual {p2}, LiC1;->b()Ljava/lang/String;

    move-result-object p1

    .line 25
    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_e

    move v11, v2

    goto :goto_4

    :cond_e
    move v11, v0

    .line 26
    :goto_4
    new-instance v6, LFC1;

    invoke-direct/range {v6 .. v11}, LFC1;-><init>(Landroid/text/Spannable;IIII)V

    return-object v6
.end method

.method public final getReactTextViewManagerCallback()LLC1;
    .locals 1

    iget-object v0, p0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->reactTextViewManagerCallback:LLC1;

    return-object v0
.end method

.method public getShadowNodeClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "LYJ0;",
            ">;"
        }
    .end annotation

    const-class v0, LAC1;

    return-object v0
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lsz1;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->onAfterUpdateTransaction(Lsz1;)V

    return-void
.end method

.method public onAfterUpdateTransaction(Lsz1;)V
    .locals 6

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    iget-boolean v0, p1, Lsz1;->z:Z

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p1, Lsz1;->z:Z

    .line 5
    invoke-virtual {p1}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v0

    iget v1, p1, Lsz1;->C:I

    iget v2, p1, Lsz1;->B:I

    iget-object v3, p1, Lsz1;->A:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v4

    const-string v5, "getAssets(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1, v2, v3, v4}, LFB1;->M(Landroid/graphics/Typeface;IILjava/lang/String;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 7
    iget v0, p1, Lsz1;->C:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    .line 8
    iget v0, p1, Lsz1;->B:I

    if-ne v0, v1, :cond_2

    .line 9
    iget-object v0, p1, Lsz1;->A:Ljava/lang/String;

    if-nez v0, :cond_2

    .line 10
    invoke-virtual {p1}, Landroid/widget/TextView;->getFontFeatureSettings()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 11
    :cond_1
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v0

    and-int/lit16 v0, v0, -0x81

    goto :goto_1

    .line 12
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v0

    or-int/lit16 v0, v0, 0x80

    .line 13
    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setPaintFlags(I)V

    .line 14
    :goto_2
    invoke-virtual {p1}, Landroid/widget/TextView;->getInputType()I

    move-result v0

    iget v1, p1, Lsz1;->n:I

    if-eq v0, v1, :cond_3

    .line 15
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v0

    .line 16
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result v1

    .line 17
    iget v2, p1, Lsz1;->n:I

    invoke-virtual {p1, v2}, Lsz1;->setInputType(I)V

    .line 18
    invoke-virtual {p1, v0, v1}, Lsz1;->f(II)V

    :cond_3
    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lsz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->receiveCommand(Lsz1;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, Lsz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->receiveCommand(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lsz1;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LlR;
    .end annotation

    const-string v0, "reactEditText"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    if-eq p2, v0, :cond_2

    const/4 v0, 0x2

    if-eq p2, v0, :cond_1

    const/4 v0, 0x4

    if-eq p2, v0, :cond_0

    return-void

    .line 3
    :cond_0
    const-string p2, "setTextAndSelection"

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->receiveCommand(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    .line 4
    :cond_1
    const-string p2, "blur"

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->receiveCommand(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void

    .line 5
    :cond_2
    const-string p2, "focus"

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->receiveCommand(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lsz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 5

    const-string v0, "reactEditText"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string p3, "focusTextInput"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "setTextAndSelection"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p3, :cond_4

    const/4 p2, 0x0

    .line 7
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    .line 8
    invoke-interface {p3, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v2

    const/4 v3, 0x3

    .line 9
    invoke-interface {p3, v3}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result v3

    if-ne v3, v1, :cond_2

    move v3, v2

    :cond_2
    const/4 v1, 0x1

    .line 10
    invoke-interface {p3, v1}, Lcom/facebook/react/bridge/ReadableArray;->isNull(I)Z

    move-result v4

    if-nez v4, :cond_3

    .line 11
    invoke-interface {p3, v1}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object p3

    .line 12
    invoke-direct {p0, p3, v0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->getReactTextUpdate(Ljava/lang/String;I)LFC1;

    move-result-object p3

    .line 13
    const-string v4, "reactTextUpdate"

    invoke-static {p3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    iput-boolean v1, p1, Lsz1;->i:Z

    .line 15
    invoke-virtual {p1, p3}, Lsz1;->g(LFC1;)V

    .line 16
    iput-boolean p2, p1, Lsz1;->i:Z

    .line 17
    :cond_3
    iget p2, p1, Lsz1;->l:I

    if-lt v0, p2, :cond_6

    .line 18
    invoke-virtual {p1, v2, v3}, Lsz1;->f(II)V

    return-void

    .line 19
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :sswitch_2
    const-string p3, "focus"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    goto :goto_0

    .line 21
    :cond_5
    invoke-virtual {p1}, Lsz1;->i()Z

    return-void

    .line 22
    :sswitch_3
    const-string p3, "blur"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    goto :goto_0

    :sswitch_4
    const-string p3, "blurTextInput"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    :cond_6
    :goto_0
    return-void

    .line 23
    :cond_7
    invoke-virtual {p1}, Lsz1;->d()V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x654a360a -> :sswitch_4
        0x2e3067 -> :sswitch_3
        0x5d154d8 -> :sswitch_2
        0x550e73c4 -> :sswitch_1
        0x64c614a5 -> :sswitch_0
    .end sparse-switch
.end method

.method public final setAcceptDragAndDropTypes(Lsz1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 4
    .annotation runtime LwB1;
        name = "acceptDragAndDropTypes"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lsz1;->setDragAndDropFilter(Ljava/util/List;)V

    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v0}, Lsz1;->setDragAndDropFilter(Ljava/util/List;)V

    return-void
.end method

.method public final setAllowFontScaling(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "allowFontScaling"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setAllowFontScaling(Z)V

    return-void
.end method

.method public final setAutoCapitalize(Lsz1;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 3
    .annotation runtime LwB1;
        name = "autoCapitalize"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "autoCapitalize"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v1, :cond_0

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    move-result p2

    goto :goto_1

    :cond_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    const/16 v2, 0x4000

    if-ne v0, v1, :cond_2

    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "characters"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const/16 p2, 0x1000

    goto :goto_1

    :sswitch_1
    const-string v0, "sentences"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    :cond_2
    :goto_0
    move p2, v2

    goto :goto_1

    :sswitch_2
    const-string v0, "words"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_0

    :cond_3
    const/16 p2, 0x2000

    goto :goto_1

    :sswitch_3
    const-string v0, "none"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p2, 0x0

    :goto_1
    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x7000

    invoke-static {p1, v0, p2}, LzC1;->c(Lsz1;II)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x33af38 -> :sswitch_3
        0x6c11aa9 -> :sswitch_2
        0x1d36f670 -> :sswitch_1
        0x4a3baa6a -> :sswitch_0
    .end sparse-switch
.end method

.method public final setAutoCorrect(Lsz1;Ljava/lang/Boolean;)V
    .locals 2
    .annotation runtime LwB1;
        name = "autoCorrect"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const p2, 0x8000

    goto :goto_0

    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/high16 p2, 0x80000

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x88000

    invoke-static {p1, v0, p2}, LzC1;->c(Lsz1;II)V

    return-void
.end method

.method public final setAutoFocus(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "autoFocus"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setAutoFocus(Z)V

    return-void
.end method

.method public final setBorderColor(Lsz1;ILjava/lang/Integer;)V
    .locals 0
    .annotation runtime LxB1;
        customType = "Color"
        names = {
            "borderColor",
            "borderLeftColor",
            "borderRightColor",
            "borderTopColor",
            "borderBottomColor"
        }
    .end annotation

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LcT0;->b:LQS0;

    invoke-static {p1, p2, p3}, LGa2;->j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V

    return-void
.end method

.method public final setBorderRadius(Lsz1;IF)V
    .locals 2
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderRadius",
            "borderTopLeftRadius",
            "borderTopRightRadius",
            "borderBottomRightRadius",
            "borderBottomLeftRadius"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p3, v1}, LhN0;-><init>(FLiN0;)V

    move-object p3, v0

    :goto_0
    sget-object v0, LDp;->g:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LDp;

    invoke-static {p1, p2, p3}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public final setBorderStyle(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "borderStyle"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    sget-object v0, LGp;->a:LW81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-static {p1, p2}, LGa2;->l0(Landroid/view/View;LGp;)V

    return-void
.end method

.method public final setBorderWidth(Lsz1;IF)V
    .locals 1
    .annotation runtime LxB1;
        defaultFloat = NaNf
        names = {
            "borderWidth",
            "borderLeftWidth",
            "borderRightWidth",
            "borderTopWidth",
            "borderBottomWidth"
        }
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LcT0;->o:Lv10;

    invoke-virtual {v0, p2}, Lv10;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LcT0;

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    invoke-static {p1, p2, p3}, LGa2;->m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V

    return-void
.end method

.method public final setCaretHidden(Lsz1;Z)V
    .locals 2
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "caretHidden"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lsz1;->getStagedInputType()I

    move-result v0

    const/16 v1, 0x20

    if-ne v0, v1, :cond_0

    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-static {v0}, LzC1;->b(LzC1;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    xor-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setCursorVisible(Z)V

    return-void
.end method

.method public final setColor(Lsz1;Ljava/lang/Integer;)V
    .locals 2
    .annotation runtime LwB1;
        customType = "Color"
        name = "color"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "getContext(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p2

    const v0, 0x1010098

    filled-new-array {v0}, [I

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p2

    const-string v0, "obtainStyledAttributes(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    sget-object p2, Lcom/facebook/react/views/textinput/ReactTextInputManager;->TAG:Ljava/lang/String;

    new-instance v0, Ljava/lang/IllegalStateException;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_1
    const-string p1, "null"

    :goto_0
    const-string v1, "Could not get default text color from View Context: "

    invoke-static {v1, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {p2, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method

.method public final setContextMenuHidden(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "contextMenuHidden"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setContextMenuHidden(Z)V

    return-void
.end method

.method public final setCursorColor(Lsz1;Ljava/lang/Integer;)V
    .locals 4
    .annotation runtime LwB1;
        customType = "Color"
        name = "cursorColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/widget/EditText;->getTextCursorDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_8

    if-eqz p2, :cond_0

    new-instance v1, Landroid/graphics/BlendModeColorFilter;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sget-object v1, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    new-instance v2, Landroid/graphics/BlendModeColorFilter;

    invoke-direct {v2, p2, v1}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setTextCursorDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_1
    const/16 v1, 0x1c

    if-ne v0, v1, :cond_2

    goto :goto_3

    :cond_2
    :try_start_0
    const-class v0, Lsz1;

    const-string v1, "mCursorDrawableRes"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v0

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_4
    const/4 v0, 0x0

    :goto_1
    const-string v2, "Required value was null."

    if-eqz v0, :cond_7

    if-eqz p2, :cond_5

    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v0, p2, v3}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :goto_2
    const-class p2, Landroid/widget/TextView;

    const-string v3, "mEditor"

    invoke-virtual {p2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    invoke-virtual {p2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    const-string v2, "mCursorDrawable"

    invoke-virtual {p2, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p2

    invoke-virtual {p2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    filled-new-array {v0, v0}, [Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_8
    :goto_3
    return-void
.end method

.method public final setDisableFullscreenUI(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "disableFullscreenUI"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setDisableFullscreenUI(Z)V

    return-void
.end method

.method public final setEditable(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "editable"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method

.method public final setFontFamily(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontFamily"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setFontFamily(Ljava/lang/String;)V

    return-void
.end method

.method public final setFontSize(Lsz1;F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = 14.0f
        name = "fontSize"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setFontSize(F)V

    return-void
.end method

.method public final setFontStyle(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontStyle"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setFontStyle(Ljava/lang/String;)V

    return-void
.end method

.method public final setFontVariant(Lsz1;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontVariant"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, LFB1;->q0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lsz1;->setFontFeatureSettings(Ljava/lang/String;)V

    return-void
.end method

.method public final setFontWeight(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontWeight"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setFontWeight(Ljava/lang/String;)V

    return-void
.end method

.method public final setImportantForAutofill(Lsz1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "importantForAutofill"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_8

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0xdc1

    if-eq v0, v1, :cond_6

    const v1, 0x1d2e7

    if-eq v0, v1, :cond_4

    const v1, 0x66bccc7d

    if-eq v0, v1, :cond_2

    const v1, 0x6d01d423

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string/jumbo v0, "yesExcludeDescendants"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 p2, 0x4

    goto :goto_1

    :cond_2
    const-string v0, "noExcludeDescendants"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_0

    :cond_3
    const/16 p2, 0x8

    goto :goto_1

    :cond_4
    const-string/jumbo v0, "yes"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    goto :goto_0

    :cond_5
    const/4 p2, 0x1

    goto :goto_1

    :cond_6
    const-string v0, "no"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    goto :goto_0

    :cond_7
    const/4 p2, 0x2

    goto :goto_1

    :cond_8
    :goto_0
    const/4 p2, 0x0

    .line 2
    :goto_1
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setImportantForAutofill(Lsz1;I)V

    return-void
.end method

.method public final setIncludeFontPadding(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "includeFontPadding"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    return-void
.end method

.method public final setInlineImageLeft(Lsz1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "inlineImageLeft"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p2}, LRH1;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result p2

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0, v0, v0}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(IIII)V

    return-void
.end method

.method public final setInlineImagePadding(Lsz1;I)V
    .locals 1
    .annotation runtime LwB1;
        name = "inlineImagePadding"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    return-void
.end method

.method public final setKeyboardType(Lsz1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "keyboardType"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "numeric"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 p2, 0x3002

    goto :goto_0

    :cond_0
    const-string v0, "number-pad"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p2, 0x2

    goto :goto_0

    :cond_1
    const-string v0, "decimal-pad"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 p2, 0x2002

    goto :goto_0

    :cond_2
    const-string v0, "email-address"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object p2, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-static {p2}, LzC1;->b(LzC1;)Z

    move-result p2

    if-eqz p2, :cond_3

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setCursorVisible(Z)V

    :cond_3
    const/16 p2, 0x21

    goto :goto_0

    :cond_4
    const-string v0, "phone-pad"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 p2, 0x3

    goto :goto_0

    :cond_5
    const-string v0, "visible-password"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/16 p2, 0x90

    goto :goto_0

    :cond_6
    const-string v0, "url"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_7

    const/16 p2, 0x10

    goto :goto_0

    :cond_7
    const/4 p2, 0x1

    :goto_0
    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0xf

    invoke-static {p1, v1, p2}, LzC1;->c(Lsz1;II)V

    invoke-static {v0, p1}, LzC1;->a(LzC1;Lsz1;)V

    return-void
.end method

.method public final setLetterSpacing(Lsz1;F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "letterSpacing"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setLetterSpacingPt(F)V

    return-void
.end method

.method public final setLineHeight(Lsz1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "lineHeight"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setLineHeight(I)V

    return-void
.end method

.method public final setMaxFontSizeMultiplier(Lsz1;F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = NaNf
        name = "maxFontSizeMultiplier"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setMaxFontSizeMultiplier(F)V

    return-void
.end method

.method public final setMaxLength(Lsz1;Ljava/lang/Integer;)V
    .locals 7
    .annotation runtime LwB1;
        name = "maxLength"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/widget/TextView;->getFilters()[Landroid/text/InputFilter;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/views/textinput/ReactTextInputManager;->EMPTY_FILTERS:[Landroid/text/InputFilter;

    const/4 v2, 0x0

    if-nez p2, :cond_4

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    array-length p2, v0

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    new-instance p2, Ljava/util/LinkedList;

    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/text/InputFilter;

    instance-of v4, v3, Landroid/text/InputFilter$LengthFilter;

    if-nez v4, :cond_1

    invoke-virtual {p2, v3}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    new-array v0, v2, [Landroid/text/InputFilter;

    invoke-virtual {p2, v0}, Ljava/util/LinkedList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    move-object v0, p2

    check-cast v0, [Landroid/text/InputFilter;

    goto :goto_3

    :cond_3
    :goto_1
    move-object v0, v1

    goto :goto_3

    :cond_4
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    array-length v1, v0

    const/4 v3, 0x1

    if-nez v1, :cond_5

    new-array v0, v3, [Landroid/text/InputFilter;

    new-instance v1, Landroid/text/InputFilter$LengthFilter;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-direct {v1, p2}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    aput-object v1, v0, v2

    goto :goto_3

    :cond_5
    array-length v1, v0

    move v4, v2

    move v5, v4

    :goto_2
    if-ge v4, v1, :cond_7

    aget-object v6, v0, v4

    instance-of v6, v6, Landroid/text/InputFilter$LengthFilter;

    if-eqz v6, :cond_6

    new-instance v5, Landroid/text/InputFilter$LengthFilter;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-direct {v5, v6}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    aput-object v5, v0, v4

    move v5, v3

    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_7
    if-nez v5, :cond_8

    array-length v1, v0

    add-int/2addr v1, v3

    new-array v1, v1, [Landroid/text/InputFilter;

    array-length v3, v0

    invoke-static {v0, v2, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v2, v0

    new-instance v3, Landroid/text/InputFilter$LengthFilter;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-direct {v3, p2}, Landroid/text/InputFilter$LengthFilter;-><init>(I)V

    aput-object v3, v0, v2

    goto :goto_1

    :cond_8
    :goto_3
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    return-void
.end method

.method public final setMultiline(Lsz1;Z)V
    .locals 4
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "multiline"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    const/high16 v1, 0x20000

    const/4 v2, 0x0

    if-eqz p2, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v3, v1}, LzC1;->c(Lsz1;II)V

    return-void
.end method

.method public final setNumLines(Lsz1;I)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = 0x1
        name = "numberOfLines"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setLines(I)V

    return-void
.end method

.method public final setOnContentSizeChange(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "onContentSizeChange"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    new-instance p2, LuC1;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LuC1;-><init>(Lsz1;I)V

    invoke-virtual {p1, p2}, Lsz1;->setContentSizeWatcher(LeF;)V

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lsz1;->setContentSizeWatcher(LeF;)V

    return-void
.end method

.method public final setOnKeyPress(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "onKeyPress"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setOnKeyPress(Z)V

    return-void
.end method

.method public final setOnScroll(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "onScroll"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    new-instance p2, LuC1;

    const/4 v0, 0x1

    invoke-direct {p2, p1, v0}, LuC1;-><init>(Lsz1;I)V

    invoke-virtual {p1, p2}, Lsz1;->setScrollWatcher(LIN1;)V

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lsz1;->setScrollWatcher(LIN1;)V

    return-void
.end method

.method public final setOnSelectionChange(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "onSelectionChange"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    new-instance p2, LuC1;

    const/4 v0, 0x2

    invoke-direct {p2, p1, v0}, LuC1;-><init>(Lsz1;I)V

    invoke-virtual {p1, p2}, Lsz1;->setSelectionWatcher$ReactAndroid_release(LIP1;)V

    return-void

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lsz1;->setSelectionWatcher$ReactAndroid_release(LIP1;)V

    return-void
.end method

.method public final setOverflow(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "overflow"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setOverflow(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setPadding(Landroid/view/View;IIII)V
    .locals 0

    .line 1
    check-cast p1, Lsz1;

    invoke-virtual/range {p0 .. p5}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setPadding(Lsz1;IIII)V

    return-void
.end method

.method public setPadding(Lsz1;IIII)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/View;->setPadding(IIII)V

    return-void
.end method

.method public final setPlaceholder(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "placeholder"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setPlaceholder(Ljava/lang/String;)V

    return-void
.end method

.method public final setPlaceholderTextColor(Lsz1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "placeholderTextColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "getContext(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p2

    const v0, 0x101009a

    filled-new-array {v0}, [I

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p2

    const-string v0, "obtainStyledAttributes(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHintTextColor(Landroid/content/res/ColorStateList;)V

    return-void

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHintTextColor(I)V

    return-void
.end method

.method public final setReactTextViewManagerCallback(LLC1;)V
    .locals 0

    iput-object p1, p0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->reactTextViewManagerCallback:LLC1;

    return-void
.end method

.method public final setReturnKeyLabel(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "returnKeyLabel"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x670

    invoke-virtual {p1, p2, v0}, Landroid/widget/TextView;->setImeActionLabel(Ljava/lang/CharSequence;I)V

    return-void
.end method

.method public final setReturnKeyType(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "returnKeyType"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setReturnKeyType(Ljava/lang/String;)V

    return-void
.end method

.method public final setSecureTextEntry(Lsz1;Z)V
    .locals 2
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "secureTextEntry"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->Companion:LzC1;

    if-eqz p2, :cond_0

    const/16 p2, 0x80

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x90

    invoke-static {p1, v1, p2}, LzC1;->c(Lsz1;II)V

    invoke-static {v0, p1}, LzC1;->a(LzC1;Lsz1;)V

    return-void
.end method

.method public final setSelectTextOnFocus(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = false
        name = "selectTextOnFocus"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setSelectTextOnFocus(Z)V

    return-void
.end method

.method public final setSelectionColor(Lsz1;Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "selectionColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "getContext(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ls81;->D(Landroid/content/Context;)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHighlightColor(I)V

    return-void

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHighlightColor(I)V

    return-void
.end method

.method public final setSelectionHandleColor(Lsz1;Ljava/lang/Integer;)V
    .locals 9
    .annotation runtime LwB1;
        customType = "Color"
        name = "selectionHandleColor"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/4 v2, 0x0

    const-string v3, "Required value was null."

    if-lt v0, v1, :cond_7

    invoke-virtual {p1}, Landroid/widget/EditText;->getTextSelectHandle()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_6

    invoke-virtual {p1}, Landroid/widget/EditText;->getTextSelectHandleLeft()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_5

    invoke-virtual {p1}, Landroid/widget/EditText;->getTextSelectHandleRight()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    :cond_2
    if-eqz v2, :cond_4

    if-eqz p2, :cond_3

    new-instance v3, Landroid/graphics/BlendModeColorFilter;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sget-object v3, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    new-instance v4, Landroid/graphics/BlendModeColorFilter;

    invoke-direct {v4, p2, v3}, Landroid/graphics/BlendModeColorFilter;-><init>(ILandroid/graphics/BlendMode;)V

    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    invoke-virtual {v1, v4}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    invoke-virtual {v2, v4}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :goto_2
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setTextSelectHandle(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->setTextSelectHandleLeft(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p1, v2}, Landroid/widget/EditText;->setTextSelectHandleRight(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    const/16 v1, 0x1c

    if-ne v0, v1, :cond_8

    goto/16 :goto_7

    :cond_8
    sget-object v0, Lcom/facebook/react/views/textinput/ReactTextInputManager;->DRAWABLE_HANDLE_RESOURCES:[Ljava/lang/String;

    array-length v0, v0

    const/4 v1, 0x0

    :goto_3
    if-ge v1, v0, :cond_e

    :try_start_0
    const-class v4, Lsz1;

    sget-object v5, Lcom/facebook/react/views/textinput/ReactTextInputManager;->DRAWABLE_HANDLE_RESOURCES:[Ljava/lang/String;

    aget-object v5, v5, v1

    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v4, p1}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v4

    if-nez v4, :cond_9

    goto :goto_7

    :cond_9
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    goto :goto_4

    :cond_a
    move-object v4, v2

    :goto_4
    if-eqz v4, :cond_d

    if-eqz p2, :cond_b

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    sget-object v7, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v4, v6, v7}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    goto :goto_5

    :cond_b
    invoke-virtual {v4}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    :goto_5
    const-class v6, Landroid/widget/TextView;

    const-string v7, "mEditor"

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v6, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_c

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    sget-object v8, Lcom/facebook/react/views/textinput/ReactTextInputManager;->DRAWABLE_HANDLE_FIELDS:[Ljava/lang/String;

    aget-object v8, v8, v1

    invoke-virtual {v7, v8}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    invoke-virtual {v7, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v7, v6, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_6

    :cond_c
    new-instance v4, Ljava/lang/IllegalStateException;

    invoke-direct {v4, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v4

    :cond_d
    new-instance v4, Ljava/lang/IllegalStateException;

    invoke-direct {v4, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v4
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_e
    :goto_7
    return-void
.end method

.method public final setSubmitBehavior(Lsz1;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "submitBehavior"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lsz1;->setSubmitBehavior(Ljava/lang/String;)V

    return-void
.end method

.method public final setTextAlign(Lsz1;Ljava/lang/String;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation runtime LwB1;
        name = "textAlign"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "justify"

    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setJustificationMode(I)V

    invoke-virtual {p1, v1}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setJustificationMode(I)V

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "right"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p2, 0x5

    invoke-virtual {p1, p2}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    :sswitch_1
    const-string v2, "left"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v1}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    :sswitch_2
    const-string v1, "auto"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :sswitch_3
    const-string v1, "center"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :goto_0
    const-string v1, "Invalid textAlign: "

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "ReactNative"

    invoke-static {v1, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    :cond_3
    invoke-virtual {p1, v2}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    :cond_4
    invoke-virtual {p1, v0}, Lsz1;->setGravityHorizontal$ReactAndroid_release(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x514d33ab -> :sswitch_3
        0x2dddaf -> :sswitch_2
        0x32a007 -> :sswitch_1
        0x677c21c -> :sswitch_0
    .end sparse-switch
.end method

.method public final setTextAlignVertical(Lsz1;Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "textAlignVertical"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "auto"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :sswitch_1
    const-string v1, "top"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/16 p2, 0x30

    invoke-virtual {p1, p2}, Lsz1;->setGravityVertical$ReactAndroid_release(I)V

    return-void

    :sswitch_2
    const-string v1, "center"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/16 p2, 0x10

    invoke-virtual {p1, p2}, Lsz1;->setGravityVertical$ReactAndroid_release(I)V

    return-void

    :sswitch_3
    const-string v1, "bottom"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :goto_0
    const-string v1, "Invalid textAlignVertical: "

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "ReactNative"

    invoke-static {v1, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lsz1;->setGravityVertical$ReactAndroid_release(I)V

    return-void

    :cond_2
    const/16 p2, 0x50

    invoke-virtual {p1, p2}, Lsz1;->setGravityVertical$ReactAndroid_release(I)V

    return-void

    :cond_3
    invoke-virtual {p1, v0}, Lsz1;->setGravityVertical$ReactAndroid_release(I)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x527265d5 -> :sswitch_3
        -0x514d33ab -> :sswitch_2
        0x1c155 -> :sswitch_1
        0x2dddaf -> :sswitch_0
    .end sparse-switch
.end method

.method public final setTextContentType(Lsz1;Ljava/lang/String;)V
    .locals 3
    .annotation runtime LwB1;
        name = "autoComplete"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    if-nez p2, :cond_0

    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setImportantForAutofill(Lsz1;I)V

    return-void

    :cond_0
    const-string v1, "off"

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setImportantForAutofill(Lsz1;I)V

    return-void

    :cond_1
    sget-object v1, Lcom/facebook/react/views/textinput/ReactTextInputManager;->REACT_PROPS_AUTOFILL_HINTS_MAP:Ljava/util/Map;

    invoke-interface {v1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {v1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_2

    const/4 v1, 0x0

    aput-object p2, v0, v1

    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setAutofillHints(Lsz1;[Ljava/lang/String;)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    const-string v1, "Invalid autoComplete: "

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "ReactNative"

    invoke-static {v1, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->setImportantForAutofill(Lsz1;I)V

    return-void
.end method

.method public final setTextDecorationLine(Lsz1;Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "textDecorationLine"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v0

    and-int/lit8 v0, v0, -0x19

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setPaintFlags(I)V

    if-nez p2, :cond_0

    goto/16 :goto_5

    :cond_0
    const-string v0, " "

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v1}, Lx12;->V0(I)V

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    goto :goto_0

    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    move v3, v1

    :cond_2
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v4

    invoke-virtual {p2, v3, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v3

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p2, v3, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p2, v2

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p2, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    check-cast p2, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/util/ListIterator;->nextIndex()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p2, v0}, Ltz;->p1(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p2

    goto :goto_2

    :cond_4
    sget-object p2, Ls00;->a:Ls00;

    :goto_2
    check-cast p2, Ljava/util/Collection;

    new-array v0, v1, [Ljava/lang/String;

    invoke-interface {p2, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    array-length v0, p2

    :goto_3
    if-ge v1, v0, :cond_7

    aget-object v2, p2, v1

    const-string v3, "underline"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v2

    or-int/lit8 v2, v2, 0x8

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setPaintFlags(I)V

    goto :goto_4

    :cond_5
    const-string v3, "line-through"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {p1}, Landroid/widget/TextView;->getPaintFlags()I

    move-result v2

    or-int/lit8 v2, v2, 0x10

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setPaintFlags(I)V

    :cond_6
    :goto_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_7
    :goto_5
    return-void
.end method

.method public final setUnderlineColor(Lsz1;Ljava/lang/Integer;)V
    .locals 3
    .annotation runtime LwB1;
        customType = "Color"
        name = "underlineColorAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    if-eqz v0, :cond_2

    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    const-string v0, "Required value was null."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v0

    sget-object v1, Lcom/facebook/react/views/textinput/ReactTextInputManager;->TAG:Ljava/lang/String;

    const-string v2, "NullPointerException when setting underlineColorAndroid for TextInput"

    invoke-static {v1, v2, v0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    if-nez p2, :cond_3

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->clearColorFilter()V

    goto :goto_1

    :cond_3
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {p1, p2, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_1
    return-void
.end method

.method public final showKeyboardOnFocus(Lsz1;Z)V
    .locals 1
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "showSoftInputOnFocus"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setShowSoftInputOnFocus(Z)V

    return-void
.end method

.method public bridge synthetic updateExtraData(Landroid/view/View;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lsz1;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->updateExtraData(Lsz1;Ljava/lang/Object;)V

    return-void
.end method

.method public updateExtraData(Lsz1;Ljava/lang/Object;)V
    .locals 6

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extraData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, LFC1;

    if-eqz v0, :cond_9

    .line 3
    check-cast p2, LFC1;

    iget-object v0, p2, LFC1;->a:Landroid/text/Spannable;

    .line 4
    iget v1, p2, LFC1;->d:F

    float-to-int v1, v1

    .line 5
    iget v2, p2, LFC1;->e:F

    float-to-int v2, v2

    .line 6
    iget v3, p2, LFC1;->f:F

    float-to-int v3, v3

    .line 7
    iget v4, p2, LFC1;->g:F

    float-to-int v4, v4

    const/4 v5, -0x1

    if-ne v1, v5, :cond_0

    if-ne v2, v5, :cond_0

    if-ne v3, v5, :cond_0

    if-eq v4, v5, :cond_5

    :cond_0
    if-eq v1, v5, :cond_1

    goto :goto_0

    .line 8
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    :goto_0
    if-eq v2, v5, :cond_2

    goto :goto_1

    .line 9
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    :goto_1
    if-eq v3, v5, :cond_3

    goto :goto_2

    .line 10
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v3

    :goto_2
    if-eq v4, v5, :cond_4

    goto :goto_3

    .line 11
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    .line 12
    :goto_3
    invoke-virtual {p1, v1, v2, v3, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 13
    :cond_5
    iget-boolean v1, p2, LFC1;->c:Z

    if-eqz v1, :cond_6

    .line 14
    sget v1, LH82;->a:I

    invoke-static {v0, p1}, LH02;->N(Landroid/text/Spannable;Landroid/widget/TextView;)V

    .line 15
    :cond_6
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v1

    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    move-result v2

    if-ne v1, v2, :cond_8

    .line 16
    invoke-virtual {p1}, Lsf;->getText()Landroid/text/Editable;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    goto :goto_4

    :cond_7
    const/4 v1, 0x0

    .line 17
    :goto_4
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionStart()I

    move-result v2

    sub-int/2addr v1, v2

    .line 18
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    sub-int v5, v0, v1

    :cond_8
    move v0, v5

    .line 19
    invoke-virtual {p1, p2}, Lsz1;->g(LFC1;)V

    .line 20
    iget p2, p2, LFC1;->b:I

    .line 21
    iget v1, p1, Lsz1;->l:I

    if-lt p2, v1, :cond_9

    .line 22
    invoke-virtual {p1, v5, v0}, Lsz1;->f(II)V

    :cond_9
    return-void
.end method

.method public bridge synthetic updateState(Landroid/view/View;LiC1;Lt02;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lsz1;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->updateState(Lsz1;LiC1;Lt02;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public updateState(Lsz1;LiC1;Lt02;)Ljava/lang/Object;
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "props"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stateWrapper"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lsz1;->O:Landroid/text/method/QwertyKeyListener;

    .line 3
    invoke-virtual {p1}, Lsz1;->getStateWrapper()Lt02;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 5
    :cond_0
    invoke-virtual {p1, p3}, Lsz1;->setStateWrapper(Lt02;)V

    .line 6
    invoke-interface {p3}, Lt02;->getStateDataMapBuffer()Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;

    move-result-object p3

    if-eqz p3, :cond_1

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/textinput/ReactTextInputManager;->getReactTextUpdate(Lsz1;LiC1;LCV0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method
