.class public final LSq2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljr;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x6

    const/4 v2, -0x1

    invoke-static {v2, v1, v0}, Luh0;->a(IILcr;)Ljr;

    move-result-object v0

    iput-object v0, p0, LSq2;->a:Ljr;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LSq2;->a:Ljr;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LMv;

    if-nez v1, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/lang/Exception;

    const-string v2, "Waiter.wait failed"

    invoke-static {v0}, LNv;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method
