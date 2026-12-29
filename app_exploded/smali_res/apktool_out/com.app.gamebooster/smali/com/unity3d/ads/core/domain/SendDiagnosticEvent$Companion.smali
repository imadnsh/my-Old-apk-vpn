.class public final Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion$NoScopeCoroutineScope;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\u0008\u009f\u0001\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u00ac\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0012R\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u0012R\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u0012R\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\u0012R\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u0012R\u0014\u0010$\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008$\u0010\u0012R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u0012R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u0012R\u0014\u0010\'\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u0012R\u0014\u0010(\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008(\u0010\u0012R\u0014\u0010)\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008)\u0010\u0012R\u0014\u0010*\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008*\u0010\u0012R\u0014\u0010+\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008+\u0010\u0012R\u0014\u0010,\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008,\u0010\u0012R\u0014\u0010-\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008-\u0010\u0012R\u0014\u0010.\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008.\u0010\u0012R\u0014\u0010/\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008/\u0010\u0012R\u0014\u00100\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00080\u0010\u0012R\u0014\u00101\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00081\u0010\u0012R\u0014\u00102\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00082\u0010\u0012R\u0014\u00103\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00083\u0010\u0012R\u0014\u00104\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00084\u0010\u0012R\u0014\u00105\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00085\u0010\u0012R\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00086\u0010\u0012R\u0014\u00107\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00087\u0010\u0012R\u0014\u00108\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00088\u0010\u0012R\u0014\u00109\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u00089\u0010\u0012R\u0014\u0010:\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008:\u0010\u0012R\u0014\u0010;\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008;\u0010\u0012R\u0014\u0010<\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008<\u0010\u0012R\u0014\u0010=\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008=\u0010\u0012R\u0014\u0010>\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008>\u0010\u0012R\u0014\u0010?\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008?\u0010\u0012R\u0014\u0010@\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008@\u0010\u0012R\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008A\u0010\u0012R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008B\u0010\u0012R\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008C\u0010\u0012R\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008D\u0010\u0012R\u0014\u0010E\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008E\u0010\u0012R\u0014\u0010F\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008F\u0010\u0012R\u0014\u0010G\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008G\u0010\u0012R\u0014\u0010H\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008H\u0010\u0012R\u0014\u0010I\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008I\u0010\u0012R\u0014\u0010J\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008J\u0010\u0012R\u0014\u0010K\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008K\u0010\u0012R\u0014\u0010L\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008L\u0010\u0012R\u0014\u0010M\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008M\u0010\u0012R\u0014\u0010N\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008N\u0010\u0012R\u0014\u0010O\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008O\u0010\u0012R\u0014\u0010P\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008P\u0010\u0012R\u0014\u0010Q\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008Q\u0010\u0012R\u0014\u0010R\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008R\u0010\u0012R\u0014\u0010S\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008S\u0010\u0012R\u0014\u0010T\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008T\u0010\u0012R\u0014\u0010U\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008U\u0010\u0012R\u0014\u0010V\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008V\u0010\u0012R\u0014\u0010W\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008W\u0010\u0012R\u0014\u0010X\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008X\u0010\u0012R\u0014\u0010Y\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008Y\u0010\u0012R\u0014\u0010Z\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008Z\u0010\u0012R\u0014\u0010[\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008[\u0010\u0012R\u0014\u0010\\\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\\\u0010\u0012R\u0014\u0010]\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008]\u0010\u0012R\u0014\u0010^\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008^\u0010\u0012R\u0014\u0010_\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008_\u0010\u0012R\u0014\u0010`\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008`\u0010\u0012R\u0014\u0010a\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008a\u0010\u0012R\u0014\u0010b\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008b\u0010\u0012R\u0014\u0010c\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008c\u0010\u0012R\u0014\u0010d\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008d\u0010\u0012R\u0014\u0010e\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008e\u0010\u0012R\u0014\u0010f\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008f\u0010\u0012R\u0014\u0010g\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008g\u0010\u0012R\u0014\u0010h\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008h\u0010\u0012R\u0014\u0010i\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008i\u0010\u0012R\u0014\u0010j\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008j\u0010\u0012R\u0014\u0010k\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008k\u0010\u0012R\u0014\u0010l\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008l\u0010\u0012R\u0014\u0010m\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008m\u0010\u0012R\u0014\u0010n\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008n\u0010\u0012R\u0014\u0010o\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008o\u0010\u0012R\u0014\u0010p\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008p\u0010\u0012R\u0014\u0010q\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008q\u0010\u0012R\u0014\u0010r\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008r\u0010\u0012R\u0014\u0010s\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008s\u0010\u0012R\u0014\u0010t\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008t\u0010\u0012R\u0014\u0010u\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008u\u0010\u0012R\u0014\u0010v\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008v\u0010\u0012R\u0014\u0010w\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008w\u0010\u0012R\u0014\u0010x\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008x\u0010\u0012R\u0014\u0010y\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008y\u0010\u0012R\u0014\u0010z\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008z\u0010\u0012R\u0014\u0010{\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008{\u0010\u0012R\u0014\u0010|\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008|\u0010\u0012R\u0014\u0010}\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008}\u0010\u0012R\u0014\u0010~\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u0012R\u0014\u0010\u007f\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u007f\u0010\u0012R\u0016\u0010\u0080\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0080\u0001\u0010\u0012R\u0016\u0010\u0081\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010\u0012R\u0016\u0010\u0082\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0082\u0001\u0010\u0012R\u0016\u0010\u0083\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0083\u0001\u0010\u0012R\u0016\u0010\u0084\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0084\u0001\u0010\u0012R\u0016\u0010\u0085\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0085\u0001\u0010\u0012R\u0016\u0010\u0086\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0086\u0001\u0010\u0012R\u0016\u0010\u0087\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0087\u0001\u0010\u0012R\u0016\u0010\u0088\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0088\u0001\u0010\u0012R\u0016\u0010\u0089\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0089\u0001\u0010\u0012R\u0016\u0010\u008a\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008a\u0001\u0010\u0012R\u0016\u0010\u008b\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008b\u0001\u0010\u0012R\u0016\u0010\u008c\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008c\u0001\u0010\u0012R\u0016\u0010\u008d\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008d\u0001\u0010\u0012R\u0016\u0010\u008e\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008e\u0001\u0010\u0012R\u0016\u0010\u008f\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u008f\u0001\u0010\u0012R\u0016\u0010\u0090\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0090\u0001\u0010\u0012R\u0016\u0010\u0091\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0091\u0001\u0010\u0012R\u0016\u0010\u0092\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0092\u0001\u0010\u0012R\u0016\u0010\u0093\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0093\u0001\u0010\u0012R\u0016\u0010\u0094\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0094\u0001\u0010\u0012R\u0016\u0010\u0095\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0095\u0001\u0010\u0012R\u0016\u0010\u0096\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0096\u0001\u0010\u0012R\u0016\u0010\u0097\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0097\u0001\u0010\u0012R\u0016\u0010\u0098\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0098\u0001\u0010\u0012R\u0016\u0010\u0099\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u0099\u0001\u0010\u0012R\u0016\u0010\u009a\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009a\u0001\u0010\u0012R\u0016\u0010\u009b\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009b\u0001\u0010\u0012R\u0016\u0010\u009c\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009c\u0001\u0010\u0012R\u0016\u0010\u009d\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009d\u0001\u0010\u0012R\u0016\u0010\u009e\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009e\u0001\u0010\u0012R\u0016\u0010\u009f\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u009f\u0001\u0010\u0012R\u0016\u0010\u00a0\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a0\u0001\u0010\u0012R\u0016\u0010\u00a1\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a1\u0001\u0010\u0012R\u0016\u0010\u00a2\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a2\u0001\u0010\u0012R\u0016\u0010\u00a3\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a3\u0001\u0010\u0012R\u0016\u0010\u00a4\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a4\u0001\u0010\u0012R\u0016\u0010\u00a5\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a5\u0001\u0010\u0012R\u0016\u0010\u00a6\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a6\u0001\u0010\u0012R\u0016\u0010\u00a7\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a7\u0001\u0010\u0012R\u0016\u0010\u00a8\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a8\u0001\u0010\u0012R\u0016\u0010\u00a9\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00a9\u0001\u0010\u0012R\u0016\u0010\u00aa\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00aa\u0001\u0010\u0012R\u0016\u0010\u00ab\u0001\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0007\n\u0005\u0008\u00ab\u0001\u0010\u0012\u00a8\u0006\u00ad\u0001"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;",
        "",
        "<init>",
        "()V",
        "Lus;",
        "opportunityId",
        "",
        "placement",
        "",
        "isHeaderBidding",
        "Lcom/unity3d/ads/UnityAdsLoadOptions;",
        "loadOptions",
        "LjT;",
        "adType",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "getTmpAdObjectForEventSending",
        "(Lus;Ljava/lang/String;ZLcom/unity3d/ads/UnityAdsLoadOptions;LjT;)Lcom/unity3d/ads/core/data/model/AdObject;",
        "INIT_MISSED_NATIVE_PARSING",
        "Ljava/lang/String;",
        "INIT_GAME_ID_CHANGED",
        "INIT_GAME_ID_SAME",
        "INIT_TEST_MODE_CHANGED",
        "INIT_TEST_MODE_SAME",
        "INIT_DI_RESOLUTION_TIME",
        "INIT_PAYLOAD_BUILD_TIME",
        "INIT_TOTAL_TIME",
        "STATIC_DEVICE_INFO_BUILD_TIME",
        "WARM_NON_INIT_SIGNALS_SUCCESS_TIME",
        "WARM_NON_INIT_SIGNALS_FAILURE_TIME",
        "ASSET_CACHE_SUCCESS_TIME",
        "ASSET_CACHE_FAILURE_TIME",
        "AD_REFRESH_OUTCOME",
        "DEFERRED_WEBVIEW_BUILD_SUCCESS_TIME",
        "DEFERRED_WEBVIEW_BUILD_FAILURE_TIME",
        "WEBVIEW_LESS",
        "LOAD_CONFIG_SUCCESS_TIME",
        "LOAD_CONFIG_FAILURE_TIME",
        "COHERENCE_INIT_TIME",
        "COHERENCE_GET_COMMON_ATTRIBUTES_TIME",
        "COHERENCE_WARM_WASM_TIME",
        "COHERENCE_EXECUTE_WASM_TIME",
        "SHOW_ACTIVITY_MISMATCH",
        "SHOW_CURRENT_ACTIVITY_NULL",
        "SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY",
        "SHOW_AD_VIEWER_FULLSCREEN",
        "SHOW_CANCEL_TIMEOUT",
        "SHOW_IS_FILE_CACHED_SUCCESS",
        "SHOW_IS_FILE_CACHED_FAILURE",
        "SHOW_ACTIVITY_NOT_AVAILABLE",
        "SHOW_DISPLAY_EXTERNAL_DESTROY",
        "SHOW_DISPLAY_RECOVERY_ATTEMPT",
        "SHOW_DISPLAY_RECOVERY_SUCCESS",
        "SHOW_DISPLAY_RECOVERY_FAILURE",
        "BANNER_DESTROYED",
        "NETWORK_FAILURE",
        "NETWORK_PARSE",
        "WEBVIEW_PROBE_TIME",
        "WEBVIEW_PROBE_FAILURE",
        "WEBVIEW_ERROR",
        "AD_PLAYER_RECOVERY_SUCCESS_TIME",
        "AD_PLAYER_RECOVERY_FAILURE_TIME",
        "WEBVIEW_INVOCATION_ERROR",
        "SYSTEM_CRONET_SUCCESS",
        "SYSTEM_CRONET_FAILURE",
        "SYSTEM_CRONET_ENGINE_ERROR",
        "SYSTEM_CRONET_INSTALL_ERROR",
        "SYSTEM_CRONET_TIMEOUT",
        "SYSTEM_CRONET_FALLBACK_AVAILABLE",
        "WORKMANAGER_FALLBACK",
        "REASON",
        "AVAILABLE",
        "REASON_DEBUG",
        "RECOVER",
        "REASON_CODE",
        "COROUTINE_NAME",
        "IMPRESSION_OPPORTUNITY_ID",
        "WEBVIEW_URL",
        "WEBVIEW_ERROR_CODE",
        "WEBVIEW_INVOCATION",
        "OPERATION",
        "RETRIES",
        "PROTOCOL",
        "NETWORK_CLIENT",
        "SYNC",
        "STATE",
        "COMPLETE_STATE",
        "SAME_SESSION",
        "APP_ACTIVE",
        "CACHE_SOURCE",
        "SIZE_KB",
        "URL",
        "AWAITED_INIT",
        "TOKEN_TYPE",
        "TOKEN_WAIT",
        "TIMEOUT_SOURCE",
        "GAME_ID",
        "PREVIOUS_GAME_ID",
        "TEST_MODE",
        "PREVIOUS_TEST_MODE",
        "IS_RETRY",
        "KOTLIN_VERSION",
        "NEW_API",
        "MODULE_NAME",
        "MODULE_COUNT",
        "MODULES_INIT_ENABLED",
        "MEDIATION_PROVIDER",
        "MEDIATION_VERSION",
        "MEDIATION_ADAPTER_VERSION",
        "BRIDGE_SEND_EVENT_FAILED",
        "OM_ACTIVATE_STARTED",
        "OM_ACTIVATE_FAILURE",
        "OM_ACTIVATE_SUCCESS",
        "OM_SESSION_START_SUCCESS",
        "OM_SESSION_START_FAILURE",
        "OM_SESSION_FINISH_SUCCESS",
        "OM_SESSION_FINISH_FAILURE",
        "OM_IMPRESSION_OCCURRED_SUCCESS",
        "OM_IMPRESSION_OCCURRED_FAILURE",
        "SOURCE",
        "SOURCE_PUBLIC_API",
        "SOURCE_LOAD_API",
        "SOURCE_GET_TOKEN_API",
        "SOURCE_INIT_API",
        "SOURCE_SHOW_API",
        "REASON_UNKNOWN",
        "REASON_TIMEOUT",
        "REASON_TIMEOUT_INITIALIZATION",
        "REASON_NO_FILL",
        "REASON_NETWORK",
        "REASON_GATEWAY",
        "REASON_INVALID_GAME_ID",
        "REASON_CONTEXT_NULL",
        "REASON_ALREADY_SHOWING",
        "REASON_NOT_INITIALIZED",
        "REASON_PLACEMENT_NULL",
        "REASON_PLACEMENT_NOT_LOADED",
        "REASON_OPPORTUNITY_ID",
        "REASON_OPPORTUNITY_USED",
        "REASON_AD_MARKUP_PARSE",
        "REASON_UNCAUGHT_EXCEPTION",
        "REASON_ASSET_CACHE",
        "REASON_NO_WEBVIEW_ENTRY_POINT",
        "REASON_INVALID_ENTRY_POINT",
        "REASON_WEBVIEW_ASSETS_CACHE",
        "REASON_AD_VIEWER",
        "REASON_AD_OBJECT_NOT_FOUND",
        "REASON_AD_OBJECT_EXPIRED",
        "REASON_AD_PLAYER_SCOPE",
        "REASON_AD_PLAYER_RECOVERY_FAILED",
        "REASON_PLACEMENT_VALIDATION",
        "REASON_OM_NOT_ACTIVE",
        "REASON_OM_ALREADY_ACTIVE",
        "REASON_OM_SESSION_NOT_FOUND",
        "REASON_OM_SESSION_ALREADY_EXISTS",
        "REASON_OM_CREATIVE_TYPE_NULL",
        "REASON_OM_CREATIVE_TYPE_INVALID",
        "REASON_LISTENER_NULL",
        "REASON_PROTOBUF_PARSING",
        "REASON_FOREGROUND_TIMEOUT",
        "REASON_CONFIRM_TIMEOUT",
        "REASON_BACKGROUND_AGE_EXCEEDED",
        "REASON_TASK_REMOVED",
        "REASON_HOST_MISMATCH",
        "REASON_WEBVIEW_RENDER_PROCESS_GONE",
        "REASON_NO_CONFIG",
        "REASON_FAILED",
        "ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT",
        "NULL_DIAGNOSTIC_EVENT",
        "WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL",
        "INSTALL_REFERRAL_FETCH_COMPLETED",
        "INSTALL_REFERRAL_FETCH_TIMED_OUT",
        "INSTALL_REFERRAL_FETCH_FAILED",
        "NoScopeCoroutineScope",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic $$INSTANCE:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;

