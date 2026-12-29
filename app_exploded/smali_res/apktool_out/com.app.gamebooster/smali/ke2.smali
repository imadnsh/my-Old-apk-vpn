.class public final Lke2;
.super Lge2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:Lce2;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lke2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lce2;I)V
    .locals 0

    .line 2
    iput p2, p0, Lke2;->a:I

    iput-object p1, p0, Lke2;->b:Lce2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Lce2;)V
    .locals 2

    iget v0, p0, Lke2;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, Lke2;->b:Lce2;

    check-cast v0, Lle2;

    iget-object v1, v0, Lle2;->G:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lle2;->t()Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, LqP1;->d:LqP1;

    const/4 v1, 0x0

    invoke-virtual {v0, v0, p1, v1}, Lce2;->y(Lce2;LqP1;Z)V

    const/4 p1, 0x1

    iput-boolean p1, v0, Lce2;->s:Z

    sget-object p1, LqP1;->c:LqP1;

    invoke-virtual {v0, v0, p1, v1}, Lce2;->y(Lce2;LqP1;Z)V

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public e(Lce2;)V
    .locals 2

    iget v0, p0, Lke2;->a:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, Lke2;->b:Lce2;

    invoke-virtual {v0}, Lce2;->E()V

    invoke-virtual {p1, p0}, Lce2;->B(Lae2;)Lce2;

    return-void

    :pswitch_1
    iget-object v0, p0, Lke2;->b:Lce2;

    check-cast v0, Lle2;

    iget v1, v0, Lle2;->I:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Lle2;->I:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lle2;->J:Z

    invoke-virtual {v0}, Lce2;->m()V

    :cond_0
    invoke-virtual {p1, p0}, Lce2;->B(Lae2;)Lce2;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Lce2;)V
    .locals 1

    iget p1, p0, Lke2;->a:I

    packed-switch p1, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object p1, p0, Lke2;->b:Lce2;

    check-cast p1, Lle2;

    iget-boolean v0, p1, Lle2;->J:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lce2;->M()V

    const/4 v0, 0x1

    iput-boolean v0, p1, Lle2;->J:Z

    :cond_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
