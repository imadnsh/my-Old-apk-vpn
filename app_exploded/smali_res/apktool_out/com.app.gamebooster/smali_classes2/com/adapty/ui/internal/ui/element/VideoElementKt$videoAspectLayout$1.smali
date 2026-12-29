.class final Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/VideoElementKt;->videoAspectLayout(Lh11;FZLp7;LbJ0;)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "LpX0;",
        "LiX0;",
        "measurable",
        "LqE;",
        "constraints",
        "LoX0;",
        "invoke-3p2s80s",
        "(LpX0;LiX0;J)LoX0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $alignment:Lp7;

.field final synthetic $cover:Z

.field final synthetic $layoutDirection:LbJ0;

.field final synthetic $ratio:F


# direct methods
.method public constructor <init>(FZLp7;LbJ0;)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$ratio:F

    iput-boolean p2, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$cover:Z

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$alignment:Lp7;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$layoutDirection:LbJ0;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LpX0;

    check-cast p2, LiX0;

    check-cast p3, LqE;

    iget-wide v0, p3, LqE;->a:J

    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final invoke-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 11

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurable"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, p4}, LqE;->d(J)Z

    move-result v0

    invoke-static {p3, p4}, LqE;->c(J)Z

    move-result v1

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v2

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p3

    const/4 p4, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    if-eqz v1, :cond_2

    int-to-float v4, v2

    iget v5, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$ratio:F

    div-float/2addr v4, v5

    iget-boolean v6, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$cover:Z

    int-to-float v7, p3

    cmpl-float v8, v4, v7

    if-ltz v8, :cond_0

    move v8, p4

    goto :goto_0

    :cond_0
    move v8, v3

    :goto_0
    if-ne v6, v8, :cond_1

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    :goto_1
    move v5, v4

    move v4, v2

    goto :goto_3

    :cond_1
    mul-float/2addr v7, v5

    invoke-static {v7}, Lfk0;->l0(F)I

    move-result v4

    :goto_2
    move v5, p3

    goto :goto_3

    :cond_2
    if-eqz v0, :cond_3

    int-to-float v4, v2

    iget v5, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$ratio:F

    div-float/2addr v4, v5

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    int-to-float v4, p3

    iget v5, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$ratio:F

    mul-float/2addr v4, v5

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    goto :goto_2

    :cond_4
    move v4, v3

    move v5, v4

    :goto_3
    const/16 v6, 0x7ffe

    invoke-static {v4, v3, v6}, Lfk0;->r(III)I

    move-result v4

    invoke-static {v5, v3, v6}, Lfk0;->r(III)I

    move-result v5

    if-ltz v4, :cond_5

    move v6, p4

    goto :goto_4

    :cond_5
    move v6, v3

    :goto_4
    if-ltz v5, :cond_6

    goto :goto_5

    :cond_6
    move p4, v3

    :goto_5
    and-int/2addr p4, v6

    if-nez p4, :cond_7

    const-string p4, "width and height must be >= 0"

    invoke-static {p4}, Luw0;->a(Ljava/lang/String;)V

    :cond_7
    invoke-static {v4, v4, v5, v5}, LtE;->h(IIII)J

    move-result-wide v3

    invoke-interface {p2, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v6

    if-eqz v0, :cond_8

    :goto_6
    move v8, v2

    goto :goto_7

    :cond_8
    iget v2, v6, Leo1;->a:I

    goto :goto_6

    :goto_7
    if-eqz v1, :cond_9

    :goto_8
    move v9, p3

    goto :goto_9

    :cond_9
    iget p3, v6, Leo1;->b:I

    goto :goto_8

    :goto_9
    new-instance v5, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$alignment:Lp7;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1;->$layoutDirection:LbJ0;

    invoke-direct/range {v5 .. v10}, Lcom/adapty/ui/internal/ui/element/VideoElementKt$videoAspectLayout$1$1;-><init>(Leo1;Lp7;IILbJ0;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, v8, v9, p2, v5}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method
