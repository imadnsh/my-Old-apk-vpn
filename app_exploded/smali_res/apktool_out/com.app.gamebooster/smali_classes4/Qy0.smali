.class final LQy0;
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
        "LQy0;",
        "Ll11;",
        "LRy0;",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LRy0;

    sget-object v1, LVy0;->a:LVy0;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LWy0;-><init>(I)V

    iput-object v1, v0, LRy0;->b:LVy0;

    const/4 v1, 0x1

    iput-boolean v1, v0, LRy0;->c:Z

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LQy0;

    if-eqz v1, :cond_1

    check-cast p1, LQy0;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    sget-object p1, LVy0;->a:LVy0;

    return v0
.end method

.method public final hashCode()I
    .locals 2

    sget-object v0, LVy0;->a:LVy0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LRy0;

    sget-object v0, LVy0;->a:LVy0;

    iput-object v0, p1, LRy0;->b:LVy0;

    const/4 v0, 0x1

    iput-boolean v0, p1, LRy0;->c:Z

    return-void
.end method
