.class final Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1;->invoke(LXB;I)V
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $activeTrackColor:J

.field final synthetic $fraction:F


# direct methods
.method public constructor <init>(FJ)V
    .locals 0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;->$fraction:F

    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;->$activeTrackColor:J

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LbW1;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;->invoke(LbW1;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LbW1;LXB;I)V
    .locals 11

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x51

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    .line 2
    move-object p1, p2

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object p1, Le11;->a:Le11;

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    .line 5
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getTrackHeight$p()F

    move-result v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    .line 6
    iget v1, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;->$fraction:F

    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/element/SliderElement$toComposable$1$3;->$activeTrackColor:J

    .line 7
    sget-object v4, LyV0;->b:LDn;

    const/4 v5, 0x0

    .line 8
    invoke-static {v5, v4}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v4

    .line 9
    invoke-static {p2}, Lrh0;->y(LXB;)I

    move-result v6

    .line 10
    move-object v7, p2

    check-cast v7, LfC;

    .line 11
    invoke-virtual {v7}, LfC;->l()Lsn1;

    move-result-object v8

    .line 12
    invoke-static {p2, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    .line 13
    sget-object v9, LUB;->S8:LTB;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v9, LTB;->b:LQC;

    .line 15
    invoke-virtual {v7}, LfC;->c0()V

    .line 16
    iget-boolean v10, v7, LfC;->S:Z

    if-eqz v10, :cond_2

    .line 17
    invoke-virtual {v7, v9}, LfC;->k(Lte0;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-virtual {v7}, LfC;->m0()V

    .line 19
    :goto_1
    sget-object v9, LTB;->f:LAb;

    .line 20
    invoke-static {p2, v4, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 21
    sget-object v4, LTB;->e:LAb;

    .line 22
    invoke-static {p2, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 23
    sget-object v4, LTB;->g:LAb;

    .line 24
    iget-boolean v8, v7, LfC;->S:Z

    if-nez v8, :cond_3

    .line 25
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    .line 26
    :cond_3
    invoke-static {v6, v7, v6, v4}, LLz;->s(ILfC;ILAb;)V

    .line 27
    :cond_4
    sget-object v4, LTB;->d:LAb;

    .line 28
    invoke-static {p2, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 29
    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p3

    .line 30
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getTrackHeight$p()F

    move-result v0

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p3

    .line 31
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getInactiveTrackColor$p()J

    move-result-wide v8

    .line 32
    sget-object v0, LTJ1;->a:LSJ1;

    .line 33
    invoke-static {p3, v8, v9, v0}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p3

    .line 34
    invoke-static {p3, p2, v5}, Lbq;->a(Lh11;LXB;I)V

    .line 35
    invoke-static {p1, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object p1

    .line 36
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/SliderElementKt;->access$getTrackHeight$p()F

    move-result p3

    invoke-static {p1, p3}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object p1

    .line 37
    invoke-static {p1, v2, v3, v0}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    .line 38
    invoke-static {p1, p2, v5}, Lbq;->a(Lh11;LXB;I)V

    const/4 p1, 0x1

    .line 39
    invoke-virtual {v7, p1}, LfC;->p(Z)V

    return-void
.end method
