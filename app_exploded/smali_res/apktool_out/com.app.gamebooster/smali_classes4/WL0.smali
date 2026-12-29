.class public final synthetic LWL0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LrM0;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:LVE1;

.field public final synthetic e:LTE1;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:LWE1;

.field public final synthetic i:I

.field public final synthetic j:LYE1;


# direct methods
.method public synthetic constructor <init>(LrM0;IFLVE1;LTE1;ZFLWE1;ILYE1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWL0;->a:LrM0;

    iput p2, p0, LWL0;->b:I

    iput p3, p0, LWL0;->c:F

    iput-object p4, p0, LWL0;->d:LVE1;

    iput-object p5, p0, LWL0;->e:LTE1;

    iput-boolean p6, p0, LWL0;->f:Z

    iput p7, p0, LWL0;->g:F

    iput-object p8, p0, LWL0;->h:LWE1;

    iput p9, p0, LWL0;->i:I

    iput-object p10, p0, LWL0;->j:LYE1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Lhd;

    iget-object v0, p0, LWL0;->a:LrM0;

    iget v1, p0, LWL0;->b:I

    invoke-static {v0, v1}, LYL0;->c(LrM0;I)Z

    move-result v2

    iget-object v3, p0, LWL0;->e:LTE1;

    iget-boolean v4, p0, LWL0;->f:Z

    const/4 v5, 0x0

    if-nez v2, :cond_7

    const/4 v2, 0x0

    iget v6, p0, LWL0;->c:F

    cmpl-float v2, v6, v2

    if-lez v2, :cond_1

    iget-object v2, p1, Lhd;->e:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    cmpl-float v7, v2, v6

    if-lez v7, :cond_0

    goto :goto_0

    :cond_0
    move v6, v2

    goto :goto_0

    :cond_1
    iget-object v2, p1, Lhd;->e:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    cmpg-float v7, v2, v6

    if-gez v7, :cond_0

    :goto_0
    iget-object v2, p0, LWL0;->d:LVE1;

    iget v7, v2, LVE1;->a:F

    sub-float/2addr v6, v7

    invoke-interface {v0, v6}, LFN1;->a(F)F

    move-result v7

    invoke-static {v0, v1}, LYL0;->c(LrM0;I)Z

    move-result v8

    if-eqz v8, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {v4, v0, v1}, LYL0;->b(ZLrM0;I)Z

    move-result v8

    if-nez v8, :cond_7

    cmpg-float v7, v6, v7

    if-nez v7, :cond_6

    iget v7, v2, LVE1;->a:F

    add-float/2addr v7, v6

    iput v7, v2, LVE1;->a:F

    iget v2, p0, LWL0;->g:F

    if-eqz v4, :cond_3

    iget-object v6, p1, Lhd;->e:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    cmpl-float v2, v6, v2

    if-lez v2, :cond_4

    invoke-virtual {p1}, Lhd;->a()V

    goto :goto_1

    :cond_3
    iget-object v6, p1, Lhd;->e:LOl1;

    invoke-virtual {v6}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    neg-float v2, v2

    cmpg-float v2, v6, v2

    if-gez v2, :cond_4

    invoke-virtual {p1}, Lhd;->a()V

    :cond_4
    :goto_1
    iget-object v2, p0, LWL0;->h:LWE1;

    iget v6, p0, LWL0;->i:I

    const/4 v7, 0x2

    if-eqz v4, :cond_5

    iget v2, v2, LWE1;->a:I

    if-lt v2, v7, :cond_7

    invoke-virtual {v0}, LrM0;->e()I

    move-result v2

    sub-int v2, v1, v2

    if-le v2, v6, :cond_7

    sub-int v2, v1, v6

    invoke-virtual {v0, v2}, LrM0;->f(I)V

    goto :goto_2

    :cond_5
    iget v2, v2, LWE1;->a:I

    if-lt v2, v7, :cond_7

    invoke-virtual {v0}, LrM0;->c()I

    move-result v2

    sub-int/2addr v2, v1

    if-le v2, v6, :cond_7

    add-int/2addr v6, v1

    invoke-virtual {v0, v6}, LrM0;->f(I)V

    goto :goto_2

    :cond_6
    invoke-virtual {p1}, Lhd;->a()V

    iput-boolean v5, v3, LTE1;->a:Z

    goto :goto_3

    :cond_7
    :goto_2
    invoke-static {v4, v0, v1}, LYL0;->b(ZLrM0;I)Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual {v0, v1}, LrM0;->f(I)V

    iput-boolean v5, v3, LTE1;->a:Z

    invoke-virtual {p1}, Lhd;->a()V

    goto :goto_3

    :cond_8
    invoke-static {v0, v1}, LYL0;->c(LrM0;I)Z

    move-result p1

    if-nez p1, :cond_9

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_9
    invoke-virtual {v0, v1}, LrM0;->b(I)I

    move-result p1

    new-instance v0, Lxz0;

    iget-object v1, p0, LWL0;->j:LYE1;

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Ljd;

    invoke-direct {v0, p1, v1}, Lxz0;-><init>(ILjd;)V

    throw v0
.end method
