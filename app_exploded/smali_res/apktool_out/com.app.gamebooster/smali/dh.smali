.class public final Ldh;
.super Ll11;
.source "SourceFile"

# interfaces
.implements LMP1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;",
        "LMP1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Ldh;",
        "Ll11;",
        "LaG;",
        "LMP1;",
        "ui"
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
.field public final a:Z

.field public final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Ldh;->a:Z

    iput-object p1, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final b()LKP1;
    .locals 2

    new-instance v0, LKP1;

    invoke-direct {v0}, LKP1;-><init>()V

    iget-boolean v1, p0, Ldh;->a:Z

    iput-boolean v1, v0, LKP1;->c:Z

    iget-object v1, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final create()Lg11;
    .locals 4

    new-instance v0, LaG;

    const/4 v1, 0x0

    iget-object v2, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    iget-boolean v3, p0, Ldh;->a:Z

    invoke-direct {v0, v3, v1, v2}, LaG;-><init>(ZZLkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, Ldh;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Ldh;

    iget-boolean v0, p1, Ldh;->a:Z

    iget-boolean v1, p0, Ldh;->a:Z

    if-eq v1, v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    iget-object p1, p1, Ldh;->b:Lkotlin/jvm/functions/Function1;

    if-eq v0, p1, :cond_3

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_3
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-boolean v0, p0, Ldh;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 3

    const-string v0, "semantics"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object v0, p1, Lcx0;->c:Loi;

    iget-boolean v1, p0, Ldh;->a:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "mergeDescendants"

    invoke-virtual {v0, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ldh;->b()LKP1;

    move-result-object v0

    invoke-static {p1, v0}, LNP1;->a(Lcx0;LKP1;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LaG;

    iget-boolean v0, p0, Ldh;->a:Z

    iput-boolean v0, p1, LaG;->a:Z

    iget-object v0, p0, Ldh;->b:Lkotlin/jvm/functions/Function1;

    iput-object v0, p1, LaG;->c:Lkotlin/jvm/functions/Function1;

    return-void
.end method
