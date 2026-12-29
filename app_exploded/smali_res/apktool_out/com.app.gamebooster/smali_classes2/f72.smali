.class public final Lf72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc72;


# instance fields
.field public final a:J

.field public final synthetic b:Lh72;


# direct methods
.method public constructor <init>(Lh72;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf72;->b:Lh72;

    iput-wide p2, p0, Lf72;->a:J

    return-void
.end method


# virtual methods
.method public final K(LYI0;)J
    .locals 3

    iget-object v0, p0, Lf72;->b:Lh72;

    iget-object v0, v0, Lh72;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_0

    iget-wide v1, p0, Lf72;->a:J

    invoke-interface {p1, v0, v1, v2}, LYI0;->x(LYI0;J)J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-string p1, "Tried to open context menu before the anchor was placed."

    invoke-static {p1}, Lvw0;->d(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final M(LYI0;)LiE1;
    .locals 4

    invoke-virtual {p0, p1}, Lf72;->K(LYI0;)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, LUv2;->g(JJ)LiE1;

    move-result-object p1

    return-object p1
.end method

.method public final x()Lb72;
    .locals 1

    iget-object v0, p0, Lf72;->b:Lh72;

    invoke-static {v0}, Lbz0;->t(LJQ;)Lb72;

    move-result-object v0

    return-object v0
.end method
