.class public final synthetic LQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lj0;


# direct methods
.method public synthetic constructor <init>(Lj0;I)V
    .locals 0

    iput p2, p0, LQ;->a:I

    iput-object p1, p0, LQ;->b:Lj0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LQ;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQ;->b:Lj0;

    iget-object v0, v0, Lj0;->i:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    sget-object v0, LJu0;->a:LYC;

    iget-object v1, p0, LQ;->b:Lj0;

    invoke-static {v1, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHu0;

    instance-of v2, v0, LNu0;

    if-nez v2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :cond_0
    iget-object v2, v1, Lj0;->k:LNu0;

    check-cast v0, LNu0;

    iput-object v0, v1, Lj0;->k:LNu0;

    if-eqz v2, :cond_3

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, v1, Lj0;->m:LJQ;

    if-nez v0, :cond_1

    iget-boolean v2, v1, Lj0;->t:Z

    if-nez v2, :cond_3

    :cond_1
    if-eqz v0, :cond_2

    invoke-virtual {v1, v0}, LLQ;->s0(LJQ;)V

    :cond_2
    const/4 v0, 0x0

    iput-object v0, v1, Lj0;->m:LJQ;

    invoke-virtual {v1}, Lj0;->B0()V

    :cond_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
