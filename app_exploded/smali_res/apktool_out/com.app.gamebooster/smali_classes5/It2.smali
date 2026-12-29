.class public LIt2;
.super LHt2;
.source "SourceFile"


# instance fields
.field public o:LSw0;

.field public p:LSw0;

.field public q:LSw0;


# direct methods
.method public constructor <init>(LQt2;LIt2;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LHt2;-><init>(LQt2;LHt2;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, LIt2;->o:LSw0;

    .line 7
    iput-object p1, p0, LIt2;->p:LSw0;

    .line 8
    iput-object p1, p0, LIt2;->q:LSw0;

    return-void
.end method

.method public constructor <init>(LQt2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LHt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LIt2;->o:LSw0;

    .line 3
    iput-object p1, p0, LIt2;->p:LSw0;

    .line 4
    iput-object p1, p0, LIt2;->q:LSw0;

    return-void
.end method


# virtual methods
.method public i()LSw0;
    .locals 1

    iget-object v0, p0, LIt2;->p:LSw0;

    if-nez v0, :cond_0

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lzt2;->v(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v0

    iput-object v0, p0, LIt2;->p:LSw0;

    :cond_0
    iget-object v0, p0, LIt2;->p:LSw0;

    return-object v0
.end method

.method public k()LSw0;
    .locals 1

    iget-object v0, p0, LIt2;->o:LSw0;

    if-nez v0, :cond_0

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lzt2;->z(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v0

    iput-object v0, p0, LIt2;->o:LSw0;

    :cond_0
    iget-object v0, p0, LIt2;->o:LSw0;

    return-object v0
.end method

.method public m()LSw0;
    .locals 1

    iget-object v0, p0, LIt2;->q:LSw0;

    if-nez v0, :cond_0

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lzt2;->e(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v0

    iput-object v0, p0, LIt2;->q:LSw0;

    :cond_0
    iget-object v0, p0, LIt2;->q:LSw0;

    return-object v0
.end method

.method public n(IIII)LQt2;
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-static {v0, p1, p2, p3, p4}, Lzt2;->g(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p2, p1}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object p1

    return-object p1
.end method

.method public u(LSw0;)V
    .locals 0

    return-void
.end method
