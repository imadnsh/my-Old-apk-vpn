.class public final LCw;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LCw;

.field public static final b:Ljava/lang/ThreadLocal;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LCw;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LCw;->a:LCw;

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, LCw;->b:Ljava/lang/ThreadLocal;

    return-void
.end method
