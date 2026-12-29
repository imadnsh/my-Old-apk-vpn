.class public final LkF;
.super LA;
.source "SourceFile"

# interfaces
.implements LDD1;


# instance fields
.field public final synthetic c:I

.field public final d:Lo41;

.field public final e:LnM;


# direct methods
.method public constructor <init>(Ldx;LtI0;Lo41;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LkF;->c:I

    const-string v0, "receiverType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p2}, LA;-><init>(LtI0;)V

    .line 5
    iput-object p1, p0, LkF;->e:LnM;

    .line 6
    iput-object p3, p0, LkF;->d:Lo41;

    return-void
.end method

.method public constructor <init>(Lkt;LtI0;Lo41;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LkF;->c:I

    const-string v0, "receiverType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p2}, LA;-><init>(LtI0;)V

    .line 2
    check-cast p1, LoM;

    iput-object p1, p0, LkF;->e:LnM;

    .line 3
    iput-object p3, p0, LkF;->d:Lo41;

    return-void
.end method


# virtual methods
.method public final F0()Lo41;
    .locals 1

    iget v0, p0, LkF;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LkF;->d:Lo41;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LkF;->d:Lo41;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LkF;->c:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cxt { "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LkF;->e:LnM;

    check-cast v1, LoM;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " }"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, LA;->getType()LtI0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ": Ctx { "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LkF;->e:LnM;

    check-cast v1, Ldx;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " }"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
