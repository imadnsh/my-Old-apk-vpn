.class public final Lh91;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lk91;


# direct methods
.method public synthetic constructor <init>(Lk91;I)V
    .locals 0

    iput p2, p0, Lh91;->i:I

    iput-object p1, p0, Lh91;->j:Lk91;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lh91;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lh91;->j:Lk91;

    iget-object v0, v0, Lk91;->q:Lk91;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lk91;->b1()V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lh91;->j:Lk91;

    iget-object v1, v0, Lk91;->H:Ltu;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v0, Lk91;->G:Lri0;

    invoke-virtual {v0, v1, v2}, Lk91;->O0(Ltu;Lri0;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
