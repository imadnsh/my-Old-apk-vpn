.class public final LMq1;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LMq1;->a:I

    iput-object p1, p0, LMq1;->b:Ljava/lang/String;

    iput-object p2, p0, LMq1;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LMq1;->a:I

    check-cast p1, LYT1;

    packed-switch v0, :pswitch_data_0

    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->a:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v0

    iget-object v1, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v0, LOq1;->b:LRA0;

    sget-object v1, LOq1;->c:LRA0;

    filled-new-array {v0, v1}, [LRA0;

    move-result-object v0

    iget-object v1, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->c:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v1

    iget-object v2, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v1, LOq1;->b:LRA0;

    filled-new-array {v1, v0}, [LRA0;

    move-result-object v0

    iget-object v1, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->b:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v1

    iget-object v2, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v1, LOq1;->c:LRA0;

    filled-new-array {v1}, [LRA0;

    move-result-object v3

    invoke-virtual {p1, v2, v3}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v3, LOq1;->a:LRA0;

    filled-new-array {v0, v1, v1, v3}, [LRA0;

    move-result-object v0

    iget-object v1, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    filled-new-array {v3}, [LRA0;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->b:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v1

    iget-object v2, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v1, LOq1;->c:LRA0;

    sget-object v3, LOq1;->a:LRA0;

    filled-new-array {v0, v0, v1, v3}, [LRA0;

    move-result-object v0

    iget-object v1, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    filled-new-array {v3}, [LRA0;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->b:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v1

    iget-object v2, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    filled-new-array {v0, v0, v0}, [LRA0;

    move-result-object v1

    iget-object v3, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v3, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    filled-new-array {v0}, [LRA0;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    const-string v0, "$this$function"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LOq1;->b:LRA0;

    filled-new-array {v0}, [LRA0;

    move-result-object v1

    iget-object v2, p0, LMq1;->b:Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    sget-object v1, LOq1;->a:LRA0;

    filled-new-array {v0, v0, v1, v1}, [LRA0;

    move-result-object v0

    iget-object v3, p0, LMq1;->c:Ljava/lang/String;

    invoke-virtual {p1, v3, v0}, LYT1;->a(Ljava/lang/String;[LRA0;)V

    filled-new-array {v1}, [LRA0;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, LYT1;->c(Ljava/lang/String;[LRA0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