.field public static final AD_PLAYER_RECOVERY_FAILURE_TIME:Ljava/lang/String; = "native_ad_player_recovery_failure_time"

.field public static final AD_PLAYER_RECOVERY_SUCCESS_TIME:Ljava/lang/String; = "native_ad_player_recovery_success_time"

.field public static final AD_REFRESH_OUTCOME:Ljava/lang/String; = "native_ad_refresh_outcome"

.field public static final APP_ACTIVE:Ljava/lang/String; = "app_active"

.field public static final ASSET_CACHE_FAILURE_TIME:Ljava/lang/String; = "native_asset_cache_failure_time"

.field public static final ASSET_CACHE_SUCCESS_TIME:Ljava/lang/String; = "native_asset_cache_success_time"

.field public static final ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT:Ljava/lang/String; = "attempt_insert_null_diagnostic_event"

.field public static final AVAILABLE:Ljava/lang/String; = "available"

.field public static final AWAITED_INIT:Ljava/lang/String; = "awaited_init"

.field public static final BANNER_DESTROYED:Ljava/lang/String; = "native_banner_destroyed"

.field public static final BRIDGE_SEND_EVENT_FAILED:Ljava/lang/String; = "bridge_send_event_failed"

.field public static final CACHE_SOURCE:Ljava/lang/String; = "cache_source"

