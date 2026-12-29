.class public final Lcom/adapty/ui/internal/mapping/attributes/TextAttributeMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0001H\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "toTextAlign",
        "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
        "",
        "default",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toTextAlign(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/TextAlign;)Lcom/adapty/ui/internal/ui/attributes/TextAlign;
    .locals 1

    const-string v0, "default"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "leading"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->START:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_0
    const-string v0, "left"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->LEFT:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_1
    const-string v0, "trailing"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->END:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_2
    const-string v0, "right"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->RIGHT:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_3
    const-string v0, "center"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->CENTER:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_4
    const-string v0, "justified"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_5

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->JUSTIFY:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    return-object p0

    :cond_5
    return-object p1
.end method

.method public static synthetic toTextAlign$default(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/TextAlign;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/TextAlign;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/ui/attributes/TextAlign;->START:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    :cond_0
    invoke-static {p0, p1}, Lcom/adapty/ui/internal/mapping/attributes/TextAttributeMappingKt;->toTextAlign(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/TextAlign;)Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object p0

    return-object p0
.end method
