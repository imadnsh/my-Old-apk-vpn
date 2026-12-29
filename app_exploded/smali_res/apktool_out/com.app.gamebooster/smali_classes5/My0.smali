.class public abstract LMy0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/concurrent/ThreadPoolExecutor;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    invoke-virtual {v0}, Lcom/ironsource/h8;->e()Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v0

    sput-object v0, LMy0;->a:Ljava/util/concurrent/ThreadPoolExecutor;

    return-void
.end method