.field public static final COHERENCE_EXECUTE_WASM_TIME:Ljava/lang/String; = "native_coherence_execute_wasm_time"

.field public static final COHERENCE_GET_COMMON_ATTRIBUTES_TIME:Ljava/lang/String; = "native_coherence_get_common_attributes_time"

.field public static final COHERENCE_INIT_TIME:Ljava/lang/String; = "native_coherence_init_time"

.field public static final COHERENCE_WARM_WASM_TIME:Ljava/lang/String; = "native_coherence_warm_wasm_time"

.field public static final COMPLETE_STATE:Ljava/lang/String; = "complete_state"

.field public static final COROUTINE_NAME:Ljava/lang/String; = "coroutine_name"

.field public static final DEFERRED_WEBVIEW_BUILD_FAILURE_TIME:Ljava/lang/String; = "native_deferred_webview_build_failure_time"

.field public static final DEFERRED_WEBVIEW_BUILD_SUCCESS_TIME:Ljava/lang/String; = "native_deferred_webview_build_success_time"

.field public static final GAME_ID:Ljava/lang/String; = "game_id"

.field public static final IMPRESSION_OPPORTUNITY_ID:Ljava/lang/String; = "impressionOpportunityId"

.field public static final INIT_DI_RESOLUTION_TIME:Ljava/lang/String; = "native_init_di_resolution_time"

