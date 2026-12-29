.class final Ls72;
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
        "Ls72;",
        "Ll11;",
        "Lu72;",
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
.field public final a:LhL1;

.field public final b:Lg82;

.field public final c:Lh82;

.field public final d:LbG;


# direct methods
.method public constructor <init>(LhL1;Lg82;Lh82;LbG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls72;->a:LhL1;

    iput-object p2, p0, Ls72;->b:Lg82;

    iput-object p3, p0, Ls72;->c:Lh82;

    iput-object p4, p0, Ls72;->d:LbG;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 5

    new-instance v0, Lu72;

    iget-object v1, p0, Ls72;->c:Lh82;

    iget-object v2, p0, Ls72;->d:LbG;

    iget-object v3, p0, Ls72;->a:LhL1;

    iget-object v4, p0, Ls72;->b:Lg82;

    invoke-direct {v0, v3, v4, v1, v2}, Lu72;-><init>(LhL1;Lg82;Lh82;LbG;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Ls72;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Ls72;

    iget-object v0, p1, Ls72;->a:LhL1;

    iget-object v1, p0, Ls72;->a:LhL1;

    if-eq v1, v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, Ls72;->b:Lg82;

    iget-object v1, p1, Ls72;->b:Lg82;

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, Ls72;->c:Lh82;

    iget-object v1, p1, Ls72;->c:Lh82;

    if-eq v0, v1, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, p0, Ls72;->d:LbG;

    iget-object p1, p1, Ls72;->d:LbG;

    if-eq v0, p1, :cond_5

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_5
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Ls72;->a:LhL1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ls72;->b:Lg82;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Ls72;->c:Lh82;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ls72;->d:LbG;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, Lu72;

    iget-object v0, p1, Lu72;->c:LhL1;

    const/4 v1, 0x0

    iput-object v1, v0, LhL1;->a:Ljava/lang/Object;

    iget-object v0, p0, Ls72;->a:LhL1;

    iput-object v0, p1, Lu72;->c:LhL1;

    iput-object p1, v0, LhL1;->a:Ljava/lang/Object;

    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Ltc2;->c:Ltc2;

    goto :goto_0

    :cond_0
    sget-object v1, Ltc2;->b:Ltc2;

    :goto_0
    iput-object v1, v0, LhL1;->b:Ljava/lang/Object;

    iget-object v0, p0, Ls72;->b:Lg82;

    iput-object v0, p1, Lu72;->d:Lg82;

    iget-object v0, p0, Ls72;->c:Lh82;

    iput-object v0, p1, Lu72;->e:Lh82;

    iget-object v0, p0, Ls72;->d:LbG;

    iput-object v0, p1, Lu72;->f:LbG;

    return-void
.end method
