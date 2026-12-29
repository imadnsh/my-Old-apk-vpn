.class public final LzB1;
.super LfC1;
.source "SourceFile"


# instance fields
.field public y:Ljava/lang/String;


# virtual methods
.method public final setText(Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "text"
    .end annotation

    iput-object p1, p0, LzB1;->y:Ljava/lang/String;

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, LfC1;->b:Ljava/lang/String;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    iget-object v1, p0, LzB1;->y:Ljava/lang/String;

    const-string v2, " [text: "

    const-string v3, "]"

    invoke-static {v0, v2, v1, v3}, Lt92;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
