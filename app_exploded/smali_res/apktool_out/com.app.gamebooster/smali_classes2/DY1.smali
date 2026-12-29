.class public abstract LDY1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Landroid/view/ViewConfiguration;->getScrollFriction()F

    move-result v0

    sput v0, LDY1;->a:F

    return-void
.end method

.method public static final a(LXB;)LkM;
    .locals 3

    sget-object v0, LTC;->h:LD02;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v1

    invoke-virtual {p0, v1}, LfC;->c(F)Z

    move-result v1

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_0

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_1

    :cond_0
    new-instance v1, LCY1;

    invoke-direct {v1, v0}, LCY1;-><init>(LcR;)V

    new-instance v2, LkM;

    invoke-direct {v2, v1}, LkM;-><init>(Lr90;)V

    invoke-virtual {p0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, LkM;

    return-object v2
.end method
