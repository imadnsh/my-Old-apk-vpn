.class public final Lcom/adapty/ui/internal/ui/PressFeedbackKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00088\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lh11;",
        "LSx0;",
        "interactionSource",
        "buttonPressDim",
        "(Lh11;LSx0;LXB;I)Lh11;",
        "",
        "PRESSED_CONTENT_ALPHA",
        "F",
        "",
        "PRESS_FADE_IN_MS",
        "I",
        "PRESS_FADE_OUT_MS",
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


# static fields
.field private static final PRESSED_CONTENT_ALPHA:F = 0.83f

.field private static final PRESS_FADE_IN_MS:I = 0x0

.field private static final PRESS_FADE_OUT_MS:I = 0x64


# direct methods
.method public static final synthetic access$buttonPressDim$lambda$1(Ld02;)F
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim$lambda$1(Ld02;)F

    move-result p0

    return p0
.end method

.method public static final buttonPressDim(Lh11;LSx0;LXB;I)Lh11;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interactionSource"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const v0, 0x169f6991

    invoke-virtual {p2, v0}, LfC;->Z(I)V

    shr-int/lit8 p3, p3, 0x3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LWB;->a:LZ81;

    if-ne v0, v1, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LV31;

    and-int/lit8 v2, p3, 0xe

    xor-int/lit8 v2, v2, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x4

    if-le v2, v4, :cond_1

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    and-int/lit8 p3, p3, 0x6

    if-ne p3, v4, :cond_3

    :cond_2
    const/4 p3, 0x1

    goto :goto_0

    :cond_3
    move p3, v3

    :goto_0
    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p3, :cond_4

    if-ne v2, v1, :cond_5

    :cond_4
    new-instance v2, LIr1;

    const/4 p3, 0x0

    invoke-direct {v2, p1, v0, p3}, LIr1;-><init>(LSx0;LV31;LyF;)V

    invoke-virtual {p2, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, Lkotlin/jvm/functions/Function2;

    invoke-static {p2, p1, v2}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim$lambda$0(Ld02;)Z

    move-result p1

    if-eqz p1, :cond_6

    const p1, 0x3f547ae1    # 0.83f

    goto :goto_1

    :cond_6
    const/high16 p1, 0x3f800000    # 1.0f

    :goto_1
    invoke-static {v0}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim$lambda$0(Ld02;)Z

    move-result p3

    if-eqz p3, :cond_7

    move p3, v3

    goto :goto_2

    :cond_7
    const/16 p3, 0x64

    :goto_2
    sget-object v0, LPY;->b:LHT;

    const/4 v2, 0x2

    invoke-static {p3, v3, v0, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object p3

    const-string v0, "buttonPressAlpha"

    const/16 v2, 0xc00

    invoke-static {p1, p3, v0, p2, v2}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object p1

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_8

    if-ne v0, v1, :cond_9

    :cond_8
    new-instance v0, Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;-><init>(Ld02;)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-static {p0, v0}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p0

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    return-object p0
.end method

.method private static final buttonPressDim$lambda$0(Ld02;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")Z"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final buttonPressDim$lambda$1(Ld02;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")F"
        }
    .end annotation

    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    return p0
.end method
