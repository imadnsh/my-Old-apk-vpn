.class final Li6;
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
        "Li6;",
        "Ll11;",
        "Lj6;",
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
.field public final a:Lhq;


# direct methods
.method public constructor <init>(Lhq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li6;->a:Lhq;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 4

    new-instance v0, Lj6;

    invoke-direct {v0}, LLQ;-><init>()V

    iget-object v1, p0, Li6;->a:Lhq;

    iput-object v1, v0, Lj6;->c:Lhq;

    new-instance v1, Lh6;

    new-instance v2, Lk0;

    const/4 v3, 0x6

    invoke-direct {v2, v0, v3}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v1}, Lg11;-><init>()V

    iput-object v2, v1, Lh6;->a:Lk0;

    invoke-virtual {v0, v1}, LLQ;->r0(LJQ;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Li6;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Li6;

    iget-object p1, p1, Li6;->a:Lhq;

    iget-object v0, p0, Li6;->a:Lhq;

    if-eq v0, p1, :cond_2

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Li6;->a:Lhq;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "addTextContextMenuDataComponentsWithResources"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "builder"

    iget-object v1, p0, Li6;->a:Lhq;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, Lj6;

    iget-object v0, p0, Li6;->a:Lhq;

    iput-object v0, p1, Lj6;->c:Lhq;

    return-void
.end method
