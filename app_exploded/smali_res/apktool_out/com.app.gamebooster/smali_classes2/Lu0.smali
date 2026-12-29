.class final LLu0;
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
        "LLu0;",
        "Ll11;",
        "LMu0;",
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
.field public final a:LSx0;

.field public final b:LNu0;


# direct methods
.method public constructor <init>(LSx0;LNu0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLu0;->a:LSx0;

    iput-object p2, p0, LLu0;->b:LNu0;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LMu0;

    iget-object v1, p0, LLu0;->b:LNu0;

    iget-object v2, p0, LLu0;->a:LSx0;

    invoke-interface {v1, v2}, LNu0;->a(LSx0;)LJQ;

    move-result-object v1

    invoke-direct {v0}, LLQ;-><init>()V

    iput-object v1, v0, LMu0;->c:LJQ;

    invoke-virtual {v0, v1}, LLQ;->r0(LJQ;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LLu0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LLu0;

    iget-object v1, p1, LLu0;->a:LSx0;

    iget-object v3, p0, LLu0;->a:LSx0;

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LLu0;->b:LNu0;

    iget-object p1, p1, LLu0;->b:LNu0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LLu0;->a:LSx0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LLu0;->b:LNu0;

    invoke-interface {v1}, LNu0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 3

    const-string v0, "indication"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v1, "interactionSource"

    iget-object v2, p0, LLu0;->a:LSx0;

    invoke-virtual {p1, v2, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LLu0;->b:LNu0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LMu0;

    iget-object v0, p0, LLu0;->b:LNu0;

    iget-object v1, p0, LLu0;->a:LSx0;

    invoke-interface {v0, v1}, LNu0;->a(LSx0;)LJQ;

    move-result-object v0

    iget-object v1, p1, LMu0;->c:LJQ;

    invoke-virtual {p1, v1}, LLQ;->s0(LJQ;)V

    iput-object v0, p1, LMu0;->c:LJQ;

    invoke-virtual {p1, v0}, LLQ;->r0(LJQ;)V

    return-void
.end method
