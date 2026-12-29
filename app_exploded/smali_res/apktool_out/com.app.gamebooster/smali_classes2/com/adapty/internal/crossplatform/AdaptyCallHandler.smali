.class public final Lcom/adapty/internal/crossplatform/AdaptyCallHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008+\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0003\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u001a\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u000c0\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J(\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\n\u0008\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J\'\u0010\"\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008&\u0010%J\'\u0010\'\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008\'\u0010#J\'\u0010(\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008(\u0010#J\'\u0010)\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008)\u0010#J\'\u0010*\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008*\u0010#J\'\u0010+\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008+\u0010#J\'\u0010,\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008,\u0010#J\'\u0010-\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008-\u0010#J\'\u0010.\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008.\u0010#J\'\u0010/\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008/\u0010#J\u001d\u00100\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00080\u00101J\u001d\u00102\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00082\u00101J\'\u00103\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00083\u0010#J\'\u00104\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00084\u0010#J\'\u00105\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00085\u0010#J\'\u00106\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00086\u0010#J\u001d\u00107\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00087\u00101J\'\u00108\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00088\u0010#J\'\u00109\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u00089\u0010#J\'\u0010:\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008:\u0010#J\u001d\u0010;\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008;\u00101J\u001d\u0010<\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008<\u00101J\u001d\u0010=\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008=\u00101J\u000f\u0010>\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008>\u0010%J\'\u0010?\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008?\u0010#J\'\u0010@\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008@\u0010#J\'\u0010A\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008A\u0010#J\'\u0010B\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008B\u0010#J\'\u0010C\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008C\u0010#J\'\u0010D\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008D\u0010#J\'\u0010E\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008E\u0010#J\'\u0010F\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008F\u0010#J\'\u0010G\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008G\u0010#J\'\u0010H\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008H\u0010#J\'\u0010I\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008I\u0010#J1\u0010K\u001a\u0004\u0018\u00010J2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u000b2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u001d\u0010M\u001a\u00020\u00162\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008M\u00101J\'\u0010N\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008N\u0010#J\'\u0010O\u001a\u00020\u00162\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002\u00a2\u0006\u0004\u0008O\u0010#J\u001d\u0010Q\u001a\u00020\u000b2\u000c\u0010Q\u001a\u0008\u0012\u0004\u0012\u00020\u00010PH\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u0019\u0010U\u001a\u00020\u000b2\u0008\u0010T\u001a\u0004\u0018\u00010SH\u0002\u00a2\u0006\u0004\u0008U\u0010VJ\u000f\u0010W\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008W\u0010XJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008W\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020SH\u0002\u00a2\u0006\u0004\u0008[\u0010VJ#\u0010^\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\n\u0008\u0002\u0010]\u001a\u0004\u0018\u00010\\H\u0002\u00a2\u0006\u0004\u0008^\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008a\u0010bJ\u0017\u0010e\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020cH\u0002\u00a2\u0006\u0004\u0008e\u0010fJ\u001b\u0010g\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008g\u0010bJ\u001f\u0010j\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010h\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008j\u0010ZJ\u000f\u0010k\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008k\u0010XJ\u001f\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010T\u001a\u00020SH\u0002\u00a2\u0006\u0004\u0008l\u0010VJ3\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010n\u001a\u00020m2\u0006\u0010`\u001a\u00020\u000b2\n\u0008\u0002\u0010o\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008l\u0010pJ3\u0010l\u001a\n i*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010n\u001a\u00020q2\u0006\u0010`\u001a\u00020\u000b2\n\u0008\u0002\u0010o\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008l\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010sR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010uR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010vR+\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u000c0\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010w\u001a\u0004\u0008x\u0010yR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010zR,\u0010|\u001a\u00020{2\u0006\u0010Y\u001a\u00020{8\u0006@FX\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u00a8\u0006\u0083\u0001"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/AdaptyCallHandler;",
        "",
        "Landroid/content/Context;",
        "appContext",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "serializationHelper",
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;",
        "uiHelper",
        "Lcom/adapty/internal/crossplatform/UrlHandler;",
        "urlHandler",
        "",
        "",
        "Lcom/adapty/internal/crossplatform/EventCallback;",
        "onNewEvent",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "transformFileLocation",
        "<init>",
        "(Landroid/content/Context;Lcom/adapty/internal/crossplatform/SerializationHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/UrlHandler;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V",
        "argument",
        "methodName",
        "Lcom/adapty/internal/crossplatform/ResultCallback;",
        "onResult",
        "LTi2;",
        "onMethodCall",
        "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)V",
        "T",
        "parseJsonArgument$crossplatform_release",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "parseJsonArgument",
        "url",
        "Lcom/adapty/models/AdaptyWebPresentation;",
        "presentation",
        "handleOpenUrl",
        "(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V",
        "handleActivate",
        "(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V",
        "handleProfileUpdates",
        "()V",
        "handleInstallationDetailsUpdates",
        "handleIdentify",
        "handleSetLogLevel",
        "handleLogShowFlow",
        "handleGetFlow",
        "handleGetFlowForDefaultAudience",
        "handleGetPaywallProducts",
        "handleGetOnboarding",
        "handleGetOnboardingForDefaultAudience",
        "handleMakePurchase",
        "handleRestorePurchases",
        "(Lcom/adapty/internal/crossplatform/ResultCallback;)V",
        "handleGetProfile",
        "handleSetIntegrationId",
        "handleUpdateAttribution",
        "handleUpdateProfile",
        "handleReportTransaction",
        "handleGetCurrentInstallationStatus",
        "handleSetFallback",
        "handleOpenWebPaywall",
        "handleCreateWebPaywallUrl",
        "handleLogout",
        "handleIsActivated",
        "handleGetSdkVersion",
        "handleUiEvents",
        "handleCreateFlowView",
        "handlePresentFlowView",
        "handleDismissFlowView",
        "handleCreateOnboardingView",
        "handlePresentOnboardingView",
        "handleDismissOnboardingView",
        "handleFlowViewDidAnswerPermission",
        "handleObserverPurchaseDidStart",
        "handleObserverPurchaseDidFinish",
        "handleObserverRestoreDidStart",
        "handleObserverRestoreDidFinish",
        "Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;",
        "parseObserverModeArgs",
        "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;",
        "handleAdaptyUiRequestAppReview",
        "handleAdaptyUiOpenUrl",
        "handleShowDialog",
        "Lcom/adapty/utils/AdaptyResult;",
        "adaptyResult",
        "(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;",
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "emptyResultOrError",
        "(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;",
        "success",
        "()Ljava/lang/String;",
        "value",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "adaptyError",
        "",
        "originalError",
        "callParameterError",
        "(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;",
        "message",
        "unsupportedMethodError",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;",
        "bridgeError",
        "uiBridgeError",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;",
        "methodNotFoundError",
        "src",
        "kotlin.jvm.PlatformType",
        "toSuccessJson",
        "successJson",
        "toErrorJson",
        "Lcom/adapty/errors/AdaptyErrorCode;",
        "code",
        "detail",
        "(Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "Landroid/content/Context;",
        "Lcom/adapty/internal/crossplatform/SerializationHelper;",
        "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;",
        "Lcom/adapty/internal/crossplatform/UrlHandler;",
        "Ljava/util/Map;",
        "getOnNewEvent",
        "()Ljava/util/Map;",
        "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
        "Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "activity",
        "Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "getActivity",
        "()Lcom/adapty/internal/crossplatform/ActivityProvider;",
        "setActivity",
        "(Lcom/adapty/internal/crossplatform/ActivityProvider;)V",
        "Companion",
        "crossplatform_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final ACTIVATE:Ljava/lang/String; = "activate"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_CREATE_FLOW_VIEW:Ljava/lang/String; = "adapty_ui_create_flow_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_CREATE_ONBOARDING_VIEW:Ljava/lang/String; = "adapty_ui_create_onboarding_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_DISMISS_FLOW_VIEW:Ljava/lang/String; = "adapty_ui_dismiss_flow_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_DISMISS_ONBOARDING_VIEW:Ljava/lang/String; = "adapty_ui_dismiss_onboarding_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_OPEN_URL:Ljava/lang/String; = "adapty_ui_open_url"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_PRESENT_FLOW_VIEW:Ljava/lang/String; = "adapty_ui_present_flow_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_PRESENT_ONBOARDING_VIEW:Ljava/lang/String; = "adapty_ui_present_onboarding_view"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_REQUEST_APP_REVIEW:Ljava/lang/String; = "adapty_ui_request_app_review"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ADAPTY_UI_SHOW_DIALOG:Ljava/lang/String; = "adapty_ui_show_dialog"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final CREATE_WEB_PAYWALL_URL:Ljava/lang/String; = "create_web_paywall_url"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;

.field public static final DID_LOAD_LATEST_PROFILE:Ljava/lang/String; = "did_load_latest_profile"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final FLOW_VIEW_DID_ANSWER_PERMISSION:Ljava/lang/String; = "flow_view_did_answer_permission"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_CURRENT_INSTALLATION_STATUS:Ljava/lang/String; = "get_current_installation_status"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_FLOW:Ljava/lang/String; = "get_flow"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_FLOW_FOR_DEFAULT_AUDIENCE:Ljava/lang/String; = "get_flow_for_default_audience"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_ONBOARDING:Ljava/lang/String; = "get_onboarding"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_ONBOARDING_FOR_DEFAULT_AUDIENCE:Ljava/lang/String; = "get_onboarding_for_default_audience"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_PAYWALL_PRODUCTS:Ljava/lang/String; = "get_paywall_products"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_PROFILE:Ljava/lang/String; = "get_profile"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final GET_SDK_VERSION:Ljava/lang/String; = "get_sdk_version"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final IDENTIFY:Ljava/lang/String; = "identify"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final IS_ACTIVATED:Ljava/lang/String; = "is_activated"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final LOGOUT:Ljava/lang/String; = "logout"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final LOG_SHOW_FLOW:Ljava/lang/String; = "log_show_flow"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final MAKE_PURCHASE:Ljava/lang/String; = "make_purchase"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OBSERVER_PURCHASE_DID_FINISH:Ljava/lang/String; = "observer_purchase_did_finish"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OBSERVER_PURCHASE_DID_START:Ljava/lang/String; = "observer_purchase_did_start"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OBSERVER_RESTORE_DID_FINISH:Ljava/lang/String; = "observer_restore_did_finish"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OBSERVER_RESTORE_DID_START:Ljava/lang/String; = "observer_restore_did_start"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ON_INSTALLATION_DETAILS_FAIL:Ljava/lang/String; = "on_installation_details_fail"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final ON_INSTALLATION_DETAILS_SUCCESS:Ljava/lang/String; = "on_installation_details_success"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OPEN_WEB_PAYWALL:Ljava/lang/String; = "open_web_paywall"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final REPORT_TRANSACTION:Ljava/lang/String; = "report_transaction"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final RESTORE_PURCHASES:Ljava/lang/String; = "restore_purchases"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final SET_FALLBACK:Ljava/lang/String; = "set_fallback"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final SET_INTEGRATION_ID:Ljava/lang/String; = "set_integration_identifiers"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final SET_LOG_LEVEL:Ljava/lang/String; = "set_log_level"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final SUCCESSFUL_EMPTY_RESPONSE:Ljava/lang/String; = "{\"success\":true}"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final UPDATE_ATTRIBUTION:Ljava/lang/String; = "update_attribution_data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final UPDATE_PROFILE:Ljava/lang/String; = "update_profile"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

.field private final appContext:Landroid/content/Context;

.field private final onNewEvent:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/EventCallback<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

.field private final transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

.field private final uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

.field private final urlHandler:Lcom/adapty/internal/crossplatform/UrlHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->Companion:Lcom/adapty/internal/crossplatform/AdaptyCallHandler$Companion;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/adapty/internal/crossplatform/SerializationHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/UrlHandler;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/adapty/internal/crossplatform/SerializationHelper;",
            "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;",
            "Lcom/adapty/internal/crossplatform/UrlHandler;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/EventCallback<",
            "Ljava/lang/String;",
            ">;>;",
            "Lcom/adapty/internal/crossplatform/FileLocationTransformer;",
            ")V"
        }
    .end annotation

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializationHelper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "uiHelper"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "urlHandler"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onNewEvent"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transformFileLocation"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->appContext:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->urlHandler:Lcom/adapty/internal/crossplatform/UrlHandler;

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->onNewEvent:Ljava/util/Map;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    sget-object p1, Lcom/adapty/internal/crossplatform/ActivityProvider;->Companion:Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ActivityProvider$Companion;->getEmpty()Lcom/adapty/internal/crossplatform/ActivityProvider;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    return-void
.end method