.field public static final INIT_GAME_ID_CHANGED:Ljava/lang/String; = "native_initialize_game_id_changed"

.field public static final INIT_GAME_ID_SAME:Ljava/lang/String; = "native_initialize_game_id_same"

.field public static final INIT_MISSED_NATIVE_PARSING:Ljava/lang/String; = "native_initialize_missed_native_parsing"

.field public static final INIT_PAYLOAD_BUILD_TIME:Ljava/lang/String; = "native_init_payload_build_time"

.field public static final INIT_TEST_MODE_CHANGED:Ljava/lang/String; = "native_initialize_test_mode_changed"

.field public static final INIT_TEST_MODE_SAME:Ljava/lang/String; = "native_initialize_test_mode_same"

.field public static final INIT_TOTAL_TIME:Ljava/lang/String; = "native_init_total_time"

.field public static final INSTALL_REFERRAL_FETCH_COMPLETED:Ljava/lang/String; = "install_referral_fetch_completed"

.field public static final INSTALL_REFERRAL_FETCH_FAILED:Ljava/lang/String; = "install_referral_fetch_failed"

.field public static final INSTALL_REFERRAL_FETCH_TIMED_OUT:Ljava/lang/String; = "install_referral_fetch_timed_out"

.field public static final IS_RETRY:Ljava/lang/String; = "is_retry"

