.class final Landroidx/compose/foundation/layout/d;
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
        "Landroidx/compose/foundation/layout/d;",
        "Ll11;",
        "LCv2;",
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
.field public final a:LbU;

.field public final b:Z

.field public final c:Lkotlin/jvm/functions/Function2;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(LbU;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/layout/d;->a:LbU;

    iput-boolean p2, p0, Landroidx/compose/foundation/layout/d;->b:Z

    iput-object p3, p0, Landroidx/compose/foundation/layout/d;->c:Lkotlin/jvm/functions/Function2;

    iput-object p4, p0, Landroidx/compose/foundation/layout/d;->d:Ljava/lang/Object;

    iput-object p5, p0, Landroidx/compose/foundation/layout/d;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LCv2;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Landroidx/compose/foundation/layout/d;->a:LbU;

    iput-object v1, v0, LCv2;->a:LbU;

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/d;->b:Z

    iput-boolean v1, v0, LCv2;->b:Z

    iget-object v1, p0, Landroidx/compose/foundation/layout/d;->c:Lkotlin/jvm/functions/Function2;

    iput-object v1, v0, LCv2;->c:Lkotlin/jvm/functions/Function2;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const-class v0, Landroidx/compose/foundation/layout/d;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, Landroidx/compose/foundation/layout/d;

    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->a:LbU;

    iget-object v1, p1, Landroidx/compose/foundation/layout/d;->a:LbU;

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d;->b:Z

    iget-boolean v1, p1, Landroidx/compose/foundation/layout/d;->b:Z

    if-eq v0, v1, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->d:Ljava/lang/Object;

    iget-object p1, p1, Landroidx/compose/foundation/layout/d;->d:Ljava/lang/Object;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_5
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->a:LbU;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-boolean v2, p0, Landroidx/compose/foundation/layout/d;->b:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, Landroidx/compose/foundation/layout/d;->d:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->e:Ljava/lang/String;

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "align"

    iget-object v1, p0, Landroidx/compose/foundation/layout/d;->d:Ljava/lang/Object;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "unbounded"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LCv2;

    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->a:LbU;

    iput-object v0, p1, LCv2;->a:LbU;

    iget-boolean v0, p0, Landroidx/compose/foundation/layout/d;->b:Z

    iput-boolean v0, p1, LCv2;->b:Z

    iget-object v0, p0, Landroidx/compose/foundation/layout/d;->c:Lkotlin/jvm/functions/Function2;

    iput-object v0, p1, LCv2;->c:Lkotlin/jvm/functions/Function2;

    return-void
.end method
