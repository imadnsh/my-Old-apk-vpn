.class public abstract LN32;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LRc0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LRc0;

    const-string v1, "kotlin.suspend"

    invoke-direct {v0, v1}, LRc0;-><init>(Ljava/lang/String;)V

    sput-object v0, LN32;->a:LRc0;

    new-instance v0, Llt;

    sget-object v1, LGZ1;->l:LRc0;

    const-string v2, "suspend"

    invoke-static {v2}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Llt;-><init>(LRc0;Lo41;)V

    return-void
.end method