.field public static final KOTLIN_VERSION:Ljava/lang/String; = "kotlin_version"

.field public static final LOAD_CONFIG_FAILURE_TIME:Ljava/lang/String; = "native_load_config_failure_time"

.field public static final LOAD_CONFIG_SUCCESS_TIME:Ljava/lang/String; = "native_load_config_success_time"

.field public static final MEDIATION_ADAPTER_VERSION:Ljava/lang/String; = "mediation_adapter_version"

.field public static final MEDIATION_PROVIDER:Ljava/lang/String; = "mediation_provider"

.field public static final MEDIATION_VERSION:Ljava/lang/String; = "mediation_version"

.field public static final MODULES_INIT_ENABLED:Ljava/lang/String; = "modules_init_enabled"

.field public static final MODULE_COUNT:Ljava/lang/String; = "module_count"

.field public static final MODULE_NAME:Ljava/lang/String; = "module_name"

.field public static final NETWORK_CLIENT:Ljava/lang/String; = "network_client"

.field public static final NETWORK_FAILURE:Ljava/lang/String; = "native_network_failure_time"

.field public static final NETWORK_PARSE:Ljava/lang/String; = "native_network_parse_failure"

.field public static final NEW_API:Ljava/lang/String; = "new_api"

.field public static final NULL_DIAGNOSTIC_EVENT:Ljava/lang/String; = "null_diagnostic_event"

.field public static final OM_ACTIVATE_FAILURE:Ljava/lang/String; = "om_activate_failure_time"

.field public static final OM_ACTIVATE_STARTED:Ljava/lang/String; = "om_activate_started"