.method public static synthetic A(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUpdateAttribution$lambda$33(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic B(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleLogShowFlow$lambda$8(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic C(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleLogout$lambda$51(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic D(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUpdateProfile$lambda$36(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic E(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissOnboardingView$lambda$69(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void
.end method

.method public static synthetic F(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleReportTransaction$lambda$39(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic G(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleMakePurchase$lambda$27$lambda$26$lambda$25(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic H(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetCurrentInstallationStatus$lambda$40(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic I(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentFlowView$lambda$56(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void
.end method

.method public static synthetic J(Landroid/app/Activity;Lcom/adapty/internal/crossplatform/MakePurchaseArgs;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleMakePurchase$lambda$27$lambda$26(Landroid/app/Activity;Lcom/adapty/internal/crossplatform/MakePurchaseArgs;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    return-void
.end method

.method public static synthetic K(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleOpenWebPaywall$lambda$47$lambda$46$lambda$44(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic a(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissFlowView$lambda$59(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void
.end method

.method public static final synthetic access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    return-object p0
.end method

.method private final adaptyError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;
    .locals 1

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toErrorJson(error)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyResult<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/adapty/utils/AdaptyResult$Error;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public static synthetic b(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentFlowView$lambda$57(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void
.end method

.method public static synthetic c(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateWebPaywallUrl$lambda$49(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method private final callParameterError(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :cond_2
    :goto_0
    const-string p2, "Method: "

    const-string v1, ", OriginalError: "

    invoke-static {p2, p1, v1, v0}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object p2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const-string v0, "Error while parsing parameter"

    invoke-direct {p0, p2, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson(Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "toErrorJson(AdaptyErrorC\u2026_FAILED, message, detail)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public static synthetic callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleOpenWebPaywall$lambda$47$lambda$46$lambda$45(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic e(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentOnboardingView$lambda$66(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void
.end method

.method private final emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;
    .locals 0

    if-nez p1, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic f(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateOnboardingView$lambda$63(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic g(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateFlowView$lambda$54(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic h(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetOnboardingForDefaultAudience$lambda$22(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method private final handleActivate(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ActivateArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ActivateArgs;

    if-nez p1, :cond_3

    const-string p1, "activate"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ActivateArgs;->getConfiguration()Lcom/adapty/internal/crossplatform/CrossplatformConfig;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getCrossPlatformSdkName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getCrossPlatformSdkVersion()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    sget-object v0, Lcom/adapty/internal/crossplatform/CrossplatformHelper;->Companion:Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;

    sget-object v2, Lcom/adapty/internal/crossplatform/MetaInfo;->Companion:Lcom/adapty/internal/crossplatform/MetaInfo$Companion;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getCrossPlatformSdkName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getCrossPlatformSdkVersion()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lcom/adapty/internal/crossplatform/MetaInfo$Companion;->from(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/crossplatform/MetaInfo;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;->setMeta$crossplatform_release(Lcom/adapty/internal/crossplatform/MetaInfo;)V

    :cond_6
    :goto_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getLogLevel()Lcom/adapty/utils/AdaptyLogLevel;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-static {v0}, Lcom/adapty/Adapty;->setLogLevel(Lcom/adapty/utils/AdaptyLogLevel;)V

    :cond_7
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getBaseConfig()Lcom/adapty/models/AdaptyConfig;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/models/AdaptyConfig;->getObserverMode$adapty_release()Z

    move-result v2

    invoke-virtual {v0, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->setObserverMode(Z)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->appContext:Landroid/content/Context;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/CrossplatformConfig;->getBaseConfig()Lcom/adapty/models/AdaptyConfig;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/adapty/Adapty;->activate(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V

    instance-of v0, p1, Lcom/adapty/internal/crossplatform/CrossplatformConfigWithUi;

    if-eqz v0, :cond_8

    move-object v1, p1

    check-cast v1, Lcom/adapty/internal/crossplatform/CrossplatformConfigWithUi;

    :cond_8
    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/CrossplatformConfigWithUi;->getMediaCache()Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-static {p1}, Lcom/adapty/ui/AdaptyUI;->configureMediaCache(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V

    :cond_9
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleProfileUpdates()V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleInstallationDetailsUpdates()V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUiEvents()V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleAdaptyUiOpenUrl(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/OpenUrlArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/OpenUrlArgs;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/OpenUrlArgs;->getUrl()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_3

    goto :goto_3

    :cond_3
    move-object p1, v1

    :goto_3
    if-nez p1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/OpenUrlArgs;->getUrl()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/OpenUrlArgs;->getOpenIn()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object p1

    if-nez p1, :cond_5

    sget-object p1, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_5
    invoke-virtual {p0, v0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleOpenUrl(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_6
    :goto_4
    const-string p1, "adapty_ui_open_url"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleAdaptyUiRequestAppReview(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;

    invoke-direct {v1}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;-><init>()V

    invoke-virtual {v1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;->onShowAppRate(Landroid/content/Context;)V

    :cond_0
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleCreateFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_create_flow_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    new-instance v1, LW5;

    const/4 v2, 0x6

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/4 v3, 0x7

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateFlowView(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleCreateFlowView$lambda$53(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleCreateFlowView$lambda$54(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleCreateOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_create_onboarding_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    new-instance v1, LW5;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/4 v3, 0x1

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleCreateOnboardingView(Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleCreateOnboardingView$lambda$62(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleCreateOnboardingView$lambda$63(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleCreateWebPaywallUrl(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    if-nez p1, :cond_3

    const-string p1, "create_web_paywall_url"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    instance-of v0, p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;

    if-eqz v0, :cond_4

    check-cast p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;->getValue()Lcom/adapty/models/AdaptyFlowPaywall;

    move-result-object p1

    new-instance v0, LU5;

    const/16 v1, 0xc

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->createWebPaywallUrl(Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/utils/ResultCallback;)V

    goto :goto_3

    :cond_4
    instance-of v0, p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;

    if-eqz v0, :cond_5

    check-cast p1, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;->getValue()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    new-instance v0, LU5;

    const/16 v1, 0x12

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->createWebPaywallUrl(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/utils/ResultCallback;)V

    :cond_5
    :goto_3
    return-void
.end method

.method private static final handleCreateWebPaywallUrl$lambda$49(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleCreateWebPaywallUrl$1$1;->INSTANCE:Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleCreateWebPaywallUrl$1$1;

    invoke-virtual {p2, v0}, Lcom/adapty/utils/AdaptyResult;->map(Lkotlin/jvm/functions/Function1;)Lcom/adapty/utils/AdaptyResult;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleCreateWebPaywallUrl$lambda$50(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleCreateWebPaywallUrl$2$1;->INSTANCE:Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleCreateWebPaywallUrl$2$1;

    invoke-virtual {p2, v0}, Lcom/adapty/utils/AdaptyResult;->map(Lkotlin/jvm/functions/Function1;)Lcom/adapty/utils/AdaptyResult;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleDismissFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_dismiss_flow_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;->getId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LW5;

    const/4 v2, 0x2

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/4 v3, 0x3

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleDismissFlowView$lambda$59(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleDismissFlowView$lambda$60(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleDismissOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_dismiss_onboarding_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/DismissViewArgs;->getId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LW5;

    const/16 v2, 0x8

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/16 v3, 0x9

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleDismissOnboardingView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleDismissOnboardingView$lambda$68(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleDismissOnboardingView$lambda$69(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleFlowViewDidAnswerPermission(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;->getEventId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;->getStatus()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    :goto_3
    move-object p1, v1

    :cond_5
    if-eqz p1, :cond_6

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;->getEventId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;->getStatus()Ljava/lang/String;

    move-result-object v2

    const-string v3, "granted"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FlowViewDidAnswerPermissionArgs;->getDetail()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, v2, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->answerPermission(Ljava/lang/String;ZLjava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_6
    const-string p1, "flow_view_did_answer_permission"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetCurrentInstallationStatus(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    new-instance v0, LU5;

    const/16 v1, 0xe

    invoke-direct {v0, p1, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0}, Lcom/adapty/Adapty;->getCurrentInstallationStatus(Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method private static final handleGetCurrentInstallationStatus$lambda$40(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetFlow(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/GetPlacementArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/GetPlacementArgs;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    move-object p1, v1

    :cond_4
    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getFetchPolicy()Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object v1

    if-nez v1, :cond_6

    sget-object v1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    :cond_6
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getLoadTimeout()Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    if-nez p1, :cond_7

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getDEFAULT_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    :cond_7
    new-instance v2, LU5;

    const/4 v3, 0x5

    invoke-direct {v2, p2, p0, v3}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, v1, p1, v2}, Lcom/adapty/Adapty;->getFlow(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_8
    :goto_3
    const-string p1, "get_flow"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleGetFlow$lambda$11(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetFlowForDefaultAudience(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    move-object p1, v1

    :cond_4
    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getFetchPolicy()Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object p1

    if-nez p1, :cond_6

    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    :cond_6
    new-instance v1, LU5;

    const/16 v2, 0xa

    invoke-direct {v1, p2, p0, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, p1, v1}, Lcom/adapty/Adapty;->getFlowForDefaultAudience(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_7
    :goto_3
    const-string p1, "get_flow_for_default_audience"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleGetFlowForDefaultAudience$lambda$14(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetOnboarding(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/GetPlacementArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/GetPlacementArgs;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    move-object p1, v1

    :cond_4
    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getLocale()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getFetchPolicy()Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object v2

    if-nez v2, :cond_6

    sget-object v2, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    :cond_6
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementArgs;->getLoadTimeout()Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    if-nez p1, :cond_7

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getDEFAULT_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object p1

    :cond_7
    new-instance v3, LU5;

    const/4 v4, 0x3

    invoke-direct {v3, p2, p0, v4}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, v1, v2, p1, v3}, Lcom/adapty/Adapty;->getOnboarding(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_8
    :goto_3
    const-string p1, "get_onboarding"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleGetOnboarding$lambda$19(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetOnboardingForDefaultAudience(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    move-object p1, v1

    :cond_4
    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getPlacementId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getLocale()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;->getFetchPolicy()Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    move-result-object p1

    if-nez p1, :cond_6

    sget-object p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy;->Default:Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    :cond_6
    new-instance v2, LU5;

    const/16 v3, 0xf

    invoke-direct {v2, p2, p0, v3}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, v1, p1, v2}, Lcom/adapty/Adapty;->getOnboardingForDefaultAudience(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_7
    :goto_3
    const-string p1, "get_onboarding_for_default_audience"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleGetOnboardingForDefaultAudience$lambda$22(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetPaywallProducts(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/GetPaywallProductsArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/GetPaywallProductsArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/GetPaywallProductsArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    new-instance v0, LU5;

    const/16 v1, 0xd

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->getPaywallProducts(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_4
    :goto_3
    const-string p1, "get_paywall_products"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleGetPaywallProducts$lambda$16(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetProfile(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    new-instance v0, LU5;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0}, Lcom/adapty/Adapty;->getProfile(Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method private static final handleGetProfile$lambda$29(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleGetSdkVersion(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->getAdaptySdkVersion()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleIdentify(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/IdentifyArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/IdentifyArgs;

    if-nez p1, :cond_3

    const-string p1, "identify"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/IdentifyArgs;->getCustomerUserId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/IdentifyArgs;->getGpObfuscatedAccountId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LU5;

    const/16 v2, 0x15

    invoke-direct {v1, p2, p0, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, p1, v1}, Lcom/adapty/Adapty;->identify(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;)V

    return-void
.end method

.method private static final handleIdentify$lambda$5(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleInstallationDetailsUpdates()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;

    invoke-direct {v0, p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleInstallationDetailsUpdates$1;-><init>(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    invoke-static {v0}, Lcom/adapty/Adapty;->setOnInstallationDetailsListener(Lcom/adapty/listeners/OnInstallationDetailsListener;)V

    return-void
.end method

.method private final handleIsActivated(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Lcom/adapty/Adapty;->isActivated()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleLogShowFlow(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/LogShowFlowArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/LogShowFlowArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/LogShowFlowArgs;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    new-instance v0, LU5;

    const/16 v1, 0x9

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->logShowFlow(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_4
    :goto_3
    const-string p1, "log_show_flow"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleLogShowFlow$lambda$8(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleLogout(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    new-instance v0, LU5;

    const/16 v1, 0x13

    invoke-direct {v0, p1, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0}, Lcom/adapty/Adapty;->logout(Lcom/adapty/utils/ErrorCallback;)V

    return-void
.end method

.method private static final handleLogout$lambda$51(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleMakePurchase(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v0

    if-eqz v0, :cond_3

    move-object v4, p1

    goto :goto_3

    :cond_3
    move-object v4, v1

    :goto_3
    if-nez v4, :cond_5

    :cond_4
    move-object v6, p0

    move-object v5, p2

    goto :goto_5

    :cond_5
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {p1}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v2, LV5;

    const/4 v7, 0x1

    move-object v6, p0

    move-object v5, p2

    invoke-direct/range {v2 .. v7}, LV5;-><init>(Landroid/app/Activity;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v3, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_4

    :cond_6
    move-object v6, p0

    :goto_4
    return-void

    :goto_5
    const-string p1, "make_purchase"

    const/4 p2, 0x2

    invoke-static {p0, p1, v1, p2, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v5, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleMakePurchase$lambda$27$lambda$26(Landroid/app/Activity;Lcom/adapty/internal/crossplatform/MakePurchaseArgs;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 3

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onResult"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/MakePurchaseArgs;->getParameters()Lcom/adapty/models/AdaptyPurchaseParameters;

    move-result-object p1

    if-nez p1, :cond_0

    sget-object p1, Lcom/adapty/models/AdaptyPurchaseParameters;->Empty:Lcom/adapty/models/AdaptyPurchaseParameters;

    :cond_0
    new-instance v1, LU5;

    const/16 v2, 0x11

    invoke-direct {v1, p2, p3, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p0, v0, p1, v1}, Lcom/adapty/Adapty;->makePurchase(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method private static final handleMakePurchase$lambda$27$lambda$26$lambda$25(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleObserverPurchaseDidFinish(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "observer_purchase_did_finish"

    invoke-direct {p0, p1, v0, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->parseObserverModeArgs(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;->getEventId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->observerPurchaseDidFinish(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleObserverPurchaseDidStart(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "observer_purchase_did_start"

    invoke-direct {p0, p1, v0, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->parseObserverModeArgs(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;->getEventId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->observerPurchaseDidStart(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleObserverRestoreDidFinish(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "observer_restore_did_finish"

    invoke-direct {p0, p1, v0, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->parseObserverModeArgs(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;->getEventId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->observerRestoreDidFinish(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleObserverRestoreDidStart(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "observer_restore_did_start"

    invoke-direct {p0, p1, v0, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->parseObserverModeArgs(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;->getEventId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->observerRestoreDidStart(Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleOpenWebPaywall(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    move-object v3, p1

    check-cast v3, Lcom/adapty/internal/crossplatform/WebPaywallArgs;

    if-nez v3, :cond_3

    const-string p1, "create_web_paywall_url"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {p1}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v4

    if-eqz v4, :cond_4

    new-instance v2, LV5;

    const/4 v7, 0x0

    move-object v6, p0

    move-object v5, p2

    invoke-direct/range {v2 .. v7}, LV5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v4, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_4
    return-void
.end method

.method private static final handleOpenWebPaywall$lambda$47$lambda$46(Lcom/adapty/internal/crossplatform/WebPaywallArgs;Landroid/app/Activity;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 3

    const-string v0, "$args"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$onResult"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/WebPaywallArgs;->getPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :cond_0
    instance-of v1, p0, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;

    if-eqz v1, :cond_1

    check-cast p0, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;->getValue()Lcom/adapty/models/AdaptyFlowPaywall;

    move-result-object p0

    new-instance v1, LU5;

    const/4 v2, 0x7

    invoke-direct {v1, p2, p3, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, p0, v0, v1}, Lcom/adapty/Adapty;->openWebPaywall(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_1
    instance-of v1, p0, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;

    if-eqz v1, :cond_2

    check-cast p0, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;

    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;->getValue()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p0

    new-instance v1, LU5;

    const/16 v2, 0x8

    invoke-direct {v1, p2, p3, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, p0, v0, v1}, Lcom/adapty/Adapty;->openWebPaywall(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V

    :cond_2
    return-void
.end method

.method private static final handleOpenWebPaywall$lambda$47$lambda$46$lambda$44(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleOpenWebPaywall$lambda$47$lambda$46$lambda$45(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handlePresentFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_present_flow_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;->getId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LW5;

    const/4 v2, 0x4

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/4 v3, 0x5

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handlePresentView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handlePresentFlowView$lambda$56(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handlePresentFlowView$lambda$57(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handlePresentOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_present_onboarding_view"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/PresentViewArgs;->getId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LW5;

    const/16 v2, 0xa

    invoke-direct {v1, p2, p0, v2}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v2, LW5;

    const/16 v3, 0xb

    invoke-direct {v2, p2, p0, v3}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, p1, v1, v2}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handlePresentOnboardingView(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handlePresentOnboardingView$lambda$65(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handlePresentOnboardingView$lambda$66(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleProfileUpdates()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleProfileUpdates$1;

    invoke-direct {v0, p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleProfileUpdates$1;-><init>(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    invoke-static {v0}, Lcom/adapty/Adapty;->setOnProfileUpdatedListener(Lcom/adapty/listeners/OnProfileUpdatedListener;)V

    return-void
.end method

.method private final handleReportTransaction(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/SetVariationIdArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/SetVariationIdArgs;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetVariationIdArgs;->getTransactionId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    move-object p1, v1

    :cond_4
    if-eqz p1, :cond_5

    sget-object v0, Lcom/adapty/utils/TransactionInfo;->Companion:Lcom/adapty/utils/TransactionInfo$Companion;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetVariationIdArgs;->getTransactionId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adapty/utils/TransactionInfo$Companion;->fromId(Ljava/lang/String;)Lcom/adapty/utils/TransactionInfo;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetVariationIdArgs;->getVariationId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, LU5;

    const/4 v2, 0x6

    invoke-direct {v1, p2, p0, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, p1, v1}, Lcom/adapty/Adapty;->reportTransaction(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_5
    const-string p1, "report_transaction"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleReportTransaction$lambda$39(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 2

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p2, Lcom/adapty/utils/AdaptyResult$Error;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p2, Lcom/adapty/utils/AdaptyResult$Error;

    goto :goto_0

    :cond_0
    move-object p2, v1

    :goto_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    :cond_1
    invoke-direct {p1, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleRestorePurchases(Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    new-instance v0, LU5;

    const/4 v1, 0x4

    invoke-direct {v0, p1, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0}, Lcom/adapty/Adapty;->restorePurchases(Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method

.method private static final handleRestorePurchases$lambda$28(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->adaptyResult(Lcom/adapty/utils/AdaptyResult;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleSetFallback(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/FileLocationArgs;->getValue()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->transformFileLocation:Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    invoke-interface {v0, p1}, Lcom/adapty/internal/crossplatform/FileLocationTransformer;->invoke(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    new-instance v0, LU5;

    const/4 v1, 0x1

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->setFallback(Lcom/adapty/utils/FileLocation;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_4
    :goto_3
    const-string p1, "set_fallback"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleSetFallback$lambda$42(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleSetIntegrationId(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;

    if-nez p1, :cond_3

    const-string p1, "set_integration_identifiers"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    new-instance v0, Lcom/adapty/models/AdaptyIntegrationIdentifier;

    new-instance v1, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;->getKey()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lcom/adapty/models/AdaptyIntegrationIdentifier;-><init>(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V

    new-instance p1, LU5;

    const/16 v1, 0xb

    invoke-direct {p1, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, p1}, Lcom/adapty/Adapty;->setIntegrationIdentifier(Lcom/adapty/models/AdaptyIntegrationIdentifier;Lcom/adapty/utils/ErrorCallback;)V

    return-void
.end method

.method private static final handleSetIntegrationId$lambda$31(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleSetLogLevel(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/SetLogLevelArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/SetLogLevelArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/SetLogLevelArgs;->getValue()Lcom/adapty/utils/AdaptyLogLevel;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    invoke-static {p1}, Lcom/adapty/Adapty;->setLogLevel(Lcom/adapty/utils/AdaptyLogLevel;)V

    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_4
    :goto_3
    const-string p1, "set_log_level"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleShowDialog(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ui/ShowDialogArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ui/ShowDialogArgs;

    if-nez p1, :cond_3

    const-string p1, "adapty_ui_show_dialog"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/ShowDialogArgs;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/ShowDialogArgs;->getConfiguration()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;

    move-result-object p1

    new-instance v2, LU5;

    const/16 v3, 0x14

    invoke-direct {v2, p2, p0, v3}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    new-instance v3, LW5;

    const/16 v4, 0xc

    invoke-direct {v3, p2, p0, v4}, LW5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-virtual {v0, v1, p1, v2, v3}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->handleShowDialog(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V

    return-void
.end method

.method private static final handleShowDialog$lambda$78(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "action"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->success(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleShowDialog$lambda$79(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleUiEvents()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    new-instance v1, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;

    invoke-direct {v1, p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler$handleUiEvents$1;-><init>(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    invoke-virtual {v0, v1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->setUiEventsObserver(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final handleUpdateAttribution(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/UpdateAttributionArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/UpdateAttributionArgs;

    if-nez p1, :cond_3

    const-string p1, "update_attribution_data"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/UpdateAttributionArgs;->getAttribution()Ljava/util/Map;

    move-result-object v0

    new-instance v1, Lcom/adapty/models/AdaptyAttributionSource;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/UpdateAttributionArgs;->getSource()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lcom/adapty/models/AdaptyAttributionSource;-><init>(Ljava/lang/String;)V

    new-instance p1, LU5;

    const/4 v2, 0x2

    invoke-direct {p1, p2, p0, v2}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {v0, v1, p1}, Lcom/adapty/Adapty;->updateAttribution(Ljava/util/Map;Lcom/adapty/models/AdaptyAttributionSource;Lcom/adapty/utils/ErrorCallback;)V

    return-void
.end method

.method private static final handleUpdateAttribution$lambda$33(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private final handleUpdateProfile(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/UpdateProfileArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/UpdateProfileArgs;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/UpdateProfileArgs;->getParams()Lcom/adapty/models/AdaptyProfileParameters;

    move-result-object v0

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    move-object p1, v1

    :goto_3
    if-nez p1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/UpdateProfileArgs;->getParams()Lcom/adapty/models/AdaptyProfileParameters;

    move-result-object p1

    new-instance v0, LU5;

    const/16 v1, 0x10

    invoke-direct {v0, p2, p0, v1}, LU5;-><init>(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;I)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->updateProfile(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_5
    :goto_4
    const-string p1, "update_profile"

    const/4 v0, 0x2

    invoke-static {p0, p1, v1, v0, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method private static final handleUpdateProfile$lambda$36(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 1

    const-string v0, "$onResult"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->emptyResultOrError(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic i(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissOnboardingView$lambda$68(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void
.end method

.method public static synthetic j(Lcom/adapty/internal/crossplatform/WebPaywallArgs;Landroid/app/Activity;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleOpenWebPaywall$lambda$47$lambda$46(Lcom/adapty/internal/crossplatform/WebPaywallArgs;Landroid/app/Activity;Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V

    return-void
.end method

.method public static synthetic k(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissFlowView$lambda$60(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void
.end method

.method public static synthetic l(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleSetFallback$lambda$42(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic m(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentOnboardingView$lambda$65(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;LTi2;)V

    return-void
.end method

.method private final methodNotFoundError(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const-string v0, "Method "

    const-string v2, " not found"

    invoke-static {v0, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-static/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toErrorJson(AdaptyErrorC\u2026d $methodName not found\")"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public static synthetic methodNotFoundError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->methodNotFoundError(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic n(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleIdentify$lambda$5(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method public static synthetic o(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetFlow$lambda$11(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic p(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetProfile$lambda$29(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method private final parseObserverModeArgs(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    instance-of v2, p1, Ljava/lang/String;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p1, v1

    :goto_2
    check-cast p1, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ObserverModeRequestArgs;->getEventId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_3

    goto :goto_3

    :cond_3
    move-object p1, v1

    :goto_3
    if-eqz p1, :cond_4

    move-object v1, p1

    goto :goto_4

    :cond_4
    const/4 p1, 0x2

    invoke-static {p0, p2, v1, p1, v1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->callParameterError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p3, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    :goto_4
    return-object v1
.end method

.method public static synthetic q(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateOnboardingView$lambda$62(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;)V

    return-void
.end method

.method public static synthetic r(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleShowDialog$lambda$79(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)V

    return-void
.end method

.method public static synthetic s(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateWebPaywallUrl$lambda$50(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method private final success()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->successJson()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final success(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toSuccessJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toSuccessJson(value)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final successJson()Ljava/lang/String;
    .locals 1

    const-string v0, "{\"success\":true}"

    return-object v0
.end method

.method public static synthetic t(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetFlowForDefaultAudience$lambda$14(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method private final toErrorJson(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 14
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 16
    new-instance v1, Lkotlin/Pair;

    const-string v2, "adapty_code"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    new-instance p1, Lkotlin/Pair;

    const-string v2, "message"

    invoke-direct {p1, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    filled-new-array {v1, p1}, [Lkotlin/Pair;

    move-result-object p1

    .line 19
    invoke-static {p1}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object p1

    if-eqz p3, :cond_0

    .line 20
    const-string p2, "detail"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    :cond_0
    new-instance p2, Lkotlin/Pair;

    const-string p3, "error"

    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    invoke-static {p2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final toErrorJson(Lcom/adapty/errors/AdaptyError;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    .line 2
    new-instance v1, Lkotlin/Pair;

    const-string v2, "error"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3
    invoke-static {v1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final toErrorJson(Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    .line 6
    new-instance v1, Lkotlin/Pair;

    const-string v2, "adapty_code"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    new-instance p1, Lkotlin/Pair;

    const-string v2, "message"

    invoke-direct {p1, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    filled-new-array {v1, p1}, [Lkotlin/Pair;

    move-result-object p1

    .line 9
    invoke-static {p1}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object p1

    if-eqz p3, :cond_0

    .line 10
    const-string p2, "detail"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    :cond_0
    new-instance p2, Lkotlin/Pair;

    const-string p3, "error"

    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    invoke-static {p2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic toErrorJson$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic toErrorJson$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson(Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final toSuccessJson(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->serializationHelper:Lcom/adapty/internal/crossplatform/SerializationHelper;

    new-instance v1, Lkotlin/Pair;

    const-string v2, "success"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic u(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleSetIntegrationId$lambda$31(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyError;)V

    return-void
.end method

.method private final uiBridgeError(Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;)Ljava/lang/String;
    .locals 6

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;->getRawCode()I

    move-result v1

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;->getMessage()Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-static/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toErrorJson(bridgeError.\u2026ode, bridgeError.message)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final unsupportedMethodError(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->WRONG_PARAMETER:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-static/range {v0 .. v5}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->toErrorJson$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/errors/AdaptyErrorCode;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toErrorJson(AdaptyErrorC\u2026WRONG_PARAMETER, message)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public static synthetic v(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetOnboarding$lambda$19(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic w(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetPaywallProducts$lambda$16(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic x(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleShowDialog$lambda$78(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic y(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleRestorePurchases$lambda$28(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method

.method public static synthetic z(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateFlowView$lambda$53(Lcom/adapty/internal/crossplatform/ResultCallback;Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;)V

    return-void
.end method


# virtual methods
.method public final getActivity()Lcom/adapty/internal/crossplatform/ActivityProvider;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    return-object v0
.end method

.method public final getOnNewEvent()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/EventCallback<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->onNewEvent:Ljava/util/Map;

    return-object v0
.end method

.method public final handleOpenUrl(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V
    .locals 2

    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "presentation"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    invoke-interface {v0}, Lcom/adapty/internal/crossplatform/ActivityProvider;->invoke()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->urlHandler:Lcom/adapty/internal/crossplatform/UrlHandler;

    invoke-virtual {v1, v0, p1, p2}, Lcom/adapty/internal/crossplatform/UrlHandler;->openUrl(Landroid/app/Activity;Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V

    :cond_0
    return-void
.end method

.method public final onMethodCall(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/crossplatform/ResultCallback<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onResult"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object p2

    const/4 v0, 0x0

    :try_start_0
    instance-of v1, p1, Ljava/lang/String;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_2

    const-class v2, Lcom/adapty/internal/crossplatform/MethodArg;

    invoke-virtual {p2, v1, v2}, Lcom/adapty/internal/crossplatform/SerializationHelper;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    :cond_2
    move-object p2, v0

    :goto_2
    check-cast p2, Lcom/adapty/internal/crossplatform/MethodArg;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/MethodArg;->getMethod()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_3
    move-object p2, v0

    :goto_3
    if-nez p2, :cond_4

    const/4 p1, 0x1

    invoke-static {p0, v0, p1, v0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->methodNotFoundError$default(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p3, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_4

    :sswitch_0
    const-string v0, "get_flow"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_4

    :cond_5
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetFlow(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1
    const-string p1, "restore_purchases"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto/16 :goto_4

    :cond_6
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleRestorePurchases(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_2
    const-string v0, "create_web_paywall_url"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto/16 :goto_4

    :cond_7
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateWebPaywallUrl(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_3
    const-string v0, "flow_view_did_answer_permission"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto/16 :goto_4

    :cond_8
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleFlowViewDidAnswerPermission(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_4
    const-string v0, "adapty_ui_dismiss_onboarding_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto/16 :goto_4

    :cond_9
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_5
    const-string v0, "open_web_paywall"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto/16 :goto_4

    :cond_a
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleOpenWebPaywall(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_6
    const-string v0, "get_paywall_products"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto/16 :goto_4

    :cond_b
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetPaywallProducts(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_7
    const-string v0, "observer_restore_did_start"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    goto/16 :goto_4

    :cond_c
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleObserverRestoreDidStart(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_8
    const-string v0, "update_attribution_data"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    goto/16 :goto_4

    :cond_d
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUpdateAttribution(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_9
    const-string p1, "get_sdk_version"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_e

    goto/16 :goto_4

    :cond_e
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetSdkVersion(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_a
    const-string v0, "set_fallback"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    goto/16 :goto_4

    :cond_f
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleSetFallback(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_b
    const-string v0, "log_show_flow"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    goto/16 :goto_4

    :cond_10
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleLogShowFlow(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_c
    const-string v0, "observer_purchase_did_finish"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    goto/16 :goto_4

    :cond_11
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleObserverPurchaseDidFinish(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_d
    const-string v0, "report_transaction"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    goto/16 :goto_4

    :cond_12
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleReportTransaction(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_e
    const-string v0, "get_onboarding_for_default_audience"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    goto/16 :goto_4

    :cond_13
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetOnboardingForDefaultAudience(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_f
    const-string v0, "adapty_ui_create_flow_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    goto/16 :goto_4

    :cond_14
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_10
    const-string v0, "identify"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    goto/16 :goto_4

    :cond_15
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleIdentify(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_11
    const-string p1, "get_profile"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_16

    goto/16 :goto_4

    :cond_16
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetProfile(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_12
    const-string v0, "adapty_ui_dismiss_flow_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    goto/16 :goto_4

    :cond_17
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleDismissFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_13
    const-string v0, "adapty_ui_open_url"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    goto/16 :goto_4

    :cond_18
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleAdaptyUiOpenUrl(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_14
    const-string v0, "observer_restore_did_finish"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    goto/16 :goto_4

    :cond_19
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleObserverRestoreDidFinish(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_15
    const-string v0, "set_log_level"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    goto/16 :goto_4

    :cond_1a
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleSetLogLevel(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_16
    const-string v0, "get_flow_for_default_audience"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    goto/16 :goto_4

    :cond_1b
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetFlowForDefaultAudience(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_17
    const-string p1, "get_current_installation_status"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1c

    goto/16 :goto_4

    :cond_1c
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetCurrentInstallationStatus(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_18
    const-string v0, "observer_purchase_did_start"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    goto/16 :goto_4

    :cond_1d
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleObserverPurchaseDidStart(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_19
    const-string p1, "logout"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1e

    goto/16 :goto_4

    :cond_1e
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleLogout(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1a
    const-string p1, "is_activated"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1f

    goto/16 :goto_4

    :cond_1f
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleIsActivated(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1b
    const-string v0, "set_integration_identifiers"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    goto/16 :goto_4

    :cond_20
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleSetIntegrationId(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1c
    const-string v0, "get_onboarding"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_21

    goto/16 :goto_4

    :cond_21
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleGetOnboarding(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1d
    const-string p1, "adapty_ui_request_app_review"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_22

    goto :goto_4

    :cond_22
    invoke-direct {p0, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleAdaptyUiRequestAppReview(Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto/16 :goto_5

    :sswitch_1e
    const-string v0, "adapty_ui_create_onboarding_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    goto :goto_4

    :cond_23
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleCreateOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_1f
    const-string v0, "update_profile"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    goto :goto_4

    :cond_24
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleUpdateProfile(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_20
    const-string v0, "adapty_ui_present_flow_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_25

    goto :goto_4

    :cond_25
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentFlowView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_21
    const-string v0, "adapty_ui_show_dialog"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_26

    goto :goto_4

    :cond_26
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleShowDialog(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_22
    const-string v0, "activate"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    goto :goto_4

    :cond_27
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleActivate(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_23
    const-string v0, "adapty_ui_present_onboarding_view"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    goto :goto_4

    :cond_28
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handlePresentOnboardingView(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    goto :goto_5

    :sswitch_24
    const-string v0, "make_purchase"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    :goto_4
    invoke-direct {p0, p2}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->methodNotFoundError(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p3, p1}, Lcom/adapty/internal/crossplatform/ResultCallback;->invoke(Ljava/lang/Object;)V

    goto :goto_5

    :cond_29
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->handleMakePurchase(Ljava/lang/Object;Lcom/adapty/internal/crossplatform/ResultCallback;)V

    :goto_5
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7e0803ce -> :sswitch_24
        -0x705bb63e -> :sswitch_23
        -0x62b42b0d -> :sswitch_22
        -0x5f1ef8b9 -> :sswitch_21
        -0x59003eb1 -> :sswitch_20
        -0x55de6fcd -> :sswitch_1f
        -0x53e9f997 -> :sswitch_1e
        -0x49f71e37 -> :sswitch_1d
        -0x4772d55c -> :sswitch_1c
        -0x458125de -> :sswitch_1b
        -0x41f71b04 -> :sswitch_1a
        -0x4167ea76 -> :sswitch_19
        -0x40ff9513 -> :sswitch_18
        -0x407dc398 -> :sswitch_17
        -0x3641d640 -> :sswitch_16
        -0x2acabcd4 -> :sswitch_15
        -0x28625153 -> :sswitch_14
        -0x24c60f63 -> :sswitch_13
        -0x24aabba2 -> :sswitch_12
        -0xde1f640 -> :sswitch_11
        -0x81790f4 -> :sswitch_10
        -0x7f638ca -> :sswitch_f
        0xa5db3 -> :sswitch_e
        0x49f5853 -> :sswitch_d
        0xa48b768 -> :sswitch_c
        0x13198df5 -> :sswitch_b
        0x1713ea1f -> :sswitch_a
        0x1b9f426a -> :sswitch_9
        0x27de4420 -> :sswitch_8
        0x393cf708 -> :sswitch_7
        0x47821e5a -> :sswitch_6
        0x4922f212 -> :sswitch_5
        0x5a090591 -> :sswitch_4
        0x5c1ad0c7 -> :sswitch_3
        0x729e6474 -> :sswitch_2
        0x72e00f21 -> :sswitch_1
        0x75cb5077 -> :sswitch_0
    .end sparse-switch
.end method

.method public final parseJsonArgument$crossplatform_release(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    const/4 v0, 0x0

    :try_start_0
    instance-of v1, p1, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_1

    goto :goto_1

    :cond_1
    move-object p1, v0

    :goto_1
    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {}, Lbz0;->c0()V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_3
    :goto_2
    return-object v0
.end method

.method public final setActivity(Lcom/adapty/internal/crossplatform/ActivityProvider;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->activity:Lcom/adapty/internal/crossplatform/ActivityProvider;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyCallHandler;->uiHelper:Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->setActivity(Lcom/adapty/internal/crossplatform/ActivityProvider;)V

    return-void
.end method
