.class public final LJs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcR;


# instance fields
.field public a:Lrr;

.field public b:Lty2;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lm00;->a:Lm00;

    iput-object v0, p0, LJs;->a:Lrr;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;)Lty2;
    .locals 1

    new-instance v0, Lty2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Lty2;->a:Ljava/lang/Object;

    iput-object v0, p0, LJs;->b:Lty2;

    return-object v0
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LJs;->a:Lrr;

    invoke-interface {v0}, Lrr;->getDensity()LcR;

    move-result-object v0

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LJs;->a:Lrr;

    invoke-interface {v0}, Lrr;->getDensity()LcR;

    move-result-object v0

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method
