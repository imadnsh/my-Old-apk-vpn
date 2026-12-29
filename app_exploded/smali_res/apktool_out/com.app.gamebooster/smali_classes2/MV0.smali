.class public final synthetic LMV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LyF0;

.field public final synthetic c:LyF0;


# direct methods
.method public synthetic constructor <init>(LyF0;LyF0;I)V
    .locals 0

    iput p3, p0, LMV0;->a:I

    iput-object p1, p0, LMV0;->b:LyF0;

    iput-object p2, p0, LMV0;->c:LyF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LMV0;->a:I

    check-cast p1, Lrx;

    packed-switch v0, :pswitch_data_0

    const-string v0, "$this$buildClassSerialDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "first"

    iget-object v1, p0, LMV0;->b:LyF0;

    invoke-interface {v1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    const-string v0, "second"

    iget-object v1, p0, LMV0;->c:LyF0;

    invoke-interface {v1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const-string v0, "$this$buildSerialDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    iget-object v1, p0, LMV0;->b:LyF0;

    invoke-interface {v1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    const-string v0, "value"

    iget-object v1, p0, LMV0;->c:LyF0;

    invoke-interface {v1}, LyF0;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lrx;->a(Lrx;Ljava/lang/String;LAQ1;)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
