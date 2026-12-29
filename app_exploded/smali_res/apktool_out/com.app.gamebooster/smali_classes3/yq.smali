.class final Lyq;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lyq;",
        "Ll11;",
        "LBq;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Lxq;


# direct methods
.method public constructor <init>(Lxq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lyq;->a:Lxq;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LBq;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Lyq;->a:Lxq;

    iput-object v1, v0, LBq;->a:Lxq;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lyq;

    if-eqz v0, :cond_0

    check-cast p1, Lyq;

    iget-object p1, p1, Lyq;->a:Lxq;

    iget-object v0, p0, Lyq;->a:Lxq;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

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
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lyq;->a:Lxq;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "bringIntoViewRequester"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget-object v1, p0, Lyq;->a:Lxq;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LBq;

    iget-object v0, p1, LBq;->a:Lxq;

    instance-of v1, v0, LAq;

    if-eqz v1, :cond_0

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LAq;

    iget-object v0, v0, LAq;->a:LX31;

    invoke-virtual {v0, p1}, LX31;->k(Ljava/lang/Object;)Z

    :cond_0
    iget-object v0, p0, Lyq;->a:Lxq;

    instance-of v1, v0, LAq;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LAq;

    iget-object v1, v1, LAq;->a:LX31;

    invoke-virtual {v1, p1}, LX31;->b(Ljava/lang/Object;)V

    :cond_1
    iput-object v0, p1, LBq;->a:Lxq;

    return-void
.end method