.field public static final OM_ACTIVATE_SUCCESS:Ljava/lang/String; = "om_activate_success_time"

.field public static final OM_IMPRESSION_OCCURRED_FAILURE:Ljava/lang/String; = "om_impression_occurred_failure"

.field public static final OM_IMPRESSION_OCCURRED_SUCCESS:Ljava/lang/String; = "om_impression_occurred_success"

.field public static final OM_SESSION_FINISH_FAILURE:Ljava/lang/String; = "om_session_finish_failure"

.field public static final OM_SESSION_FINISH_SUCCESS:Ljava/lang/String; = "om_session_finish_success"

.field public static final OM_SESSION_START_FAILURE:Ljava/lang/String; = "om_session_start_failure"

.field public static final OM_SESSION_START_SUCCESS:Ljava/lang/String; = "om_session_start_success"

.field public static final OPERATION:Ljava/lang/String; = "operation"

.field public static final PREVIOUS_GAME_ID:Ljava/lang/String; = "previous_game_id"

.field public static final PREVIOUS_TEST_MODE:Ljava/lang/String; = "previous_test_mode"

.field public static final PROTOCOL:Ljava/lang/String; = "protocol"

.field public static final REASON:Ljava/lang/String; = "reason"

.field public static final REASON_AD_MARKUP_PARSE:Ljava/lang/String; = "invalid_admarkup"

.field public static final REASON_AD_OBJECT_EXPIRED:Ljava/lang/String; = "ad_object_expired"

.field public static final REASON_AD_OBJECT_NOT_FOUND:Ljava/lang/String; = "ad_object_not_found"

.field public static final REASON_AD_PLAYER_RECOVERY_FAILED:Ljava/lang/String; = "ad_player_recovery_failed"

.field public static final REASON_AD_PLAYER_SCOPE:Ljava/lang/String; = "ad_player_scope_not_active"

.field public static final REASON_AD_VIEWER:Ljava/lang/String; = "adviewer"

.field public static final REASON_ALREADY_SHOWING:Ljava/lang/String; = "already_showing"

.field public static final REASON_ASSET_CACHE:Ljava/lang/String; = "asset_cache"

.field public static final REASON_BACKGROUND_AGE_EXCEEDED:Ljava/lang/String; = "background_age_exceeded"

.field public static final REASON_CODE:Ljava/lang/String; = "reason_code"

.field public static final REASON_CONFIRM_TIMEOUT:Ljava/lang/String; = "confirm_timeout"

.field public static final REASON_CONTEXT_NULL:Ljava/lang/String; = "context_null"

.field public static final REASON_DEBUG:Ljava/lang/String; = "reason_debug"

.field public static final REASON_FAILED:Ljava/lang/String; = "failed"

.field public static final REASON_FOREGROUND_TIMEOUT:Ljava/lang/String; = "foreground_timeout"

.field public static final REASON_GATEWAY:Ljava/lang/String; = "gateway"

.field public static final REASON_HOST_MISMATCH:Ljava/lang/String; = "host_mismatch"

.field public static final REASON_INVALID_ENTRY_POINT:Ljava/lang/String; = "invalid_url"

.field public static final REASON_INVALID_GAME_ID:Ljava/lang/String; = "invalid_game_id"

.field public static final REASON_LISTENER_NULL:Ljava/lang/String; = "listener_null"

.field public static final REASON_NETWORK:Ljava/lang/String; = "network"

.field public static final REASON_NOT_INITIALIZED:Ljava/lang/String; = "not_initialized"

.field public static final REASON_NO_CONFIG:Ljava/lang/String; = "no_config"

.field public static final REASON_NO_FILL:Ljava/lang/String; = "no_fill"

.field public static final REASON_NO_WEBVIEW_ENTRY_POINT:Ljava/lang/String; = "no_webview_entry_point"

.field public static final REASON_OM_ALREADY_ACTIVE:Ljava/lang/String; = "om_already_active"

.field public static final REASON_OM_CREATIVE_TYPE_INVALID:Ljava/lang/String; = "om_creative_type_invalid"

.field public static final REASON_OM_CREATIVE_TYPE_NULL:Ljava/lang/String; = "om_creative_type_null"

.field public static final REASON_OM_NOT_ACTIVE:Ljava/lang/String; = "om_not_active"

.field public static final REASON_OM_SESSION_ALREADY_EXISTS:Ljava/lang/String; = "om_session_already_exists"

.field public static final REASON_OM_SESSION_NOT_FOUND:Ljava/lang/String; = "om_session_not_found"

