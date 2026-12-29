.class final Lcom/adapty/ui/internal/ui/ClipToShapeNode;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LHW;
.implements LNC;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0007R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u000c\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/ClipToShapeNode;",
        "Lg11;",
        "LHW;",
        "LNC;",
        "LAS1;",
        "shape",
        "<init>",
        "(LAS1;)V",
        "LKE;",
        "LTi2;",
        "draw",
        "(LKE;)V",
        "LAS1;",
        "getShape",
        "()LAS1;",
        "setShape",
        "",
        "useCustomClip",
        "Ljava/lang/Boolean;",
        "cachedShape",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private cachedShape:LAS1;

.field private shape:LAS1;

.field private useCustomClip:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(LAS1;)V
    .locals 1

    const-string v0, "shape"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    return-void
.end method


# virtual methods
.method public draw(LKE;)V
    .locals 10

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LTC;->h:LD02;

    invoke-static {p0, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcR;

    sget-object v1, LTC;->n:LD02;

    invoke-static {p0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LbJ0;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->cachedShape:LAS1;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    iput-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->cachedShape:LAS1;

    const/high16 v3, 0x42c80000    # 100.0f

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v6, v3

    const/16 v3, 0x20

    shl-long v3, v4, v3

    const-wide v8, 0xffffffffL

    and-long v5, v6, v8

    or-long/2addr v3, v5

    invoke-interface {v2, v3, v4, v1, v0}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v2

    instance-of v2, v2, Lsh1;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->useCustomClip:Ljava/lang/Boolean;

    :cond_0
    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->useCustomClip:Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    check-cast p1, LwJ0;

    iget-object v3, p1, LwJ0;->a:Lvu;

    invoke-interface {v3}, LIW;->b()J

    move-result-wide v4

    invoke-interface {v2, v4, v5, v1, v0}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.graphics.Outline.Generic"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsh1;

    iget-object v0, v0, Lsh1;->a:Lkm1;

    iget-object v1, v3, Lvu;->b:LHS;

    invoke-virtual {v1}, LHS;->B()Ltu;

    move-result-object v1

    invoke-interface {v1}, Ltu;->n()V

    invoke-interface {v1, v0}, Ltu;->b(Lkm1;)V

    invoke-virtual {p1}, LwJ0;->a()V

    invoke-interface {v1}, Ltu;->h()V

    return-void

    :cond_1
    check-cast p1, LwJ0;

    invoke-virtual {p1}, LwJ0;->a()V

    return-void
.end method

.method public final getShape()LAS1;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    return-object v0
.end method

.method public bridge synthetic onDensityChange()V
    .locals 0

    return-void
.end method

.method public bridge synthetic onLayoutDirectionChange()V
    .locals 0

    return-void
.end method

.method public bridge synthetic onMeasureResultChanged()V
    .locals 0

    return-void
.end method

.method public final setShape(LAS1;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ClipToShapeNode;->shape:LAS1;

    return-void
.end method
