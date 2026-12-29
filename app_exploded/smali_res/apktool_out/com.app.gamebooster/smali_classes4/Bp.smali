.class public final LBp;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LOP1;


# instance fields
.field public c:Lvp;

.field public d:F

.field public e:LRq;

.field public f:LAS1;

.field public final g:LIs;


# direct methods
.method public constructor <init>(FLRq;LAS1;)V
    .locals 0

    invoke-direct {p0}, LLQ;-><init>()V

    iput p1, p0, LBp;->d:F

    iput-object p2, p0, LBp;->e:LRq;

    iput-object p3, p0, LBp;->f:LAS1;

    new-instance p1, Lk0;

    const/16 p2, 0xb

    invoke-direct {p1, p0, p2}, Lk0;-><init>(Ljava/lang/Object;I)V

    new-instance p2, LIs;

    new-instance p3, LJs;

    invoke-direct {p3}, LJs;-><init>()V

    invoke-direct {p2, p3, p1}, LIs;-><init>(LJs;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p0, p2}, LLQ;->r0(LJQ;)V

    iput-object p2, p0, LBp;->g:LIs;

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 1

    iget-object v0, p0, LBp;->f:LAS1;

    invoke-static {p1, v0}, LWP1;->f(LYP1;LAS1;)V

    return-void
.end method

.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
