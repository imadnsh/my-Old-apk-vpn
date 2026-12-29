.class public LUq2;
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

    iput-object v0, p0, LUq2;->a:Ljr;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LUq2;->a:Ljr;

    invoke-interface {v0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LMv;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/Exception;

    const-string v1, "WaiterWithValue.wait failed"

    invoke-static {p1}, LNv;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method
