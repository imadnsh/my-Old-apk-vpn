.class public final LrW;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:LV31;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;LV31;I)V
    .locals 0

    iput p3, p0, LrW;->a:I

    iput-object p1, p0, LrW;->b:Ljava/util/ArrayList;

    iput-object p2, p0, LrW;->c:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 1

    iget p2, p0, LrW;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, LRx0;

    instance-of p2, p1, LFr1;

    iget-object v0, p0, LrW;->b:Ljava/util/ArrayList;

    if-eqz p2, :cond_0

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    instance-of p2, p1, LGr1;

    if-eqz p2, :cond_1

    check-cast p1, LGr1;

    iget-object p1, p1, LGr1;->a:LFr1;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    instance-of p2, p1, LEr1;

    if-eqz p2, :cond_2

    check-cast p1, LEr1;

    iget-object p1, p1, LEr1;->a:LFr1;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p2, p0, LrW;->c:LV31;

    invoke-interface {p2, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LRx0;

    instance-of p2, p1, LMa0;

    iget-object v0, p0, LrW;->b:Ljava/util/ArrayList;

    if-eqz p2, :cond_3

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    instance-of p2, p1, LNa0;

    if-eqz p2, :cond_4

    check-cast p1, LNa0;

    iget-object p1, p1, LNa0;->a:LMa0;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p2, p0, LrW;->c:LV31;

    invoke-interface {p2, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, LRx0;

    instance-of p2, p1, LpW;

    iget-object v0, p0, LrW;->b:Ljava/util/ArrayList;

    if-eqz p2, :cond_5

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    instance-of p2, p1, LqW;

    if-eqz p2, :cond_6

    check-cast p1, LqW;

    iget-object p1, p1, LqW;->a:LpW;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    instance-of p2, p1, LoW;

    if-eqz p2, :cond_7

    check-cast p1, LoW;

    iget-object p1, p1, LoW;->a:LpW;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p2, p0, LrW;->c:LV31;

    invoke-interface {p2, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
