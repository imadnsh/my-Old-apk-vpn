.class public final LaK1;
.super LZJ1;
.source "SourceFile"


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lpe0;->F()V

    iget-boolean v0, p0, LZJ1;->b:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LZJ1;->draw(Landroid/graphics/Canvas;)V

    invoke-static {}, Lpe0;->F()V

    return-void

    :cond_0
    invoke-virtual {p0}, LZJ1;->b()V

    invoke-virtual {p0}, LZJ1;->a()V

    iget-object v0, p0, LZJ1;->c:Landroid/graphics/Path;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    invoke-super {p0, p1}, LZJ1;->draw(Landroid/graphics/Canvas;)V

    invoke-static {}, Lpe0;->F()V

    return-void
.end method
