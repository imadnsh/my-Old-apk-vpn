.class public final synthetic LjG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LeN0;


# direct methods
.method public synthetic constructor <init>(LeN0;I)V
    .locals 0

    iput p2, p0, LjG;->a:I

    iput-object p1, p0, LjG;->b:LeN0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LjG;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LYr0;

    iget-object v0, p0, LjG;->b:LeN0;

    iget-object v0, v0, LeN0;->r:LbG0;

    iget p1, p1, LYr0;->a:I

    invoke-virtual {v0, p1}, LbG0;->b(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LYr0;

    iget-object v0, p0, LjG;->b:LeN0;

    iget-object v0, v0, LeN0;->r:LbG0;

    iget p1, p1, LYr0;->a:I

    invoke-virtual {v0, p1}, LbG0;->b(I)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object v0, p0, LjG;->b:LeN0;

    iget-object v1, v0, LeN0;->t:LOl1;

    check-cast p1, LB82;

    iget-object v2, p1, LB82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    iget-object v3, v0, LeN0;->j:Lwd;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, Loj0;->a:Loj0;

    iget-object v3, v0, LeN0;->k:LOl1;

    invoke-virtual {v3, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v1, v0, LeN0;->s:LOl1;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_2
    :goto_1
    sget-wide v1, Lv92;->b:J

    invoke-virtual {v0, v1, v2}, LeN0;->f(J)V

    invoke-virtual {v0, v1, v2}, LeN0;->e(J)V

    iget-object v1, v0, LeN0;->u:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v0, LeN0;->b:LND1;

    iget-object v0, p1, LND1;->a:LLC;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1, v4}, LLC;->r(LND1;Ljava/lang/Object;)Llz0;

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    iget-object v0, p0, LjG;->b:LeN0;

    iget-object v0, v0, LeN0;->q:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, LYI0;

    iget-object v0, p0, LjG;->b:LeN0;

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v0

    if-eqz v0, :cond_4

    iput-object p1, v0, Lf92;->c:LYI0;

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
