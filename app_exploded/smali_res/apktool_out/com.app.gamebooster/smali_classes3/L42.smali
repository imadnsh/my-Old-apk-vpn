.class final LL42;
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
        "LL42;",
        "Ll11;",
        "LM42;",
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


# instance fields
.field public final a:LYt2;


# direct methods
.method public constructor <init>(LYt2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL42;->a:LYt2;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LM42;

    sget-object v1, LQF0;->e:Lx80;

    invoke-direct {v0}, Lg11;-><init>()V

    iput-object v1, v0, LM42;->a:Llt2;

    iput-object v1, v0, LM42;->b:Llt2;

    iput-object v1, v0, LM42;->c:Llt2;

    iget-object v1, p0, LL42;->a:LYt2;

    iput-object v1, v0, LM42;->d:LYt2;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LL42;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LL42;

    iget-object p1, p1, LL42;->a:LYt2;

    iget-object v0, p0, LL42;->a:LYt2;

    if-ne v0, p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LL42;->a:LYt2;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LM42;

    iget-object v0, p1, LM42;->d:LYt2;

    iget-object v1, p0, LL42;->a:LYt2;

    if-eq v0, v1, :cond_0

    iput-object v1, p1, LM42;->d:LYt2;

    iget-object v0, p1, LM42;->e:LXt2;

    if-eqz v0, :cond_0

    iget-object v0, v0, LXt2;->c:LHb;

    iget-object v1, p1, LM42;->c:Llt2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iput-object v0, p1, LM42;->c:Llt2;

    invoke-virtual {p1}, LM42;->r0()V

    :cond_0
    return-void
.end method
