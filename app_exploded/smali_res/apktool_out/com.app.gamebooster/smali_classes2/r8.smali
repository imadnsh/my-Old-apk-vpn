.class public final Lr8;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LYE1;


# direct methods
.method public synthetic constructor <init>(LYE1;I)V
    .locals 0

    iput p2, p0, Lr8;->i:I

    iput-object p1, p0, Lr8;->j:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lr8;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lze2;

    move-object v0, p1

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lr8;->j:LYE1;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lhl0;

    iget-object v0, p0, Lr8;->j:LYE1;

    iget-object v1, v0, LYE1;->a:Ljava/lang/Object;

    if-nez v1, :cond_1

    iget-boolean v2, p1, Lhl0;->c:Z

    if-eqz v2, :cond_1

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_2
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_1
    check-cast p1, Ljb0;

    iget-object v0, p0, Lr8;->j:LYE1;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
