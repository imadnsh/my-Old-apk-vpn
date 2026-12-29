.class public final Lcom/adapty/ui/internal/text/TagValueSourceKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "",
        "resolve",
        "(Lcom/adapty/ui/internal/text/TagValueSource;LXB;I)Ljava/lang/Object;",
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
.method public static final resolve(Lcom/adapty/ui/internal/text/TagValueSource;LXB;I)Ljava/lang/Object;
    .locals 1

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x4e6be218    # 9.8936576E8f

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    instance-of p2, p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    check-cast p0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;->getValue()Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    instance-of p2, p0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;

    if-eqz p2, :cond_1

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object p2

    check-cast p0, Lcom/adapty/ui/internal/utils/Binding;

    invoke-static {p2, p0, p1, v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method
