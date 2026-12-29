.class public final LeO1;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LeO1;",
        "Ll11;",
        "LDN1;",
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
.field public final a:LHN1;

.field public final b:Z


# direct methods
.method public constructor <init>(LHN1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LeO1;->a:LHN1;

    iput-boolean p2, p0, LeO1;->b:Z

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LDN1;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, LeO1;->a:LHN1;

    iput-object v1, v0, LDN1;->a:LHN1;

    iget-boolean v1, p0, LeO1;->b:Z

    iput-boolean v1, v0, LDN1;->b:Z

    const/4 v1, 0x1

    iput-boolean v1, v0, LDN1;->c:Z

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LeO1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    check-cast p1, LeO1;

    iget-object v0, p1, LeO1;->a:LHN1;

    iget-object v1, p0, LeO1;->a:LHN1;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LeO1;->b:Z

    iget-boolean p1, p1, LeO1;->b:Z

    if-ne v0, p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LeO1;->a:LHN1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LeO1;->b:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "scroll"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "state"

    iget-object v1, p0, LeO1;->a:LHN1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LeO1;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "reverseScrolling"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isVertical"

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LDN1;

    iget-object v0, p0, LeO1;->a:LHN1;

    iput-object v0, p1, LDN1;->a:LHN1;

    iget-boolean v0, p0, LeO1;->b:Z

    iput-boolean v0, p1, LDN1;->b:Z

    const/4 v0, 0x1

    iput-boolean v0, p1, LDN1;->c:Z

    return-void
.end method
