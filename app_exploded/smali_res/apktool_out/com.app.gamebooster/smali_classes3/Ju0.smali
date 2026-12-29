.class public abstract LJu0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lmj0;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LJu0;->a:LYC;

    return-void
.end method

.method public static final a(Lh11;LSx0;LHu0;)Lh11;
    .locals 2

    if-nez p2, :cond_0

    return-object p0

    :cond_0
    instance-of v0, p2, LNu0;

    if-eqz v0, :cond_1

    new-instance v0, LLu0;

    check-cast p2, LNu0;

    invoke-direct {v0, p1, p2}, LLu0;-><init>(LSx0;LNu0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance v0, LqF;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p2, p1}, LqF;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, LVB;

    invoke-direct {p1, v0}, LVB;-><init>(LHe0;)V

    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method
