.class public abstract Lzm;
.super Lf1;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;IIII)Landroid/view/animation/Animation;
    .locals 9

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lf1;->c:LEc;

    if-eqz p2, :cond_c

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    const/4 p3, 0x0

    if-eqz p2, :cond_9

    const/4 p1, 0x1

    const/high16 p4, 0x3f800000    # 1.0f

    if-eq p2, p1, :cond_6

    const/4 p1, 0x2

    if-eq p2, p1, :cond_3

    const/4 p1, 0x3

    if-ne p2, p1, :cond_2

    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_0

    move v1, p4

    goto :goto_0

    :cond_0
    move v1, p3

    :goto_0
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    move v2, p3

    goto :goto_1

    :cond_1
    move v2, p4

    :goto_1
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    const/4 v7, 0x1

    const/high16 v8, 0x3f000000    # 0.5f

    const/4 v5, 0x1

    const/high16 v6, 0x3f000000    # 0.5f

    move v3, v1

    move v4, v2

    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    return-object v0

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_4

    move v3, p4

    goto :goto_2

    :cond_4
    move v3, p3

    :goto_2
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_5

    move v4, p3

    goto :goto_3

    :cond_5
    move v4, p4

    :goto_3
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    const/4 v7, 0x1

    const/high16 v8, 0x3f000000    # 0.5f

    const/high16 v1, 0x3f800000    # 1.0f

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    return-object v0

    :cond_6
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_7

    move v1, p4

    goto :goto_4

    :cond_7
    move v1, p3

    :goto_4
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p1

    if-eqz p1, :cond_8

    move v2, p3

    goto :goto_5

    :cond_8
    move v2, p4

    :goto_5
    new-instance v0, Landroid/view/animation/ScaleAnimation;

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x1

    const/high16 v6, 0x3f000000    # 0.5f

    invoke-direct/range {v0 .. v8}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    return-object v0

    :cond_9
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p2

    if-eqz p2, :cond_a

    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result p2

    goto :goto_6

    :cond_a
    move p2, p3

    :goto_6
    invoke-virtual {p0}, Lzm;->e()Z

    move-result p4

    if-eqz p4, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result p3

    :goto_7
    new-instance p4, Lgf1;

    invoke-direct {p4, p1, p2, p3}, Lgf1;-><init>(Landroid/view/View;FF)V

    return-object p4

    :cond_c
    new-instance p1, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    const-string p2, "Missing animated property from animation config"

    invoke-direct {p1, p2}, Lcom/facebook/react/bridge/JSApplicationCausedNativeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d()Z
    .locals 1

    iget v0, p0, Lf1;->d:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lf1;->c:LEc;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public abstract e()Z
.end method
