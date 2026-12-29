.class public final Lk8;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Leo1;


# direct methods
.method public synthetic constructor <init>(Leo1;I)V
    .locals 0

    iput p2, p0, Lk8;->i:I

    iput-object p1, p0, Lk8;->j:Leo1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lk8;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->t(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, Ldo1;

    iget-object v0, p0, Lk8;->j:Leo1;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ldo1;->m(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