.field public static final REASON_OPPORTUNITY_ID:Ljava/lang/String; = "no_opportunity_id"

.field public static final REASON_OPPORTUNITY_USED:Ljava/lang/String; = "opportunity_id_used"

.field public static final REASON_PLACEMENT_NOT_LOADED:Ljava/lang/String; = "placement_not_loaded"

.field public static final REASON_PLACEMENT_NULL:Ljava/lang/String; = "placement_null"

.field public static final REASON_PLACEMENT_VALIDATION:Ljava/lang/String; = "placement_validation"

.field public static final REASON_PROTOBUF_PARSING:Ljava/lang/String; = "protobuf_parsing"

.field public static final REASON_TASK_REMOVED:Ljava/lang/String; = "task_removed"

.field public static final REASON_TIMEOUT:Ljava/lang/String; = "timeout"

.field public static final REASON_TIMEOUT_INITIALIZATION:Ljava/lang/String; = "timeout_initialization"

.field public static final REASON_UNCAUGHT_EXCEPTION:Ljava/lang/String; = "uncaught_exception"

.field public static final REASON_UNKNOWN:Ljava/lang/String; = "unknown"

.field public static final REASON_WEBVIEW_ASSETS_CACHE:Ljava/lang/String; = "webview_assets_cache"

.field public static final REASON_WEBVIEW_RENDER_PROCESS_GONE:Ljava/lang/String; = "webview_render_process_gone"

.field public static final RECOVER:Ljava/lang/String; = "recover"

.field public static final RETRIES:Ljava/lang/String; = "retries"

.field public static final SAME_SESSION:Ljava/lang/String; = "same_session"

.field public static final SHOW_ACTIVITY_MISMATCH:Ljava/lang/String; = "native_show_activity_mismatch"

.field public static final SHOW_ACTIVITY_NOT_AVAILABLE:Ljava/lang/String; = "native_show_activity_not_available"

.field public static final SHOW_AD_VIEWER_FULLSCREEN:Ljava/lang/String; = "native_show_ad_viewer_fullscreen"

.field public static final SHOW_CANCEL_TIMEOUT:Ljava/lang/String; = "native_show_cancel_timeout"

.field public static final SHOW_CURRENT_ACTIVITY_NULL:Ljava/lang/String; = "native_show_current_activity_null"

.field public static final SHOW_DISPLAY_EXTERNAL_DESTROY:Ljava/lang/String; = "native_show_display_external_destroy"

.field public static final SHOW_DISPLAY_RECOVERY_ATTEMPT:Ljava/lang/String; = "native_show_display_recovery_attempt"

.field public static final SHOW_DISPLAY_RECOVERY_FAILURE:Ljava/lang/String; = "native_show_display_recovery_failure"

.field public static final SHOW_DISPLAY_RECOVERY_SUCCESS:Ljava/lang/String; = "native_show_display_recovery_success"

.field public static final SHOW_IS_FILE_CACHED_FAILURE:Ljava/lang/String; = "native_show_is_file_cached_failure_time"

.field public static final SHOW_IS_FILE_CACHED_SUCCESS:Ljava/lang/String; = "native_show_is_file_cached_success_time"

.field public static final SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY:Ljava/lang/String; = "native_show_start_activity_retried_with_current_activity"

.field public static final SIZE_KB:Ljava/lang/String; = "size_kb"

.field public static final SOURCE:Ljava/lang/String; = "source"

.field public static final SOURCE_GET_TOKEN_API:Ljava/lang/String; = "get_token"

.field public static final SOURCE_INIT_API:Ljava/lang/String; = "init"

.field public static final SOURCE_LOAD_API:Ljava/lang/String; = "load"

.field public static final SOURCE_PUBLIC_API:Ljava/lang/String; = "api"

.field public static final SOURCE_SHOW_API:Ljava/lang/String; = "show"

.field public static final STATE:Ljava/lang/String; = "state"

.field public static final STATIC_DEVICE_INFO_BUILD_TIME:Ljava/lang/String; = "native_static_device_info_build_time"

.field public static final SYNC:Ljava/lang/String; = "sync"

.field public static final SYSTEM_CRONET_ENGINE_ERROR:Ljava/lang/String; = "native_cronet_engine_error"

.field public static final SYSTEM_CRONET_FAILURE:Ljava/lang/String; = "native_cronet_failure_time"

.field public static final SYSTEM_CRONET_FALLBACK_AVAILABLE:Ljava/lang/String; = "native_cronet_fallback_available"

