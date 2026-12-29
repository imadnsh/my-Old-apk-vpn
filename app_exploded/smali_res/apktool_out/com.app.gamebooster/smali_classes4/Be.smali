.class public final LBe;
.super Landroid/text/SegmentFinder;
.source "SourceFile"


# instance fields
.field public final synthetic a:LHU1;


# direct methods
.method public constructor <init>(LHU1;)V
    .locals 0

    iput-object p1, p0, LBe;->a:LHU1;

    invoke-direct {p0}, Landroid/text/SegmentFinder;-><init>()V

    return-void
.end method


# virtual methods
.method public final nextEndBoundary(I)I
    .locals 1

    iget-object v0, p0, LBe;->a:LHU1;

    invoke-virtual {v0, p1}, LHU1;->e(I)I

    move-result p1

    return p1
.end method

.method public final nextStartBoundary(I)I
    .locals 1

    iget-object v0, p0, LBe;->a:LHU1;

    invoke-virtual {v0, p1}, LHU1;->a(I)I

    move-result p1

    return p1
.end method

.method public final previousEndBoundary(I)I
    .locals 1

    iget-object v0, p0, LBe;->a:LHU1;

    invoke-virtual {v0, p1}, LHU1;->f(I)I

    move-result p1

    return p1
.end method

.method public final previousStartBoundary(I)I
    .locals 1

    iget-object v0, p0, LBe;->a:LHU1;

    invoke-virtual {v0, p1}, LHU1;->b(I)I

    move-result p1

    return p1
.end method
