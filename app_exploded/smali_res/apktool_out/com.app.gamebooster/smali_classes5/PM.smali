.class public final LPM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF;


# instance fields
.field public a:LAC0;

.field public b:LyF;

.field public c:Ljava/lang/Object;


# virtual methods
.method public final getContext()LHG;
    .locals 1

    sget-object v0, Lp00;->a:Lp00;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LPM;->b:LyF;

    iput-object p1, p0, LPM;->c:Ljava/lang/Object;

    return-void
.end method
