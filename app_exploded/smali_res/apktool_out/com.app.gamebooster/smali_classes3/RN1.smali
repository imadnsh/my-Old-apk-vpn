.class public abstract LRN1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LNL1;

.field public static final b:LON1;

.field public static final c:LdU;

.field public static final d:LYk1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LNL1;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LNL1;-><init>(I)V

    sput-object v0, LRN1;->a:LNL1;

    new-instance v0, LON1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LRN1;->b:LON1;

    new-instance v0, LdU;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LdU;-><init>(I)V

    sput-object v0, LRN1;->c:LdU;

    new-instance v0, LYk1;

    invoke-direct {v0, v1}, LYk1;-><init>(I)V

    sput-object v0, LRN1;->d:LYk1;

    return-void
.end method

.method public static final a(LlO1;JLAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, LPN1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LPN1;

    iget v1, v0, LPN1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LPN1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LPN1;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, LPN1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LPN1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LPN1;->g:LVE1;

    iget-object p1, v0, LPN1;->f:LlO1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v8, p0

    move-object p0, p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v8, LVE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    sget-object p3, LZ31;->a:LZ31;

    new-instance v4, LQN1;

    const/4 v9, 0x0

    move-object v5, p0

    move-wide v6, p1

    invoke-direct/range {v4 .. v9}, LQN1;-><init>(LlO1;JLVE1;LyF;)V

    iput-object v5, v0, LPN1;->f:LlO1;

    iput-object v8, v0, LPN1;->g:LVE1;

    iput v3, v0, LPN1;->i:I

    invoke-virtual {v5, p3, v4, v0}, LlO1;->f(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    move-object p0, v5

    :goto_1
    iget p1, v8, LVE1;->a:F

    invoke-virtual {p0, p1}, LlO1;->h(F)J

    move-result-wide p0

    new-instance p2, Lsd1;

    invoke-direct {p2, p0, p1}, Lsd1;-><init>(J)V

    return-object p2
.end method

.method public static b(Ld82;LFg1;ZZLs31;)Lh11;
    .locals 6

    new-instance v0, LNN1;

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, LNN1;-><init>(LdO1;LFg1;ZZLs31;)V

    return-object v0
.end method
