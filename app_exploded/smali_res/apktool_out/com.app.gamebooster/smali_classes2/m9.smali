.class public final Lm9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnDragListener;
.implements LLV;


# instance fields
.field public final a:LNV;

.field public final b:Lgi;

.field public final c:Ll9;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LNV;

    invoke-direct {v0}, Lg11;-><init>()V

    const-wide/16 v1, 0x0

    iput-wide v1, v0, LNV;->c:J

    iput-object v0, p0, Lm9;->a:LNV;

    new-instance v0, Lgi;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lgi;-><init>(I)V

    iput-object v0, p0, Lm9;->b:Lgi;

    new-instance v0, Ll9;

    invoke-direct {v0, p0}, Ll9;-><init>(Lm9;)V

    iput-object v0, p0, Lm9;->c:Ll9;

    return-void
.end method


# virtual methods
.method public final onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 5

    new-instance p1, LOw2;

    invoke-direct {p1, p2}, LOw2;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    move-result p2

    iget-object v0, p0, Lm9;->b:Lgi;

    const/4 v1, 0x0

    iget-object v2, p0, Lm9;->a:LNV;

    packed-switch p2, :pswitch_data_0

    return v1

    :pswitch_0
    invoke-virtual {v2, p1}, LNV;->t0(LOw2;)V

    return v1

    :pswitch_1
    invoke-virtual {v2, p1}, LNV;->s0(LOw2;)V

    return v1

    :pswitch_2
    new-instance p2, Lt7;

    const/16 v3, 0x13

    invoke-direct {p2, p1, v3}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v2}, Lt7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v3, Lye2;->a:Lye2;

    if-eq p1, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v2, p2}, LGz0;->e0(Lze2;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    invoke-virtual {v0}, Lgi;->clear()V

    return v1

    :pswitch_3
    invoke-virtual {v2, p1}, LNV;->r0(LOw2;)Z

    move-result p1

    return p1

    :pswitch_4
    invoke-virtual {v2, p1}, LNV;->u0(LOw2;)V

    return v1

    :pswitch_5
    new-instance p2, LTE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance v1, LMV;

    invoke-direct {v1, p1, v2, p2}, LMV;-><init>(LOw2;LNV;LTE1;)V

    invoke-virtual {v1, v2}, LMV;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lye2;->a:Lye2;

    if-eq v3, v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v2, v1}, LGz0;->e0(Lze2;Lkotlin/jvm/functions/Function1;)V

    :goto_1
    iget-boolean p2, p2, LTE1;->a:Z

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LWh;

    invoke-direct {v1, v0}, LWh;-><init>(Lgi;)V

    :goto_2
    invoke-virtual {v1}, LWh;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v1}, LWh;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNV;

    invoke-virtual {v0, p1}, LNV;->v0(LOw2;)V

    goto :goto_2

    :cond_2
    return p2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
