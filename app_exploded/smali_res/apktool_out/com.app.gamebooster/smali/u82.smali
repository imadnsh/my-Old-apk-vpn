.class public final synthetic Lu82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lq82;


# direct methods
.method public synthetic constructor <init>(Lq82;I)V
    .locals 0

    iput p2, p0, Lu82;->a:I

    iput-object p1, p0, Lu82;->b:Lq82;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lu82;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lu82;->b:Lq82;

    iget-object v0, v0, Lq82;->g:Lte0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lu82;->b:Lq82;

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v1

    iget-object v1, v1, LB82;->a:Lwd;

    invoke-virtual {v0}, Lq82;->n()LB82;

    move-result-object v2

    iget-object v2, v2, LB82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-static {v3, v2}, Lbv2;->g(II)J

    move-result-wide v2

    invoke-static {v1, v2, v3}, Lq82;->e(Lwd;J)LB82;

    move-result-object v1

    iget-object v2, v0, Lq82;->c:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v1, v1, LB82;->b:J

    new-instance v3, Lv92;

    invoke-direct {v3, v1, v2}, Lv92;-><init>(J)V

    iput-object v3, v0, Lq82;->w:Lv92;

    iget-object v3, v0, Lq82;->u:LB82;

    const/4 v4, 0x0

    const/4 v5, 0x5

    invoke-static {v3, v4, v1, v2, v5}, LB82;->a(LB82;Lwd;JI)LB82;

    move-result-object v1

    iput-object v1, v0, Lq82;->u:LB82;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lq82;->h(Z)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lu82;->b:Lq82;

    iget-boolean v0, v0, Lq82;->B:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
