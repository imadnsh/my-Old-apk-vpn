.class public final Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;
.super Lpf2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory;->create(LTi0;LRg2;)Lpf2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpf2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000b\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1",
        "Lpf2;",
        "Lcom/adapty/utils/AdaptyResult;",
        "LHC0;",
        "out",
        "value",
        "LTi2;",
        "write",
        "(LHC0;Lcom/adapty/utils/AdaptyResult;)V",
        "LpC0;",
        "in",
        "read",
        "(LpC0;)Lcom/adapty/utils/AdaptyResult;",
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


# instance fields
.field final synthetic $elementAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $errorAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field

.field final synthetic $successAdapter:Lpf2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpf2;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lpf2;Lpf2;Lpf2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lpf2;",
            "Lpf2;",
            "Lpf2;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$successAdapter:Lpf2;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$errorAdapter:Lpf2;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public read(LpC0;)Lcom/adapty/utils/AdaptyResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpC0;",
            ")",
            "Lcom/adapty/utils/AdaptyResult<",
            "*>;"
        }
    .end annotation

    .line 1
    const-string v0, "in"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public bridge synthetic read(LpC0;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->read(LpC0;)Lcom/adapty/utils/AdaptyResult;

    move-result-object p1

    return-object p1
.end method

.method public write(LHC0;Lcom/adapty/utils/AdaptyResult;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHC0;",
            "Lcom/adapty/utils/AdaptyResult<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "out"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v1, p2, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$successAdapter:Lpf2;

    invoke-virtual {v1, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object v1

    invoke-virtual {v1}, LPB0;->j()LgC0;

    move-result-object v1

    .line 3
    invoke-virtual {v1, v0}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object v0

    .line 4
    const-string v2, "success"

    invoke-virtual {v1, v2, v0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    .line 5
    check-cast p2, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p2}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_1

    const/4 p2, 0x1

    .line 6
    iput-boolean p2, p1, LHC0;->k:Z

    goto :goto_0

    .line 7
    :cond_0
    instance-of v0, p2, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$errorAdapter:Lpf2;

    invoke-virtual {v0, p2}, Lpf2;->toJsonTree(Ljava/lang/Object;)LPB0;

    move-result-object p2

    invoke-virtual {p2}, LPB0;->j()LgC0;

    move-result-object v1

    .line 8
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->$elementAdapter:Lpf2;

    invoke-virtual {p2, p1, v1}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    .line 9
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public bridge synthetic write(LHC0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/adapty/utils/AdaptyResult;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory$create$result$1;->write(LHC0;Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method
