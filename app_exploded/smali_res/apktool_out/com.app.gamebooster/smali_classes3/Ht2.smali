.class public LHt2;
.super LGt2;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQt2;LHt2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, LGt2;-><init>(LQt2;LGt2;)V

    return-void
.end method

.method public constructor <init>(LQt2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LGt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public a()LQt2;
    .locals 2

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Li72;->i(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LHt2;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LHt2;

    iget-object v1, p0, LFt2;->c:Landroid/view/WindowInsets;

    iget-object v3, p1, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LFt2;->g:LSw0;

    iget-object v3, p1, LFt2;->g:LSw0;

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, LFt2;->h:I

    iget p1, p1, LFt2;->h:I

    invoke-static {v1, p1}, LFt2;->C(II)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public f()LKU;
    .locals 2

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Li72;->h(Landroid/view/WindowInsets;)Landroid/view/DisplayCutout;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v1, LKU;

    invoke-direct {v1, v0}, LKU;-><init>(Landroid/view/DisplayCutout;)V

    return-object v1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->hashCode()I

    move-result v0

    return v0
.end method
