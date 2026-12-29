.class final Landroidx/compose/foundation/layout/FillElement;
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
        "Landroidx/compose/foundation/layout/FillElement;",
        "Ll11;",
        "LI70;",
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

.field public final b:F

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LbU;FLjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    iput p2, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    iput-object p3, p0, Landroidx/compose/foundation/layout/FillElement;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LI70;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    iput-object v1, v0, LI70;->a:LbU;

    iget v1, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    iput v1, v0, LI70;->b:F

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/layout/FillElement;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Landroidx/compose/foundation/layout/FillElement;

    iget-object v1, p1, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    iget-object v3, p0, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    if-eq v3, v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    iget p1, p1, Landroidx/compose/foundation/layout/FillElement;->b:F

    cmpg-float p1, v1, p1

    if-nez p1, :cond_3

    return v0

    :cond_3
    return v2
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/foundation/layout/FillElement;->c:Ljava/lang/String;

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget v0, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "fraction"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LI70;

    iget-object v0, p0, Landroidx/compose/foundation/layout/FillElement;->a:LbU;

    iput-object v0, p1, LI70;->a:LbU;

    iget v0, p0, Landroidx/compose/foundation/layout/FillElement;->b:F

    iput v0, p1, LI70;->b:F

    return-void
.end method
