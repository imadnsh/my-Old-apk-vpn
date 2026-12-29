.class public final Ljc2;
.super LMx;
.source "SourceFile"


# instance fields
.field public A:Lkotlin/jvm/functions/Function1;

.field public final B:LKN1;

.field public z:Z


# direct methods
.method public constructor <init>(ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)V
    .locals 8

    new-instance v7, Lj30;

    const/4 v0, 0x1

    invoke-direct {v7, p5, p1, v0}, Lj30;-><init>(Lkotlin/jvm/functions/Function1;ZI)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    move v4, p3

    move-object v6, p4

    invoke-direct/range {v0 .. v7}, Lj0;-><init>(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    iput-boolean p1, v0, Ljc2;->z:Z

    iput-object p5, v0, Ljc2;->A:Lkotlin/jvm/functions/Function1;

    new-instance p1, LKN1;

    const/16 p2, 0xc

    invoke-direct {p1, p0, p2}, LKN1;-><init>(Ljava/lang/Object;I)V

    iput-object p1, v0, Ljc2;->B:LKN1;

    return-void
.end method


# virtual methods
.method public final u0(LYP1;)V
    .locals 4

    iget-boolean v0, p0, Ljc2;->z:Z

    if-eqz v0, :cond_0

    sget-object v0, Lkc2;->a:Lkc2;

    goto :goto_0

    :cond_0
    sget-object v0, Lkc2;->b:Lkc2;

    :goto_0
    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->J:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v3, 0x19

    aget-object v3, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object v0, LyV0;->r:LT8;

    sget-object v1, LUP1;->r:LXP1;

    const/16 v3, 0x9

    aget-object v3, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-boolean v0, p0, Ljc2;->z:Z

    new-instance v1, Ly9;

    invoke-static {v0}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    move-result-object v0

    invoke-direct {v1, v0}, Ly9;-><init>(Landroid/view/autofill/AutofillValue;)V

    sget-object v0, LUP1;->s:LXP1;

    const/16 v3, 0xa

    aget-object v2, v2, v3

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v0, LiX1;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, LiX1;-><init>(Ljava/lang/Object;I)V

    sget-object v1, LJP1;->h:LXP1;

    new-instance v2, Lz2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void
.end method
