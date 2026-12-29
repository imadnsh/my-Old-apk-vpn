.class public final LgO1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFN1;


# instance fields
.field public final synthetic a:LlO1;

.field public final synthetic b:LiO1;


# direct methods
.method public constructor <init>(LlO1;LiO1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LgO1;->a:LlO1;

    iput-object p2, p0, LgO1;->b:LiO1;

    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 4

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    iget-object v1, p0, LgO1;->a:LlO1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v1, LlO1;->h:LTN1;

    invoke-virtual {v0}, LTN1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    invoke-virtual {v1, p1}, LlO1;->h(F)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LlO1;->e(J)J

    move-result-wide v2

    const/4 p1, 0x2

    iget-object v0, p0, LgO1;->b:LiO1;

    invoke-virtual {v0, p1, v2, v3}, LiO1;->a(IJ)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LlO1;->g(J)F

    move-result p1

    invoke-virtual {v1, p1}, LlO1;->d(F)F

    move-result p1

    return p1

    :cond_1
    new-instance p1, Landroidx/compose/foundation/gestures/FlingCancellationException;

    invoke-direct {p1}, Landroidx/compose/foundation/gestures/FlingCancellationException;-><init>()V

    throw p1
.end method
