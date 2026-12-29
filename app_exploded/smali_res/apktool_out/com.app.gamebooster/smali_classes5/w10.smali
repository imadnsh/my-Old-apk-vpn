.class public final Lw10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lx10;


# direct methods
.method public synthetic constructor <init>(Lx10;I)V
    .locals 0

    iput p2, p0, Lw10;->a:I

    iput-object p1, p0, Lw10;->b:Lx10;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lw10;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo41;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lw10;->b:Lx10;

    invoke-virtual {v0}, Lx10;->i()LaZ0;

    move-result-object v1

    sget-object v2, LT81;->f:LT81;

    invoke-interface {v1, p1, v2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lx10;->j(Lo41;Ljava/util/Collection;)Ljava/util/LinkedHashSet;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x4

    invoke-static {p1}, Lx10;->h(I)V

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    check-cast p1, Lo41;

    if-eqz p1, :cond_1

    iget-object v0, p0, Lw10;->b:Lx10;

    invoke-virtual {v0}, Lx10;->i()LaZ0;

    move-result-object v1

    sget-object v2, LT81;->f:LT81;

    invoke-interface {v1, p1, v2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lx10;->j(Lo41;Ljava/util/Collection;)Ljava/util/LinkedHashSet;

    move-result-object p1

    return-object p1

    :cond_1
    const/16 p1, 0x8

    invoke-static {p1}, Lx10;->h(I)V

    const/4 p1, 0x0

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