.field public static final SYSTEM_CRONET_INSTALL_ERROR:Ljava/lang/String; = "native_cronet_install_error"

.field public static final SYSTEM_CRONET_SUCCESS:Ljava/lang/String; = "native_cronet_success_time"

.field public static final SYSTEM_CRONET_TIMEOUT:Ljava/lang/String; = "native_cronet_timeout"

.field public static final TEST_MODE:Ljava/lang/String; = "test_mode"

.field public static final TIMEOUT_SOURCE:Ljava/lang/String; = "timeout_source"

.field public static final TOKEN_TYPE:Ljava/lang/String; = "token_type"

.field public static final TOKEN_WAIT:Ljava/lang/String; = "token_wait"

.field public static final URL:Ljava/lang/String; = "url"

.field public static final WARM_NON_INIT_SIGNALS_FAILURE_TIME:Ljava/lang/String; = "native_warm_non_init_signals_failure_time"

.field public static final WARM_NON_INIT_SIGNALS_SUCCESS_TIME:Ljava/lang/String; = "native_warm_non_init_signals_success_time"

.field public static final WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL:Ljava/lang/String; = "webview_could_not_handle_intercepted_url"

.field public static final WEBVIEW_ERROR:Ljava/lang/String; = "webview_error"

.field public static final WEBVIEW_ERROR_CODE:Ljava/lang/String; = "webview_error_code"

.field public static final WEBVIEW_INVOCATION:Ljava/lang/String; = "webview_invocation"

.field public static final WEBVIEW_INVOCATION_ERROR:Ljava/lang/String; = "native_webview_invocation_error"

.field public static final WEBVIEW_LESS:Ljava/lang/String; = "webviewless"

.field public static final WEBVIEW_PROBE_FAILURE:Ljava/lang/String; = "native_webview_probe_failure"

.field public static final WEBVIEW_PROBE_TIME:Ljava/lang/String; = "native_webview_probe_time"

.field public static final WEBVIEW_URL:Ljava/lang/String; = "webview_url"

.field public static final WORKMANAGER_FALLBACK:Ljava/lang/String; = "native_workmanager_fallback"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;

    invoke-direct {v0}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;-><init>()V

    sput-object v0, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;->$$INSTANCE:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic getTmpAdObjectForEventSending$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;Lus;Ljava/lang/String;ZLcom/unity3d/ads/UnityAdsLoadOptions;LjT;ILjava/lang/Object;)Lcom/unity3d/ads/core/data/model/AdObject;
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    move v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    new-instance p4, Lcom/unity3d/ads/UnityAdsLoadOptions;

    invoke-direct {p4}, Lcom/unity3d/ads/UnityAdsLoadOptions;-><init>()V

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p6, 0x10

    if-eqz p3, :cond_2

    sget-object p5, LjT;->b:LjT;

    :cond_2
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;->getTmpAdObjectForEventSending(Lus;Ljava/lang/String;ZLcom/unity3d/ads/UnityAdsLoadOptions;LjT;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final getTmpAdObjectForEventSending(Lus;Ljava/lang/String;ZLcom/unity3d/ads/UnityAdsLoadOptions;LjT;)Lcom/unity3d/ads/core/data/model/AdObject;
    .locals 22

    const-string v0, "opportunityId"

    move-object/from16 v3, p1

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadOptions"

    move-object/from16 v10, p4

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adType"

    move-object/from16 v12, p5

    invoke-static {v12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    const-string v0, ""

    move-object v4, v0

    goto :goto_0

    :cond_0
    move-object/from16 v4, p2

    :goto_0
    sget-object v5, Lus;->b:Lrs;

    const-string v0, "EMPTY"

    invoke-static {v5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion$NoScopeCoroutineScope;->INSTANCE:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion$NoScopeCoroutineScope;

    new-instance v1, Lcom/unity3d/ads/core/data/model/AdObject;

    const v20, 0x3f8b0

    const/16 v21, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v11, p3

    invoke-direct/range {v1 .. v21}, Lcom/unity3d/ads/core/data/model/AdObject;-><init>(LSG;Lus;Ljava/lang/String;Lus;ZLjava/lang/String;Lcom/unity3d/ads/adplayer/AdPlayer;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;ZLjT;LW31;LW31;Lcom/unity3d/ads/LoadConfiguration;Lcom/unity3d/ads/ShowConfiguration;Ljava/lang/ref/WeakReference;Lcom/unity3d/ads/core/data/model/AdRefreshState;Lcom/unity3d/ads/core/data/model/AssetCacheTracker;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
