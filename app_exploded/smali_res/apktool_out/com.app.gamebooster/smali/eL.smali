.class public final LeL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LPL;


# direct methods
.method public synthetic constructor <init>(LPL;I)V
    .locals 0

    iput p2, p0, LeL;->i:I

    iput-object p1, p0, LeL;->j:LPL;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LeL;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p1, p0, LeL;->j:LPL;

    check-cast p1, LQL;

    invoke-virtual {p1, v0, v1}, LQL;->c(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Long;

    iget-object v0, p0, LeL;->j:LPL;

    check-cast v0, LQL;

    iget-object v1, v0, LQL;->e:LOl1;

    iget-object v2, v0, LQL;->a:LBx0;

    if-eqz p1, :cond_1

    iget-object v0, v0, LQL;->b:Lht;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lht;->c(J)Let;

    move-result-object p1

    iget v0, p1, Let;->a:I

    invoke-virtual {v2, v0}, LBx0;->h(I)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "The provided date\'s year ("

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") is out of the years range of "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LLU;

    iget p1, p1, LLU;->a:I

    iget-object v0, p0, LeL;->j:LPL;

    check-cast v0, LQL;

    invoke-virtual {v0}, LQL;->b()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iget-object v3, v0, LQL;->b:Lht;

    invoke-virtual {v3, v1, v2}, Lht;->a(J)Ljt;

    move-result-object v1

    iget-wide v1, v1, Ljt;->e:J

    invoke-virtual {v0, v1, v2}, LQL;->c(J)V

    :cond_2
    iget-object v0, v0, LQL;->f:LOl1;

    new-instance v1, LLU;

    invoke-direct {v1, p1}, LLU;-><init>(I)V

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
