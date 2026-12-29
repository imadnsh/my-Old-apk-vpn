.class public final LF3;
.super LCZ0;
.source "SourceFile"


# instance fields
.field public final synthetic m:I

.field public final synthetic n:LK3;


# direct methods
.method public constructor <init>(LK3;Landroid/content/Context;LT12;Landroid/view/View;)V
    .locals 8

    const/4 v0, 0x0

    iput v0, p0, LF3;->m:I

    .line 8
    iput-object p1, p0, LF3;->n:LK3;

    const v2, 0x7f040022

    const/4 v3, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v5, p2

    move-object v4, p3

    move-object v6, p4

    .line 9
    invoke-direct/range {v1 .. v7}, LCZ0;-><init>(IILpZ0;Landroid/content/Context;Landroid/view/View;Z)V

    .line 10
    iget-object p2, v4, LT12;->A:LvZ0;

    .line 11
    iget p2, p2, LvZ0;->x:I

    const/16 p3, 0x20

    and-int/2addr p2, p3

    if-ne p2, p3, :cond_0

    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p1, LK3;->j:LH3;

    if-nez p2, :cond_1

    .line 13
    iget-object p2, p1, LK3;->h:LLZ0;

    .line 14
    check-cast p2, Landroid/view/View;

    .line 15
    :cond_1
    iput-object p2, v1, LCZ0;->f:Landroid/view/View;

    .line 16
    :goto_0
    iget-object p1, p1, LK3;->x:LT41;

    .line 17
    iput-object p1, v1, LCZ0;->i:LHZ0;

    .line 18
    iget-object p2, v1, LCZ0;->j:LAZ0;

    if-eqz p2, :cond_2

    .line 19
    invoke-interface {p2, p1}, LIZ0;->f(LHZ0;)V

    :cond_2
    return-void
.end method

.method public constructor <init>(LK3;Landroid/content/Context;LpZ0;Landroid/view/View;)V
    .locals 8

    const/4 v0, 0x1

    iput v0, p0, LF3;->m:I

    .line 1
    iput-object p1, p0, LF3;->n:LK3;

    const v2, 0x7f040022

    const/4 v3, 0x0

    const/4 v7, 0x1

    move-object v1, p0

    move-object v5, p2

    move-object v4, p3

    move-object v6, p4

    .line 2
    invoke-direct/range {v1 .. v7}, LCZ0;-><init>(IILpZ0;Landroid/content/Context;Landroid/view/View;Z)V

    const p2, 0x800005

    .line 3
    iput p2, v1, LCZ0;->g:I

    .line 4
    iget-object p1, p1, LK3;->x:LT41;

    .line 5
    iput-object p1, v1, LCZ0;->i:LHZ0;

    .line 6
    iget-object p2, v1, LCZ0;->j:LAZ0;

    if-eqz p2, :cond_0

    .line 7
    invoke-interface {p2, p1}, LIZ0;->f(LHZ0;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 3

    iget v0, p0, LF3;->m:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LF3;->n:LK3;

    iget-object v1, v0, LK3;->c:LpZ0;

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LpZ0;->c(Z)V

    :cond_0
    const/4 v1, 0x0

    iput-object v1, v0, LK3;->t:LF3;

    invoke-super {p0}, LCZ0;->c()V

    return-void

    :pswitch_0
    const/4 v0, 0x0

    iget-object v1, p0, LF3;->n:LK3;

    iput-object v0, v1, LK3;->u:LF3;

    const/4 v0, 0x0

    iput v0, v1, LK3;->y:I

    invoke-super {p0}, LCZ0;->c()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
