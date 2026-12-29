.class public final LuD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le02;
.implements Ly90;
.implements Lnf0;


# instance fields
.field public final synthetic a:Lg02;


# direct methods
.method public constructor <init>(Lg02;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuD1;->a:Lg02;

    return-void
.end method


# virtual methods
.method public final a(LHG;ILcr;)Ly90;
    .locals 1

    if-ltz p2, :cond_0

    const/4 v0, 0x2

    if-ge p2, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x2

    if-ne p2, v0, :cond_1

    :goto_0
    sget-object v0, Lcr;->b:Lcr;

    if-ne p3, v0, :cond_1

    move-object p1, p0

    goto :goto_1

    :cond_1
    invoke-static {p0, p1, p2, p3}, LU51;->s(LmT1;LHG;ILcr;)Ly90;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LuD1;->a:Lg02;

    invoke-virtual {v0, p1, p2}, Lg02;->collect(LA90;LyF;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LuD1;->a:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
